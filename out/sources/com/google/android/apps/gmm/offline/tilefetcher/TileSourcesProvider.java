package com.google.android.apps.gmm.offline.tilefetcher;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class TileSourcesProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f2743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2744b = nativeInitTileSourcesProvider();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ez f2745c;

    static {
        NativeHelper.c();
        nativeInitClass();
        f2743a = j.e("com.google.android.apps.gmm.offline.tilefetcher.TileSourcesProvider");
    }

    public TileSourcesProvider(ez ezVar) {
        this.f2745c = ezVar;
    }

    @UsedByNative
    private long createTileSourcePtrForFetchingCookie(byte[] bArr) {
        try {
            bi biVarV = bi.v(com.google.android.libraries.navigation.internal.abr.b.f10822a, bArr, 0, bArr.length, ar.b());
            bi.I(biVarV);
            c cVar = (c) this.f2745c.get((com.google.android.libraries.navigation.internal.abr.b) biVarV);
            if (cVar != null) {
                return cVar.a();
            }
            return 0L;
        } catch (cc e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2743a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 423)).o();
            return 0L;
        }
    }

    @UsedByNative
    private long[] createTileSourcePtrs() {
        com.google.android.libraries.navigation.internal.za.f fVar = new com.google.android.libraries.navigation.internal.za.f(10);
        nj njVarListIterator = this.f2745c.entrySet().listIterator();
        while (njVarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) njVarListIterator.next();
            long jA = ((c) entry.getValue()).a();
            if (jA == 0) {
                int iA = com.google.android.libraries.navigation.internal.abr.d.a(((com.google.android.libraries.navigation.internal.abr.b) entry.getKey()).f10825c);
                if (iA == 0) {
                    iA = com.google.android.libraries.navigation.internal.abr.d.f10827a;
                }
                com.google.android.libraries.navigation.internal.abr.d.toString$ar$edu$3a3ec22c_0(iA);
            } else {
                fVar.b(jA);
            }
        }
        long[] jArrC = fVar.a().c();
        int length = jArrC.length;
        return jArrC;
    }

    private static native void nativeDestroyTileSourcesProvider(long j7);

    private static native boolean nativeInitClass();

    private native long nativeInitTileSourcesProvider();

    public final synchronized long a() {
        return this.f2744b;
    }

    public final synchronized void b() {
        long j7 = this.f2744b;
        if (j7 != 0) {
            nativeDestroyTileSourcesProvider(j7);
            this.f2744b = 0L;
        }
    }
}
