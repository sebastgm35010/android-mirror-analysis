package com.google.android.exoplayer2.source.chunk;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MediaChunk extends Chunk {
    public final long chunkIndex;

    public MediaChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i7, @Nullable Object obj, long j7, long j8, long j9) {
        super(dataSource, dataSpec, 1, format, i7, obj, j7, j8);
        Assertions.checkNotNull(format);
        this.chunkIndex = j9;
    }

    public long getNextChunkIndex() {
        long j7 = this.chunkIndex;
        if (j7 != -1) {
            return 1 + j7;
        }
        return -1L;
    }

    public abstract boolean isLoadCompleted();
}
