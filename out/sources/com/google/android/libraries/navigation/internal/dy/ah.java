package com.google.android.libraries.navigation.internal.dy;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
final class ah implements com.google.android.libraries.navigation.internal.oq.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f23335a;

    public ah(ai aiVar) {
        this.f23335a = aiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oq.p
    public final void aD(com.google.android.libraries.navigation.internal.oq.ac acVar) {
        if (this.f23335a.f23340e == null || !acVar.a()) {
            return;
        }
        ai aiVar = this.f23335a;
        ap apVar = ap.UI_THREAD;
        apVar.f();
        final com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
        if (true != aiVar.f23344i.f23350a.f23357g.t(zVar)) {
            zVar = null;
        }
        if (zVar != null) {
            if (((double) (((Float) aiVar.f23339d.map(new Function() { // from class: com.google.android.libraries.navigation.internal.dy.af
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Float.valueOf(com.google.android.libraries.geo.mapcore.api.model.h.c(((com.google.android.libraries.navigation.internal.nz.b) ((com.google.android.libraries.navigation.internal.qo.a) obj).a()).f29701a).h(zVar));
                }
            }).orElse(Float.valueOf(aiVar.f23338c.u().f30061j.h(zVar)))).floatValue() / com.google.android.libraries.navigation.internal.oj.j.c(aiVar.f23338c))) / ((double) ((Float) aiVar.f23339d.map(new Function() { // from class: com.google.android.libraries.navigation.internal.dy.ae
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Float.valueOf(((com.google.android.libraries.navigation.internal.qo.a) obj).b().b());
                }
            }).orElse(Float.valueOf(aiVar.f23338c.l()))).floatValue()) < 20.0d) {
                com.google.android.libraries.navigation.internal.pu.a aVar = this.f23335a.f23340e;
                ar.q(aVar);
                if (aVar == com.google.android.libraries.navigation.internal.pu.a.COMPASS) {
                    ai aiVar2 = this.f23335a;
                    apVar.f();
                    if (Math.abs(com.google.android.libraries.navigation.internal.hp.l.e(((Float) aiVar2.f23339d.map(new Function() { // from class: com.google.android.libraries.navigation.internal.dy.ag
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Float.valueOf(((com.google.android.libraries.navigation.internal.nz.b) ((com.google.android.libraries.navigation.internal.qo.a) obj).a()).f29702b);
                        }
                    }).orElse(Float.valueOf(aiVar2.f23338c.u().f30064m))).floatValue() - aiVar2.f23344i.f23350a.f23357g.a())) > 10.0f) {
                        aVar = com.google.android.libraries.navigation.internal.pu.a.TRACKING;
                    }
                }
                ai aiVar3 = this.f23335a;
                apVar.f();
                if (aVar == com.google.android.libraries.navigation.internal.pu.a.OFF) {
                    ((com.google.android.libraries.navigation.internal.ye.h) k.f23351a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 391)).p("Attempted to snap back to AutoPanMode.OFF");
                } else {
                    j jVar = aiVar3.f23344i;
                    com.google.android.libraries.navigation.internal.no.i iVar = jVar.f23350a.f23360j;
                    if (iVar != null) {
                        com.google.android.libraries.navigation.internal.ol.d dVarU = iVar.c().u();
                        com.google.android.libraries.navigation.internal.ol.f fVar = new com.google.android.libraries.navigation.internal.ol.f();
                        fVar.f30075e = dVarU.f30065n;
                        fVar.f30073c = dVarU.f30063l;
                        fVar.f30072b = dVarU.f30062k;
                        if (aVar == com.google.android.libraries.navigation.internal.pu.a.TRACKING) {
                            fVar.f30074d = dVarU.f30064m;
                            fVar.f30076f = com.google.android.libraries.navigation.internal.ol.h.LOCATION_ONLY;
                        } else {
                            fVar.f30076f = com.google.android.libraries.navigation.internal.ol.h.LOCATION_AND_BEARING;
                        }
                        jVar.f23350a.f(fVar.a(), false);
                    }
                }
                this.f23335a.f23340e = null;
                return;
            }
        }
        this.f23335a.f23340e = null;
    }
}
