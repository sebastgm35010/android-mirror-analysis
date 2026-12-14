package com.google.android.libraries.navigation.internal.bx;

import com.google.android.libraries.navigation.internal.aco.bt;
import com.google.android.libraries.navigation.internal.aco.bw;
import com.google.android.libraries.navigation.internal.aco.by;
import com.google.android.libraries.navigation.internal.aco.fz;
import com.google.android.libraries.navigation.internal.aco.ga;
import com.google.android.libraries.navigation.internal.aco.gd;
import com.google.android.libraries.navigation.internal.aco.ge;
import com.google.android.libraries.navigation.internal.aco.in;
import com.google.android.libraries.navigation.internal.aco.ir;
import com.google.android.libraries.navigation.internal.aco.is;
import com.google.android.libraries.navigation.internal.aco.js;
import com.google.android.libraries.navigation.internal.aco.ju;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.aco.kt;
import com.google.android.libraries.navigation.internal.aco.ku;
import com.google.android.libraries.navigation.internal.aco.kz;
import com.google.android.libraries.navigation.internal.aco.la;
import com.google.android.libraries.navigation.internal.acv.ai;
import com.google.android.libraries.navigation.internal.acv.aj;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.acv.n;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.aef.hs;
import com.google.android.libraries.navigation.internal.aef.hu;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.zp.f;
import com.google.android.libraries.navigation.internal.zp.i;
import com.google.android.libraries.navigation.internal.zp.j;
import com.google.android.libraries.navigation.internal.zp.u;
import com.google.android.libraries.navigation.internal.zp.v;
import java.util.EnumMap;
import java.util.Map;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f21420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f21421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumMap f21422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hv f21423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final al f21424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private x f21426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f21427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f21428i = -1.0d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.be.a f21429j;

    public b(com.google.android.libraries.navigation.internal.be.a aVar, hv hvVar, al alVar) {
        this.f21429j = aVar;
        this.f21423d = hvVar;
        this.f21424e = alVar;
    }

    public final hv a() throws Throwable {
        al alVarB;
        boolean z6;
        jy jyVar = this.f21423d.f17150f;
        if (jyVar == null) {
            jyVar = jy.f14297a;
        }
        int iA = ju.a(jyVar.f14301d);
        if (iA == 0) {
            iA = ju.f14288a;
        }
        int i7 = ju.f14290c;
        if (iA == i7) {
            alVarB = al.b(jyVar.f14300c);
            if (alVarB == null) {
                alVarB = al.MIXED;
            }
        } else {
            alVarB = this.f21424e;
        }
        hs hsVar = (hs) hv.f17144a.r(this.f21423d);
        js jsVar = (js) jy.f14297a.r(jyVar);
        if (!jsVar.f15117b.G()) {
            jsVar.x();
        }
        bi biVar = jsVar.f15117b;
        jy jyVar2 = (jy) biVar;
        jyVar2.f14300c = alVarB.f14776k;
        jyVar2.f14299b |= 1;
        if (!biVar.G()) {
            jsVar.x();
        }
        bi biVar2 = jsVar.f15117b;
        jy jyVar3 = (jy) biVar2;
        Throwable th = null;
        if (i7 == 0) {
            throw null;
        }
        jyVar3.f14301d = i7;
        jyVar3.f14299b |= 2;
        if (!biVar2.G()) {
            jsVar.x();
        }
        bi biVar3 = jsVar.f15117b;
        jy jyVar4 = (jy) biVar3;
        jyVar4.f14299b |= 2048;
        jyVar4.f14304g = false;
        if (!biVar3.G()) {
            jsVar.x();
        }
        jy.c((jy) jsVar.f15117b);
        jy jyVar5 = (jy) jsVar.v();
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar = (hv) hsVar.f15117b;
        jyVar5.getClass();
        hvVar.f17150f = jyVar5;
        hvVar.f17146b |= 1;
        n nVar = this.f21421b;
        if (nVar != null) {
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar2 = (hv) hsVar.f15117b;
            hvVar2.f17164t = nVar;
            hvVar2.f17147c |= 2048;
        }
        if (this.f21425f) {
            if (this.f21426g != null) {
                fz fzVar = (fz) ga.f13920a.q();
                x xVar = this.f21426g;
                ar.q(xVar);
                if (!fzVar.f15117b.G()) {
                    fzVar.x();
                }
                ga gaVar = (ga) fzVar.f15117b;
                gaVar.f13922b |= 1;
                gaVar.f13923c = xVar;
                if (!hsVar.f15117b.G()) {
                    hsVar.x();
                }
                hv hvVar3 = (hv) hsVar.f15117b;
                ga gaVar2 = (ga) fzVar.v();
                gaVar2.getClass();
                hvVar3.f17161q = gaVar2;
                hvVar3.f17146b |= NTLMConstants.FLAG_UNIDENTIFIED_8;
            }
        } else if (this.f21427h != null) {
            gd gdVar = (gd) ge.f13929a.q();
            x xVar2 = this.f21427h;
            ar.q(xVar2);
            if (!gdVar.f15117b.G()) {
                gdVar.x();
            }
            bi biVar4 = gdVar.f15117b;
            ge geVar = (ge) biVar4;
            geVar.f13931b |= 1;
            geVar.f13932c = xVar2;
            double d7 = this.f21428i;
            if (d7 >= 0.0d) {
                int i8 = (int) d7;
                if (!biVar4.G()) {
                    gdVar.x();
                }
                ge geVar2 = (ge) gdVar.f15117b;
                geVar2.f13931b |= 2;
                geVar2.f13933d = i8;
            }
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar4 = (hv) hsVar.f15117b;
            ge geVar3 = (ge) gdVar.v();
            geVar3.getClass();
            hvVar4.f17160p = geVar3;
            hvVar4.f17146b |= 8388608;
        }
        by byVar = ((hv) hsVar.f15117b).f17152h;
        if (byVar == null) {
            byVar = by.f13522a;
        }
        bt btVar = (bt) by.f13522a.r(byVar);
        la laVar = ((hv) hsVar.f15117b).f17154j;
        if (laVar == null) {
            laVar = la.f14413a;
        }
        kz kzVar = (kz) la.f14413a.r(laVar);
        com.google.android.libraries.navigation.internal.zr.b bVar = ((hv) hsVar.f15117b).f17167w;
        if (bVar == null) {
            bVar = com.google.android.libraries.navigation.internal.zr.b.f42696a;
        }
        com.google.android.libraries.navigation.internal.zr.a aVar = (com.google.android.libraries.navigation.internal.zr.a) com.google.android.libraries.navigation.internal.zr.b.f42696a.r(bVar);
        ku kuVar = ((hv) hsVar.f15117b).f17153i;
        if (kuVar == null) {
            kuVar = ku.f14400a;
        }
        kt ktVar = (kt) ku.f14400a.r(kuVar);
        int i9 = 4;
        if (this.f21422c != null) {
            if (!btVar.f15117b.G()) {
                btVar.x();
            }
            ((by) btVar.f15117b).f13528f = dj.f15216a;
            EnumMap enumMap = this.f21422c;
            ar.q(enumMap);
            for (Map.Entry entry : enumMap.entrySet()) {
                a aVar2 = (a) entry.getKey();
                ar.q(aVar2);
                Integer num = (Integer) entry.getValue();
                ar.q(num);
                int iIntValue = num.intValue();
                switch (aVar2.ordinal()) {
                    case 3:
                        boolean z7 = iIntValue != 0;
                        if (!btVar.f15117b.G()) {
                            btVar.x();
                        }
                        by byVar2 = (by) btVar.f15117b;
                        byVar2.f13524b |= 1;
                        byVar2.f13525c = z7;
                        th = null;
                        i9 = 4;
                        break;
                    case 4:
                        boolean z8 = iIntValue != 0;
                        if (!btVar.f15117b.G()) {
                            btVar.x();
                        }
                        by byVar3 = (by) btVar.f15117b;
                        byVar3.f13524b |= 2;
                        byVar3.f13526d = z8;
                        th = null;
                        i9 = 4;
                        break;
                    case 5:
                        j jVar = ((by) btVar.f15117b).f13530h;
                        if (jVar == null) {
                            jVar = j.f42569a;
                        }
                        bb bbVar = (bb) jVar.H(5);
                        bbVar.z(jVar);
                        i iVar = (i) bbVar;
                        j jVar2 = ((by) btVar.f15117b).f13530h;
                        if (jVar2 == null) {
                            jVar2 = j.f42569a;
                        }
                        if (!jVar2.f42572c) {
                            z6 = false;
                        } else if (iIntValue != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                            iIntValue = 0;
                        }
                        if (!iVar.f15117b.G()) {
                            iVar.x();
                        }
                        j jVar3 = (j) iVar.f15117b;
                        jVar3.f42571b |= 2;
                        jVar3.f42573d = z6;
                        j jVar4 = (j) iVar.v();
                        if (!btVar.f15117b.G()) {
                            btVar.x();
                        }
                        by byVar4 = (by) btVar.f15117b;
                        jVar4.getClass();
                        byVar4.f13530h = jVar4;
                        byVar4.f13524b |= 524288;
                        j jVar5 = ((ku) ktVar.f15117b).f14403c;
                        if (jVar5 == null) {
                            jVar5 = j.f42569a;
                        }
                        bb bbVar2 = (bb) jVar5.H(5);
                        bbVar2.z(jVar5);
                        i iVar2 = (i) bbVar2;
                        j jVar6 = ((ku) ktVar.f15117b).f14403c;
                        if (jVar6 == null) {
                            jVar6 = j.f42569a;
                        }
                        boolean z9 = jVar6.f42572c && iIntValue != 0;
                        if (!iVar2.f15117b.G()) {
                            iVar2.x();
                        }
                        j jVar7 = (j) iVar2.f15117b;
                        jVar7.f42571b |= 2;
                        jVar7.f42573d = z9;
                        j jVar8 = (j) iVar2.v();
                        if (!ktVar.f15117b.G()) {
                            ktVar.x();
                        }
                        ku kuVar2 = (ku) ktVar.f15117b;
                        jVar8.getClass();
                        kuVar2.f14403c = jVar8;
                        kuVar2.f14402b |= 2;
                        th = null;
                        i9 = 4;
                        break;
                    case 6:
                        boolean z10 = iIntValue != 0;
                        if (!hsVar.f15117b.G()) {
                            hsVar.x();
                        }
                        hv hvVar5 = (hv) hsVar.f15117b;
                        hvVar5.f17146b |= 4096;
                        hvVar5.f17158n = z10;
                        break;
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        switch (((a) entry.getKey()).ordinal()) {
                            case 7:
                                com.google.android.libraries.navigation.internal.bm.c.e(1, btVar, bw.b(((Integer) entry.getValue()).intValue()));
                                break;
                            case 8:
                                com.google.android.libraries.navigation.internal.bm.c.e(2, btVar, bw.b(((Integer) entry.getValue()).intValue()));
                                break;
                            case 9:
                                com.google.android.libraries.navigation.internal.bm.c.e(3, btVar, bw.b(((Integer) entry.getValue()).intValue()));
                                break;
                            case 10:
                                com.google.android.libraries.navigation.internal.bm.c.e(i9, btVar, bw.b(((Integer) entry.getValue()).intValue()));
                                break;
                        }
                        break;
                    case 11:
                        int iA2 = hu.a(iIntValue);
                        if (!hsVar.f15117b.G()) {
                            hsVar.x();
                        }
                        hv hvVar6 = (hv) hsVar.f15117b;
                        int i10 = iA2 - 1;
                        if (iA2 == 0) {
                            throw th;
                        }
                        hvVar6.f17157m = i10;
                        hvVar6.f17146b |= 2048;
                        break;
                        break;
                    case 12:
                        if (iIntValue > 0) {
                            if (!hsVar.f15117b.G()) {
                                hsVar.x();
                            }
                            hv hvVar7 = (hv) hsVar.f15117b;
                            hvVar7.f17146b |= 1024;
                            hvVar7.f17156l = iIntValue;
                        } else {
                            if (!hsVar.f15117b.G()) {
                                hsVar.x();
                            }
                            hv hvVar8 = (hv) hsVar.f15117b;
                            hvVar8.f17146b &= -1025;
                            hvVar8.f17156l = 0;
                        }
                        break;
                    case 13:
                        boolean z11 = iIntValue != 0;
                        if (!kzVar.f15117b.G()) {
                            kzVar.x();
                        }
                        la laVar2 = (la) kzVar.f15117b;
                        laVar2.f14415b |= 1;
                        laVar2.f14416c = z11;
                        break;
                    case 14:
                        ai aiVar = (ai) aj.f14760a.q();
                        boolean z12 = iIntValue != 0;
                        if (!aiVar.f15117b.G()) {
                            aiVar.x();
                        }
                        aj ajVar = (aj) aiVar.f15117b;
                        ajVar.f14762b |= 1;
                        ajVar.f14763c = z12;
                        aj ajVar2 = (aj) aiVar.v();
                        if (!btVar.f15117b.G()) {
                            btVar.x();
                        }
                        by byVar5 = (by) btVar.f15117b;
                        ajVar2.getClass();
                        byVar5.f13529g = ajVar2;
                        byVar5.f13524b |= 131072;
                        break;
                    case 15:
                        if (this.f21429j.a()) {
                            v vVar = ((by) btVar.f15117b).f13531i;
                            if (vVar == null) {
                                vVar = v.f42628a;
                            }
                            bb bbVar3 = (bb) vVar.H(5);
                            bbVar3.z(vVar);
                            u uVar = (u) bbVar3;
                            int i11 = com.google.android.libraries.navigation.internal.be.c.f20460a;
                            f fVarB = f.b(iIntValue);
                            if (fVarB == null) {
                                fVarB = f.UNKNOWN_ENGINE_TYPE;
                            }
                            if (!uVar.f15117b.G()) {
                                uVar.x();
                            }
                            v vVar2 = (v) uVar.f15117b;
                            vVar2.f42631c = fVarB.f42563f;
                            vVar2.f42630b |= 1;
                            v vVar3 = (v) uVar.v();
                            if (!btVar.f15117b.G()) {
                                btVar.x();
                            }
                            by byVar6 = (by) btVar.f15117b;
                            vVar3.getClass();
                            byVar6.f13531i = vVar3;
                            byVar6.f13524b |= 1048576;
                        }
                        break;
                    case 16:
                    default:
                        break;
                    case 17:
                        boolean z13 = iIntValue != 0;
                        if (!btVar.f15117b.G()) {
                            btVar.x();
                        }
                        by byVar7 = (by) btVar.f15117b;
                        byVar7.f13524b |= 67108864;
                        byVar7.f13532j = z13;
                        break;
                }
            }
        }
        is isVar = ((by) btVar.f15117b).f13527e;
        if (isVar == null) {
            isVar = is.f14196a;
        }
        in inVar = (in) is.f14196a.r(isVar);
        int i12 = ir.f14193c;
        if (!inVar.f15117b.G()) {
            inVar.x();
        }
        bi biVar5 = inVar.f15117b;
        is isVar2 = (is) biVar5;
        int i13 = i12 - 1;
        if (i12 == 0) {
            throw null;
        }
        isVar2.f14200d = i13;
        isVar2.f14198b |= 64;
        if (!biVar5.G()) {
            inVar.x();
        }
        bi biVar6 = inVar.f15117b;
        is isVar3 = (is) biVar6;
        isVar3.f14198b &= -257;
        isVar3.f14201e = 0;
        x xVar3 = this.f21420a;
        if (xVar3 != null) {
            if (!biVar6.G()) {
                inVar.x();
            }
            is isVar4 = (is) inVar.f15117b;
            isVar4.f14198b = 1 | isVar4.f14198b;
            isVar4.f14199c = xVar3;
        }
        if (!btVar.f15117b.G()) {
            btVar.x();
        }
        by byVar8 = (by) btVar.f15117b;
        is isVar5 = (is) inVar.v();
        isVar5.getClass();
        byVar8.f13527e = isVar5;
        byVar8.f13524b |= 512;
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar9 = (hv) hsVar.f15117b;
        by byVar9 = (by) btVar.v();
        byVar9.getClass();
        hvVar9.f17152h = byVar9;
        hvVar9.f17146b |= 4;
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar10 = (hv) hsVar.f15117b;
        la laVar3 = (la) kzVar.v();
        laVar3.getClass();
        hvVar10.f17154j = laVar3;
        hvVar10.f17146b |= 16;
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar11 = (hv) hsVar.f15117b;
        ku kuVar3 = (ku) ktVar.v();
        kuVar3.getClass();
        hvVar11.f17153i = kuVar3;
        hvVar11.f17146b |= 8;
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar12 = (hv) hsVar.f15117b;
        com.google.android.libraries.navigation.internal.zr.b bVar2 = (com.google.android.libraries.navigation.internal.zr.b) aVar.v();
        bVar2.getClass();
        hvVar12.f17167w = bVar2;
        hvVar12.f17147c |= 8388608;
        return (hv) hsVar.v();
    }

    public final void b(x xVar) {
        this.f21425f = true;
        this.f21426g = xVar;
    }

    public final void c(x xVar, double d7) {
        this.f21427h = xVar;
        this.f21428i = d7;
    }
}
