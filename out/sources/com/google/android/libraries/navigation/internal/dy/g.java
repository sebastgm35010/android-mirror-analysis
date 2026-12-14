package com.google.android.libraries.navigation.internal.dy;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
final class g implements com.google.android.libraries.navigation.internal.dz.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f23346a;

    public g(k kVar) {
        this.f23346a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.f
    public final void a() {
        synchronized (this.f23346a.f23352b) {
            try {
                k kVar = this.f23346a;
                if (!kVar.f23365o) {
                    kVar.f23365o = true;
                    if (kVar.f23364n) {
                        kVar.f23353c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.dy.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                final g gVar = this.f23327a;
                                k kVar2 = gVar.f23346a;
                                com.google.android.libraries.navigation.internal.no.i iVar = kVar2.f23360j;
                                if (iVar == null) {
                                    return;
                                }
                                kVar2.f23367q = com.google.android.libraries.navigation.internal.io.u.a(iVar.f29377n, new com.google.android.libraries.navigation.internal.io.q() { // from class: com.google.android.libraries.navigation.internal.dy.f
                                    @Override // com.google.android.libraries.navigation.internal.io.q
                                    public final void a(Object obj) {
                                        float fA;
                                        g gVar2 = gVar;
                                        if (gVar2.f23346a.f23358h.f() == 2) {
                                            fA = 13.0f;
                                            if (gVar2.f23346a.f23357g.t(new com.google.android.libraries.geo.mapcore.api.model.z())) {
                                                com.google.android.libraries.geo.mapcore.api.model.z zVarB = gVar2.f23346a.f23357g.b();
                                                ar.q(zVarB);
                                                double dE = zVarB.e() * 2000.0d;
                                                k kVar3 = gVar2.f23346a;
                                                com.google.android.libraries.navigation.internal.no.i iVar2 = kVar3.f23360j;
                                                if (iVar2 != null) {
                                                    com.google.android.libraries.navigation.internal.oj.t tVarC = iVar2.c();
                                                    Optional optionalFlatMap = kVar3.f23366p.flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.dy.b
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj2) {
                                                            return Optional.of(((com.google.android.libraries.navigation.internal.qo.a) obj2).b());
                                                        }
                                                    });
                                                    float fFloor = (float) Math.floor(com.google.android.libraries.navigation.internal.oj.j.g(((Float) optionalFlatMap.map(new Function() { // from class: com.google.android.libraries.navigation.internal.dy.d
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj2) {
                                                            return Float.valueOf(((com.google.android.libraries.navigation.internal.qo.c) obj2).b());
                                                        }
                                                    }).orElse(Float.valueOf(tVarC.l()))).floatValue(), (float) (dE + dE), ((Integer) optionalFlatMap.map(new Function() { // from class: com.google.android.libraries.navigation.internal.dy.c
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj2) {
                                                            com.google.android.libraries.navigation.internal.qo.c cVar = (com.google.android.libraries.navigation.internal.qo.c) obj2;
                                                            return Integer.valueOf(Math.min(cVar.d(), cVar.c()));
                                                        }
                                                    }).orElse(Integer.valueOf(Math.min(tVarC.q(), tVarC.p())))).intValue()));
                                                    if (fFloor >= 2.0f && fFloor <= 21.0f) {
                                                        fA = fFloor;
                                                    }
                                                }
                                            }
                                        } else {
                                            fA = gVar2.f23346a.f23359i.a();
                                        }
                                        ap.UI_THREAD.f();
                                        k kVar4 = gVar2.f23346a;
                                        if (kVar4.f23360j != null) {
                                            Optional optional = kVar4.f23366p;
                                            ar.q(optional);
                                            Optional map = optional.map(new Function() { // from class: com.google.android.libraries.navigation.internal.dy.e
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    return com.google.android.libraries.navigation.internal.ol.d.c(((com.google.android.libraries.navigation.internal.qo.a) obj2).a());
                                                }
                                            });
                                            com.google.android.libraries.navigation.internal.no.i iVar3 = gVar2.f23346a.f23360j;
                                            ar.q(iVar3);
                                            com.google.android.libraries.navigation.internal.ol.d dVar = (com.google.android.libraries.navigation.internal.ol.d) map.orElse(iVar3.c().u());
                                            k kVar5 = gVar2.f23346a;
                                            com.google.android.libraries.navigation.internal.ol.f fVar = new com.google.android.libraries.navigation.internal.ol.f();
                                            fVar.f30076f = com.google.android.libraries.navigation.internal.ol.h.LOCATION_ONLY;
                                            fVar.f30072b = fA;
                                            fVar.f30073c = dVar.f30063l;
                                            fVar.f30074d = dVar.f30064m;
                                            fVar.f30075e = com.google.android.libraries.navigation.internal.ol.e.f30068a;
                                            kVar5.f(fVar.a(), false);
                                        }
                                    }
                                }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
