package net.easyconn.carman.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import j$.net.URLEncoder;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class DiskLruCache {
    private static final String CACHE_FILENAME_PREFIX = "cache_";
    private static final int INITIAL_CAPACITY = 32;
    private static final float LOAD_FACTOR = 0.75f;
    private static final int MAX_REMOVALS = 4;
    public static String TAG = "DiskLruCache";
    private static final FilenameFilter cacheFileFilter = new FilenameFilter() { // from class: net.easyconn.carman.utils.DiskLruCache.1
        @Override // java.io.FilenameFilter
        public boolean accept(File file, @NonNull String str) {
            return str.startsWith(DiskLruCache.CACHE_FILENAME_PREFIX);
        }
    };
    private final File mCacheDir;
    private long maxCacheByteSize;
    private int cacheSize = 0;
    private int cacheByteSize = 0;
    private final int maxCacheItemSize = 64;
    private Bitmap.CompressFormat mCompressFormat = Bitmap.CompressFormat.JPEG;
    private int mCompressQuality = 70;
    private final int IO_BUFFER_SIZE = 4096;
    private final Map<String, String> mLinkedHashMap = Collections.synchronizedMap(new LinkedHashMap(32, 0.75f, true));

    private DiskLruCache(File file, long j7) {
        this.maxCacheByteSize = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
        this.mCacheDir = file;
        this.maxCacheByteSize = j7;
    }

    public static String createFilePath(@NonNull File file, @NonNull String str) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(file.getAbsolutePath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append("cache");
            sb.append(str2);
            sb.append(CACHE_FILENAME_PREFIX);
            sb.append(URLEncoder.encode(str.replace("*", ""), "UTF-8"));
            return sb.toString();
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    private void flushCache() {
        for (int i7 = 0; i7 < 4; i7++) {
            if (this.cacheSize <= 64 && this.cacheByteSize <= this.maxCacheByteSize) {
                return;
            }
            Map.Entry<String, String> next = this.mLinkedHashMap.entrySet().iterator().next();
            File file = new File(next.getValue());
            long length = file.length();
            this.mLinkedHashMap.remove(next.getKey());
            file.delete();
            this.cacheSize = this.mLinkedHashMap.size();
            this.cacheByteSize = (int) (((long) this.cacheByteSize) - length);
        }
    }

    public static File getDiskCacheDir(@NonNull Context context, String str) {
        return new File(context.getCacheDir().getPath() + File.separator + str);
    }

    public static DiskLruCache openCache(Context context, @NonNull File file, long j7) {
        if (!file.exists()) {
            file.mkdir();
        }
        if (file.isDirectory() && file.canWrite()) {
            return new DiskLruCache(file, j7);
        }
        return null;
    }

    private boolean writeBitmapToFile(@NonNull Bitmap bitmap, @NonNull String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str), 4096);
            try {
                boolean zCompress = bitmap.compress(this.mCompressFormat, this.mCompressQuality, bufferedOutputStream2);
                bufferedOutputStream2.close();
                return zCompress;
            } catch (Throwable th) {
                th = th;
                bufferedOutputStream = bufferedOutputStream2;
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean containsKey(@NonNull String str) {
        if (this.mLinkedHashMap.containsKey(str)) {
            return true;
        }
        String strCreateFilePath = createFilePath(this.mCacheDir, str);
        if (strCreateFilePath == null || !new File(strCreateFilePath).exists()) {
            return false;
        }
        put(str, strCreateFilePath);
        return true;
    }

    @Nullable
    public Bitmap get(@NonNull String str) {
        synchronized (this.mLinkedHashMap) {
            try {
                String str2 = this.mLinkedHashMap.get(str);
                if (str2 != null) {
                    return BitmapFactory.decodeFile(str2);
                }
                String strCreateFilePath = createFilePath(this.mCacheDir, str);
                if (strCreateFilePath != null && new File(strCreateFilePath).exists()) {
                    put(str, strCreateFilePath);
                    return BitmapFactory.decodeFile(strCreateFilePath);
                }
                return null;
            } catch (OutOfMemoryError e7) {
                L.e(TAG, e7);
            }
        }
    }

    public void put(@NonNull String str, @NonNull Bitmap bitmap) {
        synchronized (this.mLinkedHashMap) {
            if (this.mLinkedHashMap.get(str) == null) {
                try {
                    String strCreateFilePath = createFilePath(this.mCacheDir, str);
                    if (strCreateFilePath != null && writeBitmapToFile(bitmap, strCreateFilePath)) {
                        put(str, strCreateFilePath);
                        flushCache();
                    }
                } catch (Exception e7) {
                    L.e(TAG, e7);
                }
            }
        }
    }

    public void setCompressParams(Bitmap.CompressFormat compressFormat, int i7) {
        this.mCompressFormat = compressFormat;
        this.mCompressQuality = i7;
    }

    @Nullable
    public String createFilePath(@NonNull String str) {
        return createFilePath(this.mCacheDir, str);
    }

    private void put(String str, @NonNull String str2) {
        this.mLinkedHashMap.put(str, str2);
        this.cacheSize = this.mLinkedHashMap.size();
        this.cacheByteSize = (int) (((long) this.cacheByteSize) + new File(str2).length());
    }
}
