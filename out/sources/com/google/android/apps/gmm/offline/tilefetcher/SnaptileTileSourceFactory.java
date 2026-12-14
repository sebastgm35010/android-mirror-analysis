package com.google.android.apps.gmm.offline.tilefetcher;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.apps.gmm.offline.routing.NativeCapableSnaptileProvider;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.ya.br;

/* JADX INFO: loaded from: classes3.dex */
final class SnaptileTileSourceFactory implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final br f2738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SnaptileTileWorkScheduler f2739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f2740c;

    static {
        NativeHelper.c();
        nativeInitClass();
    }

    public SnaptileTileSourceFactory(br brVar, SnaptileTileWorkScheduler snaptileTileWorkScheduler, com.google.android.libraries.navigation.internal.abr.b bVar) {
        this.f2738a = brVar;
        this.f2739b = snaptileTileWorkScheduler;
        this.f2740c = bVar.k();
    }

    private static native boolean nativeInitClass();

    private static native long nativeInitSnaptileTileSource(NativeCapableSnaptileProvider nativeCapableSnaptileProvider, long j7, SnaptileTileWorkScheduler snaptileTileWorkScheduler, byte[] bArr);

    @Override // com.google.android.apps.gmm.offline.tilefetcher.c
    public final long a() {
        com.google.android.apps.gmm.offline.routing.a aVar;
        synchronized (this) {
            aVar = ((e) this.f2738a).f2749a;
            int i7 = f.f2751b;
        }
        long jA = aVar.a();
        if (jA == 0) {
            return 0L;
        }
        return nativeInitSnaptileTileSource(aVar, jA, this.f2739b, this.f2740c.B());
    }
}
