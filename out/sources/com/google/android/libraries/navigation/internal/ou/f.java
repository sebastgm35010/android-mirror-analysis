package com.google.android.libraries.navigation.internal.ou;

import com.google.android.libraries.navigation.internal.ace.cw;
import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fp;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.fs;
import com.google.android.libraries.navigation.internal.acj.k;
import com.google.android.libraries.navigation.internal.adh.ap;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bm;
import com.google.android.libraries.navigation.internal.adh.cy;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fq f30202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public fp f30203b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ed f30204c;

    public f(ed edVar, fq fqVar) {
        this.f30204c = edVar;
        this.f30202a = fqVar;
    }

    private final fp b() {
        if (this.f30203b == null) {
            fq fqVar = this.f30202a;
            bb bbVar = (bb) fqVar.H(5);
            bbVar.z(fqVar);
            this.f30203b = (fp) bbVar;
        }
        return this.f30203b;
    }

    private final void c(ap apVar, ap apVar2) {
        ed edVar = this.f30204c;
        bh bhVarS = bi.s(apVar);
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            fp fpVarB = b();
            ed edVar2 = this.f30204c;
            bh bhVarS2 = bi.s(apVar);
            edVar2.h(bhVarS2);
            Object objK = edVar2.A.k(bhVarS2.f15126d);
            fpVarB.E(apVar2, (cy) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK)));
        }
    }

    public final void a() {
        c(com.google.android.libraries.navigation.internal.ace.bh.C, fs.f12066c);
        c(com.google.android.libraries.navigation.internal.ace.bh.T, fs.f12082s);
        c(com.google.android.libraries.navigation.internal.ace.bh.E, fs.f12068e);
        c(com.google.android.libraries.navigation.internal.ace.bh.S, fs.f12081r);
        c(com.google.android.libraries.navigation.internal.ace.bh.ac, fs.D);
        c(com.google.android.libraries.navigation.internal.ace.bh.af, fs.G);
        c(com.google.android.libraries.navigation.internal.ace.bh.ae, fs.F);
        c(com.google.android.libraries.navigation.internal.ace.bh.R, fs.f12080q);
        c(com.google.android.libraries.navigation.internal.ace.bh.F, fs.f12069f);
        c(com.google.android.libraries.navigation.internal.ace.bh.Y, fs.f12089z);
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.Z;
        bh bhVar2 = fs.A;
        bh bhVarS = bi.s(bhVar);
        ed edVar = this.f30204c;
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            fp fpVarB = b();
            ed edVar2 = this.f30204c;
            bh bhVarS2 = bi.s(bhVar);
            edVar2.h(bhVarS2);
            Object objK = edVar2.A.k(bhVarS2.f15126d);
            fpVarB.E(bhVar2, (bm) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK)));
        }
        c(com.google.android.libraries.navigation.internal.ace.bh.G, fs.f12070g);
        c(com.google.android.libraries.navigation.internal.ace.bh.K, fs.f12074k);
        c(com.google.android.libraries.navigation.internal.ace.bh.J, fs.f12073j);
        c(com.google.android.libraries.navigation.internal.ace.bh.W, fs.f12087x);
        bh bhVar3 = com.google.android.libraries.navigation.internal.ace.bh.V;
        bh bhVar4 = fs.f12086w;
        c(bhVar3, bhVar4);
        c(com.google.android.libraries.navigation.internal.ace.bh.aa, fs.B);
        c(com.google.android.libraries.navigation.internal.ace.bh.ab, fs.C);
        c(k.f12999a, fs.P);
        c(com.google.android.libraries.navigation.internal.ace.bh.M, fs.f12075l);
        c(com.google.android.libraries.navigation.internal.ace.bh.Q, fs.f12079p);
        c(com.google.android.libraries.navigation.internal.ace.bh.U, fs.f12085v);
        c(com.google.android.libraries.navigation.internal.ace.bh.O, fs.f12077n);
        c(com.google.android.libraries.navigation.internal.ace.bh.P, fs.f12078o);
        c(com.google.android.libraries.navigation.internal.ace.bh.ad, fs.E);
        c(com.google.android.libraries.navigation.internal.ace.bh.H, fs.f12071h);
        c(com.google.android.libraries.navigation.internal.ace.bh.X, fs.f12088y);
        c(com.google.android.libraries.navigation.internal.ace.bh.L, fs.N);
        c(com.google.android.libraries.navigation.internal.ace.bh.D, fs.f12067d);
        c(com.google.android.libraries.navigation.internal.ace.bh.I, fs.f12072i);
        c(com.google.android.libraries.navigation.internal.ace.bh.N, fs.f12076m);
        c(com.google.android.libraries.navigation.internal.ace.bh.B, fs.f12065b);
        c(com.google.android.libraries.navigation.internal.abu.b.f11122b, fs.U);
        fp fpVar = this.f30203b;
        Object objC = null;
        if (fpVar == null) {
            fq fqVar = this.f30202a;
            bh bhVarS3 = bi.s(bhVar4);
            fqVar.h(bhVarS3);
            if (fqVar.A.n(bhVarS3.f15126d)) {
                fq fqVar2 = this.f30202a;
                bh bhVarS4 = bi.s(bhVar4);
                fqVar2.h(bhVarS4);
                Object objK2 = fqVar2.A.k(bhVarS4.f15126d);
                objC = objK2 == null ? bhVarS4.f15124b : bhVarS4.c(objK2);
            }
        } else if (fpVar.B(bhVar4)) {
            objC = this.f30203b.i(bhVar4);
        }
        cx cxVar = (cx) objC;
        if (cxVar == null || (cxVar.f11735b & 512) != 0) {
            return;
        }
        fp fpVarB2 = b();
        bb bbVar = (bb) cxVar.H(5);
        bbVar.z(cxVar);
        cw cwVar = (cw) bbVar;
        String strC = com.google.android.libraries.navigation.internal.qv.c.c(this.f30204c);
        if (!cwVar.f15117b.G()) {
            cwVar.x();
        }
        cx cxVar2 = (cx) cwVar.f15117b;
        strC.getClass();
        cxVar2.f11735b |= 512;
        cxVar2.f11742i = strC;
        fpVarB2.E(bhVar4, (cx) cwVar.v());
    }
}
