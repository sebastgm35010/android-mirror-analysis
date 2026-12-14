package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.mapbox.search.result.SearchAddress;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class CacheSpan implements Comparable<CacheSpan> {

    @Nullable
    public final File file;
    public final boolean isCached;
    public final String key;
    public final long lastTouchTimestamp;
    public final long length;
    public final long position;

    public CacheSpan(String str, long j7, long j8) {
        this(str, j7, j8, C.TIME_UNSET, null);
    }

    public boolean isHoleSpan() {
        return !this.isCached;
    }

    public boolean isOpenEnded() {
        return this.length == -1;
    }

    public String toString() {
        return "[" + this.position + SearchAddress.SEPARATOR + this.length + "]";
    }

    public CacheSpan(String str, long j7, long j8, long j9, @Nullable File file) {
        this.key = str;
        this.position = j7;
        this.length = j8;
        this.isCached = file != null;
        this.file = file;
        this.lastTouchTimestamp = j9;
    }

    @Override // java.lang.Comparable
    public int compareTo(CacheSpan cacheSpan) {
        if (!this.key.equals(cacheSpan.key)) {
            return this.key.compareTo(cacheSpan.key);
        }
        long j7 = this.position - cacheSpan.position;
        if (j7 == 0) {
            return 0;
        }
        return j7 < 0 ? -1 : 1;
    }
}
