package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.nj;

/* JADX INFO: loaded from: classes4.dex */
final class gx implements hh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.io.d f30844a;

    public gx(final he heVar, final dr drVar, int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 > 0);
        this.f30844a = new com.google.android.libraries.navigation.internal.io.d(i7, new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.gw
            @Override // java.lang.Runnable
            public final void run() {
                dr drVar2 = drVar;
                com.google.android.libraries.navigation.internal.yc.fu fuVarI = drVar2.i();
                he heVar2 = heVar;
                synchronized (heVar2.f30862e) {
                    try {
                        nj njVarListIterator = fuVarI.listIterator();
                        while (njVarListIterator.hasNext()) {
                            if (heVar2.f30861d.c((com.google.android.libraries.geo.mapcore.internal.vector.gl.n) njVarListIterator.next()) == null) {
                                return;
                            }
                        }
                        drVar2.k(true);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ow.hh
    public final void a() {
        this.f30844a.a();
    }
}
