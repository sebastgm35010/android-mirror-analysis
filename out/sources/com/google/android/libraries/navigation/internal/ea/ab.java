package com.google.android.libraries.navigation.internal.ea;

import android.content.res.Resources;
import com.google.android.libraries.geo.mapcore.renderer.cg;
import com.google.android.libraries.navigation.internal.aef.bo;
import com.google.android.libraries.navigation.internal.aef.bs;
import com.google.android.libraries.navigation.internal.oq.af;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.z f23480i = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f23481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f23482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f23483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ec.b f23484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f23485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f23486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f23487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f23488h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oq.s f23489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f23490k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Executor f23491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.e f23492m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Resources f23493n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final bs f23494o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final k f23495p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f23496q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final aa f23497r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final aa f23498s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final k f23499t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final g f23500u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f23501v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f23502w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f23503x = true;

    public ab(bs bsVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.ir.e eVar, Resources resources, l lVar, boolean z6, int i7, com.google.android.libraries.navigation.internal.gc.e eVar2, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ec.b bVar, boolean z7, Executor executor) {
        this.f23496q = false;
        this.f23489j = sVar;
        this.f23490k = eVar;
        this.f23481a = lVar;
        this.f23492m = eVar2;
        this.f23493n = resources;
        this.f23484d = bVar;
        this.f23494o = bsVar;
        this.f23491l = executor;
        this.f23488h = e(bVar.f23653t);
        f fVar = new f(eVar, lVar, dVar, new e(lVar, z6, i7, bVar.f23658y));
        this.f23482b = fVar;
        HashSet hashSetF = ml.f(13);
        this.f23483c = hashSetF;
        z zVar = lVar.f23561a;
        int i8 = bVar.A;
        cg cgVar = cg.CLIENT_INJECTED_AREAS_ABOVE_LABELS_AND_CALLOUTS;
        aa aaVarH = zVar.h(i8, false, cgVar, 6);
        this.f23497r = aaVarH;
        aa aaVarH2 = lVar.f23561a.h(bVar.B, true, cgVar, 7);
        this.f23498s = aaVarH2;
        k kVarG = lVar.f23561a.g("MyLocation dot picker", 16);
        this.f23495p = kVarG;
        k kVarF = lVar.f23561a.f(bVar.f23659z, "Throbbing effect under the blue dot", 9);
        this.f23486f = kVarF;
        k kVarF2 = lVar.f23561a.f(bVar.f23654u, bVar.f23655v, 10);
        this.f23485e = kVarF2;
        k kVarF3 = lVar.f23561a.f(bVar.f23656w, bVar.f23657x, 13);
        this.f23487g = kVarF3;
        this.f23501v = resources.getDimensionPixelSize(com.google.android.libraries.navigation.internal.ed.b.f23708a) / kVarF2.f23557d;
        this.f23496q = false;
        hashSetF.add(aaVarH2);
        hashSetF.add(aaVarH);
        hashSetF.add(kVarF);
        hashSetF.add(kVarF2);
        hashSetF.add(fVar.f23540d);
        k kVar = fVar.f23542f;
        if (kVar != null) {
            hashSetF.add(kVar);
        }
        hashSetF.add(kVarF3);
        hashSetF.add(kVarG);
        if (j()) {
            k kVarF4 = z7 ? lVar.f23561a.f(com.google.android.libraries.navigation.internal.ed.c.A, "Pulsating Dot", 11) : lVar.f23561a.f(com.google.android.libraries.navigation.internal.ed.c.f23734z, "Pulsating Dot", 11);
            this.f23499t = kVarF4;
            hashSetF.add(kVarF4);
        } else {
            this.f23499t = null;
        }
        this.f23500u = null;
    }

    public static boolean e(com.google.android.libraries.navigation.internal.ec.c cVar) {
        return cVar == com.google.android.libraries.navigation.internal.ec.c.LITE_NAV;
    }

    private static void f(d dVar) {
        if (dVar != null) {
            dVar.b(false);
        }
    }

    private final void g(boolean z6, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        Float fValueOf;
        if (this.f23496q) {
            fValueOf = null;
        } else {
            this.f23496q = true;
            float f7 = this.f23501v * this.f23485e.f23557d;
            k kVar = this.f23495p;
            com.google.android.libraries.navigation.internal.oq.s sVar = this.f23489j;
            com.google.android.libraries.navigation.internal.ir.e eVar = this.f23490k;
            fValueOf = Float.valueOf(f7 / 4.0f);
            kVar.d(af.INSTANCE, sVar, eVar);
        }
        this.f23495p.b(z6);
        this.f23495p.c(zVar, fValueOf, null, null);
    }

    private final void h(com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, com.google.android.libraries.geo.mapcore.api.model.z zVar2, float f8, float f9, float f10, com.google.android.libraries.geo.mapcore.api.model.z zVar3, float f11, float f12, float f13) {
        boolean z6;
        boolean z7;
        Float fValueOf = Float.valueOf(-f12);
        com.google.android.libraries.geo.mapcore.api.model.z zVar4 = f23480i;
        if (zVar == zVar4) {
            f(this.f23487g);
            this.f23502w = false;
            z6 = false;
            z7 = false;
        } else {
            this.f23487g.b(i());
            this.f23487g.c(zVar, Float.valueOf(f7), fValueOf, null);
            g(this.f23503x, zVar);
            z6 = this.f23503x;
            z7 = true;
            this.f23502w = true;
        }
        this.f23492m.b(z7);
        if (zVar2 == zVar4) {
            f(this.f23485e);
            f(this.f23486f);
            f(this.f23499t);
            f(null);
        } else {
            this.f23485e.b(i());
            this.f23485e.c(zVar2, Float.valueOf(f8), fValueOf, null);
            g(this.f23503x, zVar2);
            z6 |= this.f23503x;
            if (f10 == 0.0f) {
                f(this.f23486f);
            } else {
                this.f23486f.b(i());
                this.f23486f.c(zVar2, Float.valueOf(f9), null, Float.valueOf(f10));
            }
            if (j()) {
                ar.q(this.f23499t);
                if (com.google.android.libraries.navigation.internal.ec.b.f23636c.f23655v.equals(this.f23485e.f23558e)) {
                    this.f23499t.b(i());
                    this.f23499t.c(zVar2, Float.valueOf(f8 * f13 * 0.5f), null, null);
                } else {
                    f(this.f23499t);
                }
            }
        }
        if (!z6) {
            f(this.f23495p);
        }
        if (zVar3 == zVar4) {
            this.f23497r.b(false);
            this.f23498s.b(false);
        } else {
            this.f23497r.b(this.f23503x);
            this.f23497r.c(zVar3, f11);
            this.f23498s.b(this.f23503x);
            this.f23498s.c(zVar3, f11);
        }
    }

    private final boolean i() {
        return this.f23503x;
    }

    private final boolean j() {
        bo boVar = this.f23494o.f16511f;
        if (boVar == null) {
            boVar = bo.f16490a;
        }
        return boVar.f16492b;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.i
    public final void a() {
        Iterator it = this.f23483c.iterator();
        while (it.hasNext()) {
            ((d) it.next()).b(false);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ea.i
    public final void b(boolean z6) {
        this.f23503x = z6;
        this.f23482b.f23543g = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.ea.i
    public final void c(com.google.android.libraries.navigation.internal.ec.e eVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
        boolean z6;
        if (!eVar.f()) {
            com.google.android.libraries.geo.mapcore.api.model.z zVar = f23480i;
            h(zVar, 0.0f, zVar, 0.0f, 0.0f, 0.0f, zVar, 0.0f, tVar.u().f30064m, 0.0f);
            this.f23482b.a();
            return;
        }
        float f7 = 1.0f - eVar.f23687j;
        float fB = this.f23501v * ae.b(this.f23485e.f23557d, eVar.f23690m);
        double d7 = eVar.f23683f;
        com.google.android.libraries.geo.mapcore.api.model.z zVarA = eVar.a();
        ar.q(zVarA);
        double dE = d7 * zVarA.e();
        if (this.f23488h) {
            if (f7 < 0.1f) {
                com.google.android.libraries.geo.mapcore.api.model.z zVar2 = eVar.f23678a;
                com.google.android.libraries.geo.mapcore.api.model.z zVar3 = f23480i;
                h(zVar2, fB, zVar3, 0.0f, 0.0f, 0.0f, zVar3, 0.0f, eVar.f23679b, 0.0f);
            } else {
                float f8 = eVar.f23692o;
                com.google.android.libraries.geo.mapcore.api.model.z zVar4 = f23480i;
                h(zVar4, 0.0f, eVar.f23678a, fB, fB * f8, eVar.f23691n, zVar4, 0.0f, eVar.f23679b, f8);
            }
            this.f23482b.a();
            return;
        }
        if (f7 < 0.1f) {
            com.google.android.libraries.geo.mapcore.api.model.z zVar5 = eVar.f23678a;
            com.google.android.libraries.geo.mapcore.api.model.z zVar6 = f23480i;
            h(zVar5, fB, zVar6, 0.0f, 0.0f, 0.0f, zVar6, 0.0f, tVar.u().f30064m, 0.0f);
            this.f23482b.a();
            return;
        }
        float f9 = (float) dE;
        com.google.android.libraries.geo.mapcore.api.model.z zVar7 = f23480i;
        com.google.android.libraries.geo.mapcore.api.model.z zVar8 = eVar.f23678a;
        float f10 = eVar.f23691n;
        com.google.android.libraries.geo.mapcore.api.model.z zVarA2 = eVar.a();
        ar.q(zVarA2);
        h(zVar7, 0.0f, zVar8, fB, fB, f10, zVarA2, f9, tVar.u().f30064m, eVar.f23692o);
        float f11 = fB / this.f23485e.f23557d;
        f fVar = this.f23482b;
        if (eVar.f23680c) {
            int iA = fVar.f23539c.a();
            if (fVar.f23541e != iA) {
                fVar.f23541e = iA;
                fVar.f23538b.f23561a.d(fVar.f23540d, iA);
                z6 = true;
            } else {
                z6 = false;
            }
            k kVar = fVar.f23540d;
            if (kVar.f23558e.equals("Direction cone around the blue dot")) {
                if (z6) {
                }
                k kVar2 = fVar.f23540d;
                fVar.b(kVar2, eVar.f23678a, kVar2.f23557d * f11, -eVar.f23679b);
            } else {
                kVar.f23558e = "Direction cone around the blue dot";
            }
            fVar.f23537a.a(new com.google.android.libraries.navigation.internal.df.b());
            k kVar3 = fVar.f23540d;
            fVar.b(kVar3, eVar.f23678a, kVar3.f23557d * f11, -eVar.f23679b);
        } else {
            fVar.f23540d.b(false);
        }
        k kVar4 = fVar.f23542f;
        if (kVar4 != null) {
            if (eVar.f23686i) {
                fVar.b(kVar4, eVar.f23678a, f11 * kVar4.f23557d, -eVar.f23685h);
            } else {
                kVar4.b(false);
            }
        }
    }

    public final synchronized com.google.android.libraries.navigation.internal.ec.c d() {
        return this.f23484d.f23653t;
    }
}
