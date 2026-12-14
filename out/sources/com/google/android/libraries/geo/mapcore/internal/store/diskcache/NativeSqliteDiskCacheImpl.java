package com.google.android.libraries.geo.mapcore.internal.store.diskcache;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.UsedByNative;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public class NativeSqliteDiskCacheImpl implements Closeable, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f4212a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.internal.store.diskcache.NativeSqliteDiskCacheImpl");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4213b;

    static {
        NativeHelper.c();
        nativeInitClass();
    }

    public NativeSqliteDiskCacheImpl(long j7) {
        this.f4213b = j7;
    }

    private static native void nativeDestroySqliteDiskCache(long j7);

    private static native boolean nativeInitClass();

    public static native long nativeOpenOrCreateSqliteDiskCache(String str, String str2, int i7);

    public static native void nativeSqliteDiskCacheClear(long j7);

    @UsedByNative
    public static native void nativeSqliteDiskCacheClearTiles(long j7);

    private static native void nativeSqliteDiskCacheDeleteEmptyTiles(long j7, byte[] bArr, int[] iArr);

    public static native int nativeSqliteDiskCacheDeleteExpired(long j7);

    public static native void nativeSqliteDiskCacheDeleteResource(long j7, byte[] bArr);

    public static native void nativeSqliteDiskCacheDeleteTile(long j7, byte[] bArr);

    public static native void nativeSqliteDiskCacheFlushWrites(long j7);

    public static native byte[] nativeSqliteDiskCacheGetAndClearStats(long j7);

    private static native long nativeSqliteDiskCacheGetDatabaseSize(long j7);

    public static native byte[] nativeSqliteDiskCacheGetResource(long j7, byte[] bArr);

    public static native int nativeSqliteDiskCacheGetServerDataVersion(long j7);

    public static native byte[] nativeSqliteDiskCacheGetTile(long j7, byte[] bArr);

    public static native byte[] nativeSqliteDiskCacheGetTileMetadata(long j7, byte[] bArr);

    public static native boolean nativeSqliteDiskCacheHasResource(long j7, byte[] bArr);

    public static native boolean nativeSqliteDiskCacheHasTile(long j7, byte[] bArr);

    public static native void nativeSqliteDiskCacheIncrementalVacuum(long j7, long j8);

    public static native void nativeSqliteDiskCacheInsertOrUpdateEmptyTile(long j7, byte[] bArr);

    public static native void nativeSqliteDiskCacheInsertOrUpdateResource(long j7, byte[] bArr, byte[] bArr2);

    public static native void nativeSqliteDiskCacheInsertOrUpdateTile(long j7, byte[] bArr, byte[] bArr2);

    private static native void nativeSqliteDiskCachePinTile(long j7, byte[] bArr, byte[] bArr2);

    public static native void nativeSqliteDiskCacheSetServerDataVersion(long j7, int i7);

    public static native void nativeSqliteDiskCacheSetStyleTablePriorityBoostMillis(long j7, long j8);

    public static native void nativeSqliteDiskCacheTrimToSize(long j7, long j8);

    private static native void nativeSqliteDiskCacheUnpinTiles(long j7, byte[] bArr);

    public static native void nativeSqliteDiskCacheUpdateTileMetadata(long j7, byte[] bArr);

    @Override // com.google.android.libraries.geo.mapcore.internal.store.diskcache.b
    public final long a() throws d {
        try {
            return nativeSqliteDiskCacheGetDatabaseSize(this.f4213b);
        } catch (com.google.android.apps.gmm.jni.util.c e7) {
            throw new d(e7);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.store.diskcache.b
    public final void b() throws d {
        try {
            nativeSqliteDiskCacheFlushWrites(this.f4213b);
        } catch (com.google.android.apps.gmm.jni.util.c e7) {
            throw new d(e7);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j7 = this.f4213b;
        if (j7 != 0) {
            nativeDestroySqliteDiskCache(j7);
        }
        this.f4213b = 0L;
    }

    protected final void finalize() {
        close();
    }
}
