package com.google.android.libraries.navigation.internal.bw;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.acn.z;
import com.google.android.libraries.navigation.internal.aco.ji;
import com.google.android.libraries.navigation.internal.aco.lj;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.as;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.bp;
import com.google.android.libraries.navigation.internal.bs.cb;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.bs.ci;
import com.google.android.libraries.navigation.internal.np.o;
import com.google.android.libraries.navigation.internal.np.p;
import com.google.android.libraries.navigation.internal.np.s;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ye.an;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    private static void H(em emVar, ji jiVar) {
        if ((jiVar.f14261b & 128) != 0) {
            z zVar = jiVar.f14263d;
            double d7 = (zVar == null ? z.f13326a : zVar).f13329c;
            if (zVar == null) {
                zVar = z.f13326a;
            }
            emVar.h(new r(d7, zVar.f13330d));
        }
    }

    public abstract void A(boolean z6);

    public abstract void B(boolean z6);

    public abstract void C(com.google.android.libraries.navigation.internal.bq.f fVar);

    protected abstract void D(er erVar);

    public abstract void E(boolean z6);

    public abstract void F();

    /* JADX WARN: Code duplicated, block: B:100:0x022b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final h G() {
        er erVarG;
        p pVarG;
        er erVarG2;
        er erVarF = f();
        s sVarE = e();
        e eVarC = c();
        if (eVarC == e.NONE) {
            erVarG = lr.f40142a;
        } else if (erVarF.isEmpty()) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(an.SMALL)).F(105)).s("b/167643823: Cannot provide empty destinations with pinDisplayMode %s", eVarC);
            erVarG = lr.f40142a;
        } else {
            int iOrdinal = eVarC.ordinal();
            if (iOrdinal == 1) {
                erVarF = er.q((ci) erVarF.get(0));
            } else if (iOrdinal == 2) {
                erVarF = er.q((ci) go.d(erVarF));
            } else if (iOrdinal == 3) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(an.SMALL)).F(104)).p("pinDisplayDestinationIndex is not available");
                erVarG = lr.f40142a;
            }
            em emVar = new em();
            boolean z6 = sVarE == s.NORMAL && ((lr) erVarF).f40144c > 1;
            for (int i7 = 0; i7 < ((lr) erVarF).f40144c; i7++) {
                ci ciVar = (ci) erVarF.get(i7);
                int i8 = lj.f14443b;
                boolean z7 = i8 == ciVar.d();
                if (i8 == 0) {
                    throw null;
                }
                if (z7) {
                    r rVarC = ciVar.c();
                    int iA = ciVar.a();
                    o oVarR = p.r();
                    oVarR.f(rVarC);
                    oVarR.e(s.NAMED_STYLE);
                    com.google.android.libraries.navigation.internal.np.a aVar = (com.google.android.libraries.navigation.internal.np.a) oVarR;
                    aVar.f29393c = Integer.valueOf(ev.LEGEND_STYLE_SPOTLIGHT_LODGING_IMPRECISION_PIN_LABEL_LAYOUT.BP);
                    aVar.f29392b = Integer.valueOf(ev.LEGEND_STYLE_SPOTLIGHT_LODGING_IMPRECISION_PIN_ICON.BP);
                    oVarR.c(iA);
                    aVar.f29395e = Integer.valueOf(ev.LEGEND_STYLE_LODGING_IMPRECISION_REGION_POLYGON.BP);
                    pVarG = oVarR.g();
                } else {
                    o oVarR2 = p.r();
                    oVarR2.f(ciVar.c());
                    oVarR2.b(ciVar.b());
                    if (z6) {
                        oVarR2.d(i7);
                    } else {
                        oVarR2.e(sVarE);
                    }
                    pVarG = oVarR2.g();
                }
                emVar.h(pVarG);
            }
            erVarG = emVar.g();
        }
        o(erVarG);
        be beVarB = b();
        i();
        em emVar2 = new em();
        int i9 = 0;
        while (i9 < beVarB.d()) {
            al alVar = beVarB.e(i9).f20980h;
            int iA2 = beVarB.a();
            emVar2.h((alVar == al.DRIVE || alVar == al.TWO_WHEELER || alVar == al.TAXI || alVar == al.TAXICAB) ? i9 == iA2 ? com.google.android.libraries.navigation.internal.bq.e.SELECTED_WITH_TRAFFIC : com.google.android.libraries.navigation.internal.bq.e.UNSELECTED_WITH_TRAFFIC : i9 == iA2 ? com.google.android.libraries.navigation.internal.bq.e.SELECTED_UNIFORM : com.google.android.libraries.navigation.internal.bq.e.UNSELECTED_UNIFORM);
            i9++;
        }
        D(emVar2.g());
        er erVarF2 = f();
        g();
        be beVarB2 = b();
        h();
        int iA3 = a();
        em emVar3 = new em();
        em emVar4 = new em();
        if (!erVarF2.isEmpty() && iA3 == -1 && ((lr) erVarF2).f40144c > 0) {
            emVar4.h(((ci) erVarF2.get(0)).c());
        }
        emVar3.j(emVar4.g());
        if (beVarB2.k()) {
            bd bdVarF = beVarB2.f();
            cb cbVar = bdVarF.f20977e;
            if (iA3 != -1) {
                al alVar2 = bdVarF.f20980h;
                al alVar3 = al.TRANSIT;
                if (alVar2 != alVar3) {
                    erVarG2 = lr.f40142a;
                } else {
                    em emVar5 = new em();
                    as asVarC = cbVar.c(0);
                    bp bpVarB = asVarC.b(0);
                    al alVarB = al.b(bpVarB.g().f14138c);
                    if (alVarB == null) {
                        alVarB = al.DRIVE;
                    }
                    if (alVarB == alVar3) {
                        ji jiVar = bpVarB.h().f14274c;
                        if (jiVar == null) {
                            jiVar = ji.f14259a;
                        }
                        H(emVar5, jiVar);
                        ji jiVar2 = bpVarB.h().f14275d;
                        if (jiVar2 == null) {
                            jiVar2 = ji.f14259a;
                        }
                        H(emVar5, jiVar2);
                    } else {
                        cg cgVarZ = bdVarF.z(0);
                        if (cgVarZ.n() != null) {
                            emVar5.h(cgVarZ.n());
                        }
                        if (asVarC.a() - 1 > 0) {
                            ji jiVar3 = asVarC.b(1).h().f14274c;
                            if (jiVar3 == null) {
                                jiVar3 = ji.f14259a;
                            }
                            H(emVar5, jiVar3);
                        } else {
                            cg cgVarZ2 = bdVarF.z(1);
                            if (cgVarZ2.n() != null) {
                                emVar5.h(cgVarZ2.n());
                            }
                        }
                    }
                    erVarG2 = emVar5.g();
                }
            } else {
                erVarG2 = lr.f40142a;
            }
        } else {
            erVarG2 = lr.f40142a;
        }
        emVar3.j(erVarG2);
        t(emVar3.g());
        return d();
    }

    protected abstract int a();

    protected abstract be b();

    protected abstract e c();

    protected abstract h d();

    protected abstract s e();

    protected abstract er f();

    protected abstract void g();

    protected abstract void h();

    protected abstract void i();

    public abstract void j();

    public abstract void k(br brVar);

    public abstract void l(br brVar);

    public abstract void m(er erVar);

    public abstract void n();

    protected abstract void o(er erVar);

    public abstract void p(boolean z6);

    public abstract void q(boolean z6);

    public abstract void r(com.google.android.libraries.navigation.internal.ya.an anVar);

    public abstract void s(e eVar);

    protected abstract void t(er erVar);

    public abstract void u(be beVar);

    public abstract void v(boolean z6);

    public abstract void w();

    public abstract void x(boolean z6);

    public abstract void y(boolean z6);

    public abstract void z(boolean z6);
}
