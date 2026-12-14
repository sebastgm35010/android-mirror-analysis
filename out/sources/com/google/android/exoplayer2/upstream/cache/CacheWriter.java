package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes3.dex */
public final class CacheWriter {
    public static final int DEFAULT_BUFFER_SIZE_BYTES = 131072;
    private long bytesCached;
    private final Cache cache;
    private final String cacheKey;
    private final CacheDataSource dataSource;
    private final DataSpec dataSpec;
    private long endPosition;
    private volatile boolean isCanceled;
    private long nextPosition;

    @Nullable
    private final ProgressListener progressListener;
    private final byte[] temporaryBuffer;

    public interface ProgressListener {
        void onProgress(long j7, long j8, long j9);
    }

    public CacheWriter(CacheDataSource cacheDataSource, DataSpec dataSpec, @Nullable byte[] bArr, @Nullable ProgressListener progressListener) {
        this.dataSource = cacheDataSource;
        this.cache = cacheDataSource.getCache();
        this.dataSpec = dataSpec;
        this.temporaryBuffer = bArr == null ? new byte[131072] : bArr;
        this.progressListener = progressListener;
        this.cacheKey = cacheDataSource.getCacheKeyFactory().buildCacheKey(dataSpec);
        this.nextPosition = dataSpec.position;
    }

    private long getLength() {
        long j7 = this.endPosition;
        if (j7 == -1) {
            return -1L;
        }
        return j7 - this.dataSpec.position;
    }

    private void onNewBytesCached(long j7) {
        this.bytesCached += j7;
        ProgressListener progressListener = this.progressListener;
        if (progressListener != null) {
            progressListener.onProgress(getLength(), this.bytesCached, j7);
        }
    }

    private void onRequestEndPosition(long j7) {
        if (this.endPosition == j7) {
            return;
        }
        this.endPosition = j7;
        ProgressListener progressListener = this.progressListener;
        if (progressListener != null) {
            progressListener.onProgress(getLength(), this.bytesCached, 0L);
        }
    }

    private long readBlockToCache(long j7, long j8) throws IOException {
        long jOpen;
        boolean z6 = true;
        boolean z7 = j7 + j8 == this.endPosition || j8 == -1;
        if (j8 != -1) {
            try {
                jOpen = this.dataSource.open(this.dataSpec.buildUpon().setPosition(j7).setLength(j8).build());
            } catch (IOException unused) {
                DataSourceUtil.closeQuietly(this.dataSource);
                z6 = false;
                jOpen = -1;
            }
        } else {
            z6 = false;
            jOpen = -1;
        }
        if (!z6) {
            throwIfCanceled();
            try {
                jOpen = this.dataSource.open(this.dataSpec.buildUpon().setPosition(j7).setLength(-1L).build());
            } catch (IOException e7) {
                DataSourceUtil.closeQuietly(this.dataSource);
                throw e7;
            }
        }
        if (z7 && jOpen != -1) {
            try {
                onRequestEndPosition(jOpen + j7);
            } catch (IOException e8) {
                DataSourceUtil.closeQuietly(this.dataSource);
                throw e8;
            }
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 != -1) {
            throwIfCanceled();
            CacheDataSource cacheDataSource = this.dataSource;
            byte[] bArr = this.temporaryBuffer;
            i7 = cacheDataSource.read(bArr, 0, bArr.length);
            if (i7 != -1) {
                onNewBytesCached(i7);
                i8 += i7;
            }
        }
        if (z7) {
            onRequestEndPosition(j7 + ((long) i8));
        }
        this.dataSource.close();
        return i8;
    }

    private void throwIfCanceled() throws InterruptedIOException {
        if (this.isCanceled) {
            throw new InterruptedIOException();
        }
    }

    @WorkerThread
    public void cache() throws IOException {
        throwIfCanceled();
        Cache cache = this.cache;
        String str = this.cacheKey;
        DataSpec dataSpec = this.dataSpec;
        this.bytesCached = cache.getCachedBytes(str, dataSpec.position, dataSpec.length);
        DataSpec dataSpec2 = this.dataSpec;
        long j7 = dataSpec2.length;
        if (j7 != -1) {
            this.endPosition = dataSpec2.position + j7;
        } else {
            long contentLength = ContentMetadata.getContentLength(this.cache.getContentMetadata(this.cacheKey));
            if (contentLength == -1) {
                contentLength = -1;
            }
            this.endPosition = contentLength;
        }
        ProgressListener progressListener = this.progressListener;
        if (progressListener != null) {
            progressListener.onProgress(getLength(), this.bytesCached, 0L);
        }
        while (true) {
            long j8 = this.endPosition;
            if (j8 != -1 && this.nextPosition >= j8) {
                return;
            }
            throwIfCanceled();
            long j9 = this.endPosition;
            long cachedLength = this.cache.getCachedLength(this.cacheKey, this.nextPosition, j9 == -1 ? Long.MAX_VALUE : j9 - this.nextPosition);
            if (cachedLength > 0) {
                this.nextPosition += cachedLength;
            } else {
                long j10 = -cachedLength;
                if (j10 == Long.MAX_VALUE) {
                    j10 = -1;
                }
                long j11 = this.nextPosition;
                this.nextPosition = j11 + readBlockToCache(j11, j10);
            }
        }
    }

    public void cancel() {
        this.isCanceled = true;
    }
}
