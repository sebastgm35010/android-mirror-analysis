package com.google.android.apps.gmm.offline.tilefetcher;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.apps.gmm.offline.settings.dataview.OfflineDataViewProvider;

/* JADX INFO: loaded from: classes3.dex */
final class NativeOfflineTileController implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f2735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TileSourcesProvider f2736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OfflineDataViewProvider f2737c;

    static {
        NativeHelper.c();
        nativeInitClass();
    }

    public NativeOfflineTileController(TileSourcesProvider tileSourcesProvider, OfflineDataViewProvider offlineDataViewProvider) {
        this.f2735a = 0L;
        this.f2736b = tileSourcesProvider;
        this.f2737c = offlineDataViewProvider;
        long jNativeInitOfflineTileController = nativeInitOfflineTileController(tileSourcesProvider.a(), offlineDataViewProvider.a(), false);
        this.f2735a = jNativeInitOfflineTileController;
        if (jNativeInitOfflineTileController == 0) {
            throw new NullPointerException("Could not initialize native OfflineTileController object.");
        }
    }

    private native void nativeDestroyOfflineTileController(long j7);

    private static native boolean nativeInitClass();

    private native long nativeInitOfflineTileController(long j7, long j8, boolean z6);

    @Override // com.google.android.apps.gmm.offline.tilefetcher.b
    public final synchronized long a() {
        return this.f2735a;
    }

    protected final synchronized void finalize() {
        try {
            long j7 = this.f2735a;
            if (j7 != 0) {
                nativeDestroyOfflineTileController(j7);
                this.f2735a = 0L;
            }
            this.f2736b.b();
            this.f2737c.b();
        } catch (Throwable th) {
            throw th;
        }
    }
}
