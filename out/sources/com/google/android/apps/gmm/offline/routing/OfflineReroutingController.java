package com.google.android.apps.gmm.offline.routing;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.internal.ya.br;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class OfflineReroutingController implements a, h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f2716d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.offline.routing.OfflineReroutingController");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2717a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2718b;

    static {
        NativeHelper.c();
        nativeInitClass();
    }

    public OfflineReroutingController(com.google.android.libraries.navigation.internal.fe.b bVar) {
        this.f2718b = 0L;
        File file = new File(bVar.f24372b.getFilesDir(), String.valueOf(com.google.android.libraries.navigation.internal.fe.b.f24371a).concat("rerouting"));
        com.google.android.libraries.navigation.internal.fg.e eVar = com.google.android.libraries.navigation.internal.fg.e.f24393a;
        com.google.android.libraries.navigation.internal.abm.e eVar2 = (com.google.android.libraries.navigation.internal.abm.e) com.google.android.libraries.navigation.internal.abm.f.f10797a.q();
        eVar.b();
        if (!eVar2.f15117b.G()) {
            eVar2.x();
        }
        com.google.android.libraries.navigation.internal.abm.f fVar = (com.google.android.libraries.navigation.internal.abm.f) eVar2.f15117b;
        fVar.f10799b |= 1;
        fVar.f10800c = "disabled";
        File file2 = new File(file, ((com.google.android.libraries.navigation.internal.abm.f) eVar2.v()).f10800c);
        long jNativeInitRerouting = nativeInitRerouting(file2.getPath(), file2.getPath());
        this.f2718b = jNativeInitRerouting;
        if (jNativeInitRerouting == 0) {
            throw new NullPointerException("Could not initialize native OfflineRerouting object.");
        }
    }

    private native void nativeAddRoadGraphTile(long j7, byte[] bArr, int i7, long j8);

    private native void nativeDestroyRerouting(long j7);

    private native void nativeExpireAllRoadGraphTilesOlderThan(long j7, long j8);

    private native int[] nativeGetAvailableVersionsForSnaptile(long j7, int i7, int i8);

    private native byte[] nativeGetLocalizedSnaptile(long j7, String str, String str2, int i7, int i8, int i9);

    private native byte[] nativeGetReroute(long j7, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i7);

    private native byte[] nativeGetSnaptile(long j7, int i7, int i8, int i9);

    private native byte[] nativeGetSnaptileMetadata(long j7, int i7);

    private static native boolean nativeInitClass();

    private static native long nativeInitRerouting(String str, String str2);

    private native byte[] nativeQuerySnaptiles(long j7, byte[] bArr);

    private native void nativeTrimToSize(long j7, long j8, long j9);

    @Override // com.google.android.apps.gmm.offline.routing.NativeCapableSnaptileProvider
    public final long a() {
        return this.f2718b;
    }

    @Override // com.google.android.apps.gmm.offline.routing.a
    public final void b(byte[] bArr, int i7, long j7) {
        nativeAddRoadGraphTile(this.f2718b, bArr, i7, j7);
    }

    @Override // com.google.android.apps.gmm.offline.routing.a
    public final void c(long j7) {
        nativeExpireAllRoadGraphTilesOlderThan(this.f2718b, j7);
    }

    @Override // com.google.android.apps.gmm.offline.routing.a
    public final void d(long j7) {
        nativeTrimToSize(this.f2718b, 52428800L, j7);
    }

    @Override // com.google.android.apps.gmm.offline.routing.m
    public final Object e(br brVar) {
        com.google.android.apps.gmm.jni.util.c e7;
        Object obj;
        long j7 = this.f2718b;
        byte[] bArr = i.f2725a;
        com.google.android.apps.gmm.jni.util.c cVar = null;
        try {
            nativeBeginRoadGraphTileWork(j7);
            try {
                Object objA = brVar.a();
                try {
                    nativeEndRoadGraphTileWork(j7);
                    obj = objA;
                    e7 = null;
                } catch (com.google.android.apps.gmm.jni.util.c e8) {
                    e7 = e8;
                    obj = null;
                }
            } catch (com.google.android.apps.gmm.jni.util.c e9) {
                try {
                    nativeEndRoadGraphTileWork(j7);
                    obj = null;
                    cVar = e9;
                    e7 = null;
                } catch (com.google.android.apps.gmm.jni.util.c e10) {
                    cVar = e9;
                    e7 = e10;
                    obj = null;
                }
            } catch (Throwable th) {
                try {
                    nativeEndRoadGraphTileWork(j7);
                } catch (com.google.android.apps.gmm.jni.util.c unused) {
                }
                throw th;
            }
            i.a(cVar);
            i.a(e7);
            return obj;
        } catch (com.google.android.apps.gmm.jni.util.c e11) {
            i.a(e11);
            return null;
        }
    }

    @Override // com.google.android.apps.gmm.offline.routing.l
    public final byte[] f(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i7) {
        try {
            return nativeGetReroute(this.f2718b, bArr, bArr2, bArr3, bArr4, i7);
        } catch (RuntimeException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2716d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 420)).o();
            return i.f2725a;
        }
    }

    protected final void finalize() {
        long j7 = this.f2718b;
        if (j7 != 0) {
            nativeDestroyRerouting(j7);
            this.f2718b = 0L;
        }
    }

    @Override // com.google.android.apps.gmm.offline.routing.m
    public final byte[] g(byte[] bArr) {
        return nativeQuerySnaptiles(this.f2718b, bArr);
    }

    @Override // com.google.android.apps.gmm.offline.routing.h
    public native void nativeBeginRoadGraphTileWork(long j7);

    @Override // com.google.android.apps.gmm.offline.routing.h
    public native void nativeEndRoadGraphTileWork(long j7);

    @Override // com.google.android.apps.gmm.offline.routing.h
    public native void nativePerformExpensiveInitialization(long j7);
}
