package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
final class fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yc.ez f30724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yc.ez f30725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.np.q f30726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yc.ez f30727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30728e;

    public fg(com.google.android.libraries.navigation.internal.np.q qVar, final com.google.android.libraries.navigation.internal.aff.a aVar) {
        com.google.android.libraries.navigation.internal.acg.an anVar;
        com.google.android.libraries.navigation.internal.acg.an anVar2 = com.google.android.libraries.navigation.internal.acg.an.GMM_BASEMAP_PERSONALIZATION;
        ff ffVar = ff.ENABLE_AT_STARTUP;
        com.google.android.libraries.navigation.internal.acg.an anVar3 = com.google.android.libraries.navigation.internal.acg.an.GMM_LOCAL_RECOMMENDATIONS;
        com.google.android.libraries.navigation.internal.acg.an anVar4 = com.google.android.libraries.navigation.internal.acg.an.EVCS;
        com.google.android.libraries.navigation.internal.acg.an anVar5 = com.google.android.libraries.navigation.internal.acg.an.GMM_BUSYNESS;
        com.google.android.libraries.navigation.internal.acg.an anVar6 = com.google.android.libraries.navigation.internal.acg.an.GMM_AREA_BUSYNESS;
        com.google.android.libraries.navigation.internal.acg.an anVar7 = com.google.android.libraries.navigation.internal.acg.an.GMM_BASEMAP_PHOTOS;
        com.google.android.libraries.navigation.internal.acg.an anVar8 = com.google.android.libraries.navigation.internal.acg.an.ADDITIVE_STATIC_LABELS;
        com.google.android.libraries.navigation.internal.acg.an anVar9 = com.google.android.libraries.navigation.internal.acg.an.GMM_CRISIS_OVERLAY;
        ff ffVar2 = ff.ENABLE_AFTER_STARTUP;
        com.google.android.libraries.navigation.internal.acg.an anVar10 = com.google.android.libraries.navigation.internal.acg.an.MAPS_WAYFINDING;
        ff ffVar3 = ff.ENABLE_WHEN_INTENTED;
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar2, ffVar);
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar3, ffVar);
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar4, ffVar);
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar5, ffVar);
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar6, ffVar);
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar7, ffVar);
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar8, ffVar);
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar9, ffVar2);
        com.google.android.libraries.navigation.internal.yc.bo.a(anVar10, ffVar3);
        lw lwVarA = lw.a(9, new Object[]{anVar2, ffVar, anVar3, ffVar, anVar4, ffVar, anVar5, ffVar, anVar6, ffVar, anVar7, ffVar, anVar8, ffVar, anVar9, ffVar2, anVar10, ffVar3});
        Object objA = aVar.a();
        HashSet hashSetE = ml.e(anVar3, anVar2, anVar6, anVar7, anVar8, anVar5);
        if (((com.google.android.libraries.navigation.internal.nv.l) objA).d()) {
            anVar = anVar3;
            hashSetE.remove(anVar);
        } else {
            anVar = anVar3;
        }
        com.google.android.libraries.navigation.internal.yc.fu.n(hashSetE);
        this.f30726c = qVar;
        com.google.android.libraries.navigation.internal.yc.ev evVar = new com.google.android.libraries.navigation.internal.yc.ev();
        evVar.e(anVar2, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.ey
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).k());
            }
        });
        evVar.e(anVar, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.fa
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).u());
            }
        });
        evVar.e(anVar4, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.fb
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).r());
            }
        });
        evVar.e(anVar5, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.fc
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).m());
            }
        });
        evVar.e(anVar6, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.fd
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).i());
            }
        });
        evVar.e(anVar7, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.fe
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).l());
            }
        });
        evVar.e(anVar9, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.es
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).n());
            }
        });
        evVar.e(anVar10, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.et
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).v());
            }
        });
        evVar.e(anVar8, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.eu
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).f());
            }
        });
        this.f30727d = evVar.d();
        this.f30725b = com.google.android.libraries.navigation.internal.yc.ez.l(anVar, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.ev
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).A());
            }
        }, anVar2, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.ez
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.FALSE;
            }
        });
        this.f30724a = lwVarA;
        this.f30728e = ((com.google.android.libraries.navigation.internal.nv.l) aVar.a()).J();
    }

    public final com.google.android.libraries.navigation.internal.yc.fu a() {
        return this.f30724a.keySet();
    }

    final boolean b(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return ((Boolean) ((com.google.android.libraries.navigation.internal.ya.br) this.f30725b.getOrDefault(anVar, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.ew
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.FALSE;
            }
        })).a()).booleanValue();
    }

    final boolean c(com.google.android.libraries.navigation.internal.acg.an anVar) {
        if (this.f30726c.a(anVar)) {
            return ((Boolean) ((com.google.android.libraries.navigation.internal.ya.br) this.f30727d.getOrDefault(anVar, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.ex
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    return Boolean.FALSE;
                }
            })).a()).booleanValue();
        }
        return false;
    }

    final boolean d(boolean z6) {
        return this.f30728e == com.google.android.libraries.navigation.internal.abd.bf.f9991d && z6;
    }
}
