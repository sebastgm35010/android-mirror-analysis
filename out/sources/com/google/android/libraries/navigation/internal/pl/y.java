package com.google.android.libraries.navigation.internal.pl;

import android.content.res.Resources;
import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.ps.bc;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.qd.ce;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class y {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f32072x = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pl.y");
    private final boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ax f32073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f32074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.x f32075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f32076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pn.d f32077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ce f32078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f32079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ih.e f32080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ScheduledExecutorService f32081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Executor f32082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oo.e f32083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final cm f32084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f32085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oy.b f32086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final aw f32087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ag f32088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ba f32089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ax f32090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f32091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final br f32092t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f32093u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f32094v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qb.a f32095w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jx.c f32096y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f32097z;

    public y(ax axVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.ps.x xVar, com.google.android.libraries.navigation.internal.oj.t tVar, aw awVar, ce ceVar, com.google.android.libraries.navigation.internal.oy.b bVar, k kVar, com.google.android.libraries.navigation.internal.pn.d dVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.ih.e eVar, ScheduledExecutorService scheduledExecutorService, Executor executor, com.google.android.libraries.navigation.internal.oo.e eVar2, cm cmVar, com.google.android.libraries.navigation.internal.jx.c cVar, com.google.android.libraries.navigation.internal.kc.b bVar3, boolean z6, ag agVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.qb.a aVar3, ba baVar, br brVar, com.google.android.libraries.navigation.internal.aei.a aVar4, boolean z7) {
        this.f32073a = axVar;
        this.f32074b = aVar;
        this.f32075c = xVar;
        this.f32085m = tVar;
        this.f32087o = awVar;
        this.f32078f = ceVar;
        this.f32086n = bVar;
        this.f32076d = kVar;
        this.f32077e = dVar;
        this.f32079g = bVar2;
        this.f32080h = eVar;
        this.f32081i = scheduledExecutorService;
        this.f32082j = executor;
        this.f32083k = eVar2;
        this.f32084l = cmVar;
        this.f32096y = cVar;
        this.f32097z = bVar3;
        this.A = z6;
        this.f32088p = agVar;
        this.f32091s = aVar2;
        this.f32095w = aVar3;
        this.f32089q = baVar;
        this.f32090r = new com.google.android.libraries.geo.mapcore.api.model.ax(baVar);
        this.f32092t = brVar;
        this.f32093u = aVar4;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    private final x f(aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qe.k kVar, Resources resources, bc bcVar, boolean z6, com.google.android.libraries.navigation.internal.pz.f fVar, List list) {
        int i7;
        boolean z7;
        int i8;
        if (awVar.f3671c.equals(an.EVCS)) {
            ((com.google.android.libraries.navigation.internal.ye.h) f32072x.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 991)).p("EVCS tiles should use EvcsTileOverlay instead of TileOverlay.");
        }
        ba baVar = this.f32089q;
        an anVar = awVar.f3671c;
        boolean z8 = this.A;
        boolean zP = baVar.p(anVar);
        boolean z9 = z8 && zP;
        com.google.android.libraries.navigation.internal.pz.f fVarF = fVar.f(fVar.d() && zP);
        ax axVar = this.f32073a;
        com.google.android.libraries.navigation.internal.aei.a aVar = this.f32074b;
        com.google.android.libraries.navigation.internal.ps.x xVar = this.f32075c;
        com.google.android.libraries.navigation.internal.oj.t tVar = this.f32085m;
        com.google.android.libraries.navigation.internal.oy.b bVar = this.f32086n;
        k kVar2 = this.f32076d;
        com.google.android.libraries.navigation.internal.pn.d dVar = this.f32077e;
        com.google.android.libraries.navigation.internal.mb.b bVar2 = this.f32079g;
        com.google.android.libraries.navigation.internal.ih.e eVar = this.f32080h;
        ScheduledExecutorService scheduledExecutorService = this.f32081i;
        Executor executor = this.f32082j;
        com.google.android.libraries.navigation.internal.oo.e eVar2 = this.f32083k;
        com.google.android.libraries.navigation.internal.kc.b bVar3 = this.f32097z;
        com.google.android.libraries.navigation.internal.aff.a aVar2 = this.f32091s;
        com.google.android.libraries.navigation.internal.qb.a aVar3 = this.f32095w;
        ba baVar2 = this.f32089q;
        boolean zBooleanValue = ((Boolean) this.f32092t.a()).booleanValue();
        com.google.android.libraries.navigation.internal.aei.a aVar4 = this.f32093u;
        an anVar2 = awVar.f3671c;
        int iA = baVar2.a(anVar2);
        boolean zM = baVar2.m(anVar2);
        boolean zK = baVar2.k(anVar2);
        boolean zJ = baVar2.j(anVar2);
        boolean zL = baVar2.l(anVar2);
        com.google.android.libraries.navigation.internal.ya.a aVar5 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        baVar2.f(anVar2).g();
        int iOrdinal = anVar2.ordinal();
        int i9 = 2;
        if (iOrdinal == 3) {
            i7 = 4;
        } else if (iOrdinal == 22 || iOrdinal == 24) {
            i7 = i9;
        } else if (iOrdinal != 26) {
            i7 = 8;
            if (iOrdinal == 40) {
                i9 = 0;
            } else if (iOrdinal == 5) {
                ar.a(false);
                i8 = 30;
                i9 = i8;
                i7 = i9;
            } else if (iOrdinal == 6) {
                i9 = 0;
                i7 = i9;
            } else if (iOrdinal == 9) {
                i7 = 4;
            } else {
                if (iOrdinal == 10) {
                    throw new IllegalArgumentException("You are creating a TileOverlay for indoor, you should be creating an IndoorTileOverlay instead.");
                }
                switch (iOrdinal) {
                    default:
                        switch (iOrdinal) {
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                                i8 = -1;
                                i9 = i8;
                                i7 = i9;
                                break;
                        }
                    case 16:
                    case 17:
                    case 18:
                        i9 = 8;
                        break;
                }
            }
        } else {
            i8 = -1;
            i9 = i8;
            i7 = i9;
        }
        ar.q(aVar2);
        com.google.android.libraries.navigation.internal.nv.v vVar = (com.google.android.libraries.navigation.internal.nv.v) aVar2.a();
        if (anVar2 == an.GMM_VECTOR_BASE) {
            z7 = fVarF.b() != com.google.android.libraries.navigation.internal.pz.e.f33112o;
        } else {
            if (anVar2 == an.GMM_SATELLITE || anVar2 == an.GMM_AIR_QUALITY_HEATMAP) {
                float f7 = resources.getDisplayMetrics().density;
                float fMax = Math.max(1.0f, (vVar.b() > 0.0f ? vVar.b() : 1.0f) * f7);
                if (z9) {
                    fMax = Math.max(1.0f, f7);
                }
                iA = Math.round(fMax * 256.0f);
            }
            z7 = z6;
        }
        return new x(axVar, tVar, awVar, caVar, kVar, new com.google.android.libraries.navigation.internal.po.j(axVar, aVar, xVar, awVar, caVar, kVar, zM, i7, z7, bVar, dVar, bVar2, executor, baVar2, fVarF, null), kVar2, dVar, bVar2, scheduledExecutorService, new com.google.android.libraries.navigation.internal.ql.f(eVar, bVar2), eVar2, bcVar, bVar3, i9, zK, iA, zJ, zL, aVar2, aVar3, baVar2, zBooleanValue, aVar4, false, z7 && vVar.i(), null, aVar5);
    }

    public final x a(an anVar, ca caVar, Resources resources, com.google.android.libraries.navigation.internal.pz.f fVar, boolean z6) {
        return b(this.f32090r.a(anVar), caVar, resources, fVar, z6, null);
    }

    public final x b(aw awVar, ca caVar, Resources resources, com.google.android.libraries.navigation.internal.pz.f fVar, boolean z6, List list) {
        return f(awVar, caVar, this.f32078f.b(awVar, caVar), resources, null, z6, fVar, null);
    }

    public final x c(aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qe.k kVar, Resources resources, bc bcVar, boolean z6) {
        return f(awVar, caVar, kVar, resources, bcVar, z6, com.google.android.libraries.navigation.internal.pz.g.f33123a.a(false), null);
    }

    public final x d(aw awVar, ca caVar, Resources resources, boolean z6, List list) {
        return b(awVar, caVar, resources, com.google.android.libraries.navigation.internal.pz.g.f33123a.a(z6), false, null);
    }

    public final x e(an anVar, ca caVar, Resources resources) {
        ce ceVar = this.f32078f;
        aw awVarA = this.f32090r.a(anVar);
        return c(awVarA, caVar, ceVar.b(awVarA, caVar), resources, null, true);
    }
}
