package com.google.android.libraries.geo.mapcore.api.model;

import com.google.android.libraries.navigation.internal.adh.bs;
import com.google.android.libraries.navigation.internal.aef.kg;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import j$.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class bb implements ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f3686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f3687b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.api.model.bb");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final fu f3688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final fu f3689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final fu f3690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final fu f3691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final fu f3692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f3693h;

    static {
        Duration.ofDays(14L).toMillis();
        Duration.ofDays(365L).toMillis();
        f3686a = TimeUnit.MINUTES.toMillis(1L);
        com.google.android.libraries.navigation.internal.acg.an anVar = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
        com.google.android.libraries.navigation.internal.acg.an anVar2 = com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE;
        com.google.android.libraries.navigation.internal.acg.an anVar3 = com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN;
        com.google.android.libraries.navigation.internal.acg.an anVar4 = com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN_DARK;
        com.google.android.libraries.navigation.internal.acg.an anVar5 = com.google.android.libraries.navigation.internal.acg.an.GMM_ROAD_GRAPH;
        com.google.android.libraries.navigation.internal.acg.an anVar6 = com.google.android.libraries.navigation.internal.acg.an.GMM_API_TILE_OVERLAY;
        fu fuVarS = fu.s(anVar, anVar2, anVar3, anVar4, anVar5, anVar6, new com.google.android.libraries.navigation.internal.acg.an[0]);
        f3688c = fuVarS;
        com.google.android.libraries.navigation.internal.acg.an anVar7 = com.google.android.libraries.navigation.internal.acg.an.GMM_TRAFFIC_CAR;
        com.google.android.libraries.navigation.internal.acg.an anVar8 = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_TRAFFIC_V2;
        f3689d = fu.p(anVar7, anVar8);
        f3690e = fu.r(anVar2, anVar3, anVar4, com.google.android.libraries.navigation.internal.acg.an.GMM_AIR_QUALITY_HEATMAP);
        fu.s(com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE, anVar2, anVar3, anVar4, com.google.android.libraries.navigation.internal.acg.an.GMM_LABELS_ONLY, com.google.android.libraries.navigation.internal.acg.an.GMM_BUILDING_3D, new com.google.android.libraries.navigation.internal.acg.an[0]);
        f3691f = fu.s(com.google.android.libraries.navigation.internal.acg.an.EVCS, anVar, anVar8, anVar7, anVar5, com.google.android.libraries.navigation.internal.acg.an.GMM_HIGHLIGHT_RAP, anVar6, com.google.android.libraries.navigation.internal.acg.an.GMM_BUSYNESS, com.google.android.libraries.navigation.internal.acg.an.GMM_AIR_QUALITY, com.google.android.libraries.navigation.internal.acg.an.GMM_CRISIS_WILDFIRES, com.google.android.libraries.navigation.internal.acg.an.GMM_CRISIS_OVERLAY, com.google.android.libraries.navigation.internal.acg.an.GMM_AREA_BUSYNESS, com.google.android.libraries.navigation.internal.acg.an.GMM_BASEMAP_PHOTOS);
        fs fsVar = new fs();
        fsVar.k(fuVarS);
        f3692g = fsVar.c(com.google.android.libraries.navigation.internal.acg.an.GMM_MY_MAPS).i();
    }

    public bb(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f3693h = aVar;
    }

    private final com.google.android.libraries.navigation.internal.nv.v x() {
        return ((com.google.android.libraries.navigation.internal.nv.p) this.f3693h.a()).e();
    }

    private final List y() {
        com.google.android.libraries.navigation.internal.acg.ar arVar = ((com.google.android.libraries.navigation.internal.nv.p) this.f3693h.a()).f().f12561c;
        if (arVar == null) {
            arVar = com.google.android.libraries.navigation.internal.acg.ar.f12640a;
        }
        return arVar.f12643c;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final int a(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return p(anVar) ? 384 : 256;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final long b(com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        long epochMilli = bVar.g().toEpochMilli();
        long jV = v(anVar);
        if (jV == -1) {
            return -1L;
        }
        return ((com.google.android.libraries.navigation.internal.hp.a) bVar).f26024a + ((epochMilli + jV) - bVar.g().toEpochMilli());
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final long c(com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        long jV = v(anVar);
        if (jV == -1) {
            return -1L;
        }
        return bVar.g().toEpochMilli() + jV;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final long d(com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        long epochMilli = bVar.g().toEpochMilli();
        if (r(anVar)) {
            long jW = w(anVar);
            if (jW != -1) {
                return ((com.google.android.libraries.navigation.internal.hp.a) bVar).f26024a + ((epochMilli + jW) - bVar.g().toEpochMilli());
            }
        }
        return -1L;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final long e(com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        if (r(anVar)) {
            long jW = w(anVar);
            if (jW != -1) {
                return bVar.g().toEpochMilli() + jW;
            }
        }
        return -1L;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final com.google.android.libraries.navigation.internal.ya.an f(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return Objects.equals(anVar, com.google.android.libraries.navigation.internal.acg.an.GMM_BUILDING_3D) ? ((com.google.android.libraries.navigation.internal.nv.d) ((com.google.android.libraries.navigation.internal.nv.p) this.f3693h.a()).b()).f29559e : com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final com.google.android.libraries.navigation.internal.acg.al g(com.google.android.libraries.navigation.internal.acg.an anVar) {
        for (com.google.android.libraries.navigation.internal.acg.al alVar : y()) {
            com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
            if (anVarB == null) {
                anVarB = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
            }
            if (anVarB.equals(anVar)) {
                return alVar;
            }
        }
        com.google.android.libraries.navigation.internal.acg.ak akVar = (com.google.android.libraries.navigation.internal.acg.ak) com.google.android.libraries.navigation.internal.acg.al.f12593a.q();
        if (!akVar.f15117b.G()) {
            akVar.x();
        }
        com.google.android.libraries.navigation.internal.acg.al alVar2 = (com.google.android.libraries.navigation.internal.acg.al) akVar.f15117b;
        alVar2.f12596c = anVar.af;
        alVar2.f12595b |= 1;
        return (com.google.android.libraries.navigation.internal.acg.al) akVar.v();
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final com.google.android.libraries.navigation.internal.acg.al h(String str) {
        for (com.google.android.libraries.navigation.internal.acg.al alVar : y()) {
            if (alVar.f12604k.equals(str)) {
                return alVar;
            }
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f3687b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(788)).s("PaintRequestTemplate does not exist for %s", str);
        com.google.android.libraries.navigation.internal.acg.ak akVar = (com.google.android.libraries.navigation.internal.acg.ak) com.google.android.libraries.navigation.internal.acg.al.f12593a.q();
        if (!akVar.f15117b.G()) {
            akVar.x();
        }
        com.google.android.libraries.navigation.internal.acg.al alVar2 = (com.google.android.libraries.navigation.internal.acg.al) akVar.f15117b;
        str.getClass();
        alVar2.f12595b |= 64;
        alVar2.f12604k = str;
        return (com.google.android.libraries.navigation.internal.acg.al) akVar.v();
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final String i(com.google.android.libraries.navigation.internal.acg.an anVar) {
        String strA = g(anVar).f12604k;
        if (com.google.android.libraries.navigation.internal.ya.aq.c(strA)) {
            if (anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE) {
                return "m";
            }
            strA = com.google.android.libraries.navigation.internal.ya.c.a(anVar.name());
            if (strA.startsWith("gmm_")) {
                return strA.replaceFirst("gmm_", "");
            }
        }
        return strA;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean j(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return fu.r(com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN, com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN_DARK, com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE, com.google.android.libraries.navigation.internal.acg.an.GMM_AIR_QUALITY_HEATMAP).contains(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean k(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return fu.s(com.google.android.libraries.navigation.internal.acg.an.GMM_REALTIME, com.google.android.libraries.navigation.internal.acg.an.GMM_TRANSIT, com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BICYCLING_OVERLAY, com.google.android.libraries.navigation.internal.acg.an.GMM_HIGHLIGHT_RAP, com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIGHT_HIGHLIGHTING, com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIT, com.google.android.libraries.navigation.internal.acg.an.GMM_MAJOR_EVENT, com.google.android.libraries.navigation.internal.acg.an.GMM_COVID19, com.google.android.libraries.navigation.internal.acg.an.GMM_CRISIS_OVERLAY, com.google.android.libraries.navigation.internal.acg.an.GMM_CRISIS_WILDFIRES, com.google.android.libraries.navigation.internal.acg.an.GMM_AIR_QUALITY_HEATMAP).contains(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean l(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return !fu.s(com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN, com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN_DARK, com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE, com.google.android.libraries.navigation.internal.acg.an.GMM_API_TILE_OVERLAY, com.google.android.libraries.navigation.internal.acg.an.GMM_TRANSIT, com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BICYCLING_OVERLAY, com.google.android.libraries.navigation.internal.acg.an.GMM_HIGHLIGHT_RAP, com.google.android.libraries.navigation.internal.acg.an.GMM_AIR_QUALITY_HEATMAP).contains(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean m(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return fu.s(com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE, com.google.android.libraries.navigation.internal.acg.an.GMM_API_TILE_OVERLAY, com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIGHT_HIGHLIGHTING, com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIT, com.google.android.libraries.navigation.internal.acg.an.GMM_MAJOR_EVENT, com.google.android.libraries.navigation.internal.acg.an.GMM_COVID19, com.google.android.libraries.navigation.internal.acg.an.GMM_CRISIS_OVERLAY, com.google.android.libraries.navigation.internal.acg.an.GMM_CRISIS_WILDFIRES, com.google.android.libraries.navigation.internal.acg.an.GMM_AIR_QUALITY_HEATMAP).contains(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean n(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return !f3691f.contains(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean o(com.google.android.libraries.navigation.internal.acg.an anVar) {
        for (com.google.android.libraries.navigation.internal.acg.al alVar : y()) {
            com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
            if (anVarB == null) {
                anVarB = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
            }
            if (anVarB == anVar) {
                if ((alVar.f12595b & 32) == 0) {
                    break;
                }
                com.google.android.libraries.navigation.internal.acg.p pVar = alVar.f12603j;
                if (pVar == null) {
                    pVar = com.google.android.libraries.navigation.internal.acg.p.f12859a;
                }
                if (pVar.f12861b) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean p(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return f3690e.contains(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean q(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return f3689d.contains(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean r(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return !f3688c.contains(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean s(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return p(anVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.ba
    public final boolean t(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return !f3692g.contains(anVar);
    }

    protected final long u(com.google.android.libraries.navigation.internal.acg.an anVar) {
        for (com.google.android.libraries.navigation.internal.acg.al alVar : y()) {
            if ((alVar.f12595b & 8) != 0) {
                com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
                if (anVarB == null) {
                    anVarB = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                }
                if (anVarB == anVar) {
                    int i7 = alVar.f12601h;
                    if (i7 != -1) {
                        return TimeUnit.SECONDS.toMillis(i7);
                    }
                    return -1L;
                }
            }
        }
        kg kgVar = ((com.google.android.libraries.navigation.internal.nv.h) x()).f29641c;
        if (!new bs(kgVar.f17389d, kg.f17385a).contains(anVar)) {
            for (com.google.android.libraries.navigation.internal.aef.ai aiVar : kgVar.f17390e) {
                if (new bs(aiVar.f16333d, com.google.android.libraries.navigation.internal.aef.ai.f16329a).contains(anVar)) {
                    return TimeUnit.SECONDS.toMillis(aiVar.f16332c);
                }
            }
            return TimeUnit.SECONDS.toMillis(kgVar.f17388c);
        }
        return -1L;
    }

    public final long v(com.google.android.libraries.navigation.internal.acg.an anVar) {
        long jU = u(anVar);
        return q(anVar) ? jU + f3686a : jU;
    }

    public final long w(com.google.android.libraries.navigation.internal.acg.an anVar) {
        for (com.google.android.libraries.navigation.internal.acg.al alVar : y()) {
            if ((alVar.f12595b & 16) != 0) {
                com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(alVar.f12596c);
                if (anVarB == null) {
                    anVarB = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                }
                if (anVarB == anVar) {
                    int i7 = alVar.f12602i;
                    if (i7 != -1) {
                        return TimeUnit.SECONDS.toMillis(i7);
                    }
                    return -1L;
                }
            }
        }
        if (r(anVar)) {
            return q(anVar) ? u(anVar) : TimeUnit.MINUTES.toMillis(((com.google.android.libraries.navigation.internal.nv.h) x()).f29642d);
        }
        return -1L;
    }
}
