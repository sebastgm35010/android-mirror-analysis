package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil;
import com.google.android.libraries.navigation.internal.ace.hx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gr f30821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.o f30822b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pz.d f30824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30825e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a f30827g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f30831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f30832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ps.bc f30833m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.renderer.af f30834n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f30829i = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f30823c = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f30830j = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30826f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.renderer.ec f30828h = null;

    public gs(com.google.android.libraries.navigation.internal.ps.bc bcVar, gr grVar, com.google.android.libraries.geo.mapcore.api.model.o oVar, int i7, float f7, int i8, com.google.android.libraries.navigation.internal.pz.d dVar) {
        this.f30833m = bcVar;
        this.f30821a = grVar;
        this.f30822b = oVar;
        this.f30825e = i7 == 2;
        this.f30831k = f7;
        this.f30832l = i8;
        this.f30834n = dVar.D();
        this.f30824d = dVar;
        dVar.B(false);
        dVar.f4536t = 519;
        dVar.s(1, 771);
        dVar.l(1.0f);
    }

    public static com.google.android.libraries.navigation.internal.ps.ai a(com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a aVar, int i7) {
        return ((com.google.android.libraries.navigation.internal.ps.bn) aVar.f3935c.get(0)).f(i7);
    }

    public static com.google.android.libraries.geo.mapcore.renderer.af b(int i7) {
        return new com.google.android.libraries.geo.mapcore.renderer.af(2147483647L, 2147483647L, 2147483647L, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List c(boolean z6, com.google.android.libraries.geo.mapcore.internal.vector.gl.p pVar, int i7) {
        com.google.android.libraries.navigation.internal.ps.bn[] bnVarArr;
        com.google.android.libraries.navigation.internal.ps.bn[] bnVarArr2;
        com.google.android.libraries.navigation.internal.ps.bn bnVarJ;
        com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a aVar = new com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a(this.f30831k, i7, this.f30825e);
        this.f30827g = aVar;
        this.f30824d.f33093a = pVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(this.f30827g);
        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
        for (com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s sVar : this.f30823c) {
            com.google.android.libraries.navigation.internal.ace.fe feVar = sVar.f4186a;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11945g);
            feVar.h(bhVarS);
            Object objK = feVar.A.k(bhVarS.f15126d);
            List list = (List) (objK == null ? bhVarS.f15124b : bhVarS.c(objK));
            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11946h);
            feVar.h(bhVarS2);
            Object objK2 = feVar.A.k(bhVarS2.f15126d);
            List list2 = (List) (objK2 == null ? bhVarS2.f15124b : bhVarS2.c(objK2));
            if (feVar.f12020f.size() == 0 && list.isEmpty()) {
                com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.er.f11944f;
                com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                feVar.h(bhVarS3);
                if (feVar.A.n(bhVarS3.f15126d)) {
                    com.google.android.libraries.navigation.internal.adh.bh bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                    feVar.h(bhVarS4);
                    Object objK3 = feVar.A.k(bhVarS4.f15126d);
                    bnVarJ = this.f30833m.l(((com.google.android.libraries.navigation.internal.ace.eq) (objK3 == null ? bhVarS4.f15124b : bhVarS4.c(objK3))).f11938c);
                } else {
                    bnVarJ = (feVar.f12016b & 512) != 0 ? this.f30833m.j(feVar.f12028n) : this.f30833m.k(feVar.f12027m);
                }
                bnVarArr2 = new com.google.android.libraries.navigation.internal.ps.bn[]{bnVarJ};
                com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t tVar = (com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t) sVar.f4187b.get(0);
                this.f30827g.g(tVar.f4200i[0], bnVarJ, com.google.android.libraries.navigation.internal.ps.bn.f32553a);
                tVar.f4201j[0] = bnVarJ;
            } else {
                if (list.isEmpty()) {
                    int size = feVar.f12020f.size();
                    com.google.android.libraries.navigation.internal.ps.bn[] bnVarArr3 = new com.google.android.libraries.navigation.internal.ps.bn[size];
                    bnVarArr = new com.google.android.libraries.navigation.internal.ps.bn[feVar.f12020f.size()];
                    for (int i8 = 0; i8 < size; i8++) {
                        bnVarArr3[i8] = this.f30833m.k((int) feVar.f12020f.a(i8));
                        bnVarArr[i8] = com.google.android.libraries.navigation.internal.ps.bn.f32553a;
                    }
                    bnVarArr2 = bnVarArr3;
                } else {
                    com.google.android.libraries.navigation.internal.ps.bn[] bnVarArr4 = new com.google.android.libraries.navigation.internal.ps.bn[list.size()];
                    bnVarArr = new com.google.android.libraries.navigation.internal.ps.bn[list.size()];
                    for (int i9 = 0; i9 < list.size(); i9++) {
                        bnVarArr4[i9] = this.f30833m.l(((com.google.android.libraries.navigation.internal.ace.eq) list.get(i9)).f11938c);
                        if (i9 < list2.size()) {
                            bnVarArr[i9] = this.f30833m.l(((com.google.android.libraries.navigation.internal.ace.eq) list2.get(i9)).f11938c);
                        } else {
                            bnVarArr[i9] = com.google.android.libraries.navigation.internal.ps.bn.f32553a;
                        }
                    }
                    bnVarArr2 = bnVarArr4;
                }
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < bnVarArr2.length; i12++) {
                    com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t tVar2 = (com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t) sVar.f4187b.get(i10);
                    tVar2.f4200i[i11] = this.f30827g.c(bnVarArr2[i12], bnVarArr[i12]);
                    tVar2.f4201j[i11] = bnVarArr2[i12];
                    i11++;
                    if (i11 == tVar2.f4200i.length) {
                        i10++;
                        i11 = 0;
                    }
                }
            }
            emVar.h(bnVarArr2);
        }
        com.google.android.libraries.navigation.internal.yc.er erVarG = emVar.g();
        this.f30830j = erVarG;
        if (!this.f30825e) {
            this.f30834n = b(this.f30832l);
            for (int i13 = 0; i13 < this.f30823c.size(); i13++) {
                com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s sVar2 = (com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s) this.f30823c.get(i13);
                long j7 = ((com.google.android.libraries.navigation.internal.ps.bn[]) erVarG.get(i13))[0].d().H;
                com.google.android.libraries.navigation.internal.ace.fe feVar2 = sVar2.f4186a;
                com.google.android.libraries.geo.mapcore.renderer.af afVar = new com.google.android.libraries.geo.mapcore.renderer.af(j7, feVar2.f12029o, feVar2.f12030p, this.f30832l);
                if (afVar.compareTo(this.f30834n) < 0) {
                    this.f30834n = afVar;
                }
            }
            this.f30824d.t(this.f30834n);
        }
        return this.f30830j;
    }

    public final void d() {
        this.f30824d.k(this.f30821a.b());
        this.f30826f = 0;
        for (com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s sVar : this.f30823c) {
            for (com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t tVar : sVar.f4187b) {
                this.f30826f += GeometryUtil.getMaxGeneratedVerticesForLine(Math.max(tVar.f4193b.length >> 1, tVar.f4194c.length >> 1), sVar.f4190e, tVar.f4192a.length);
            }
        }
    }

    public final boolean e(com.google.android.libraries.navigation.internal.ace.fe feVar, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.ox.g gVar = (com.google.android.libraries.navigation.internal.ox.g) it.next();
            if (!this.f30829i.contains(gVar)) {
                arrayList.add(gVar);
            }
        }
        if (!arrayList.isEmpty()) {
            if (arrayList.size() > 8 - this.f30829i.size() || (!arrayList.isEmpty() && !this.f30829i.isEmpty() && !((com.google.android.libraries.navigation.internal.ox.g) this.f30829i.get(0)).o((com.google.android.libraries.navigation.internal.nu.an) arrayList.get(0), this.f30825e))) {
                return false;
            }
        }
        this.f30829i.addAll(arrayList);
        com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s sVar = new com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s(feVar, this.f30822b);
        this.f30823c.add(sVar);
        this.f30821a.d(sVar);
        return true;
    }

    public final boolean f() {
        com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a aVar = this.f30827g;
        if (aVar == null || aVar.f3935c.isEmpty()) {
            return false;
        }
        com.google.android.libraries.navigation.internal.ps.ai aiVarD = ((com.google.android.libraries.navigation.internal.ps.bn) this.f30827g.f3935c.get(0)).d();
        int i7 = this.f30825e ? aiVarD.L : aiVarD.K;
        int i8 = hx.f12258a;
        if (i8 != 0) {
            return com.google.android.libraries.navigation.internal.ps.ay.f(i7, i8);
        }
        throw null;
    }
}
