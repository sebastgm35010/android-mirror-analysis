package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.ju.ac;
import com.google.android.libraries.navigation.internal.ju.ae;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ys.bk;
import com.google.android.libraries.navigation.internal.ys.cb;
import com.google.android.libraries.navigation.internal.ys.cg;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.el;
import com.google.android.libraries.navigation.internal.yu.em;
import com.google.android.libraries.navigation.internal.yu.en;
import com.google.android.libraries.navigation.internal.yu.eo;
import com.google.android.libraries.navigation.internal.yu.x;
import com.google.android.libraries.navigation.internal.yu.y;
import com.google.android.libraries.navigation.internal.yw.al;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ac f27052a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final al f27053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f27054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f27055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final cg f27056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final bk f27057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.za.n f27058i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f27059j;

    /* JADX WARN: Illegal instructions before constructor call */
    public r(ac acVar, com.google.android.libraries.navigation.internal.jp.b bVar, al alVar, String str, String str2, cg cgVar, com.google.android.libraries.navigation.internal.za.n nVar, boolean z6, bk bkVar, com.google.android.libraries.navigation.internal.ju.o oVar) {
        long j7 = bVar.f26922a;
        super(j7, j7, oVar);
        this.f27052a = acVar;
        this.f27053d = alVar;
        this.f27054e = str;
        this.f27055f = str2;
        this.f27056g = cgVar;
        this.f27058i = null;
        this.f27059j = false;
        this.f27057h = bkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g, com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            com.google.android.libraries.navigation.internal.acn.al alVar = (com.google.android.libraries.navigation.internal.acn.al) c().v();
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar = (lc) lbVar.f15117b;
            lc lcVar2 = lc.f17489a;
            alVar.getClass();
            lcVar.f17495f = alVar;
            lcVar.f17491b |= 4;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean equals(Object obj) {
        boolean z6 = false;
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        synchronized (rVar) {
            try {
                if (am.a(this.f27052a, rVar.f27052a) && am.a(this.f27053d, rVar.f27053d) && am.a(this.f27054e, rVar.f27054e) && am.a(this.f27055f, rVar.f27055f)) {
                    rVar.w();
                    if (am.a(null, null) && am.a(this.f27056g, rVar.f27056g) && am.a(null, null) && am.a(this.f27057h, rVar.f27057h)) {
                        z6 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    public final synchronized int hashCode() {
        return Arrays.hashCode(new Object[]{this.f27052a, this.f27053d, this.f27054e, this.f27055f, this.f27056g, null, Boolean.FALSE, this.f27057h, null});
    }

    @Override // com.google.android.libraries.navigation.internal.jv.c
    public final boolean k() {
        cg cgVar = this.f27056g;
        return cgVar == com.google.android.libraries.navigation.internal.ys.p.aU || cgVar == com.google.android.libraries.navigation.internal.ys.p.aT;
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final void o(List list) {
        p(list);
    }

    public final String toString() {
        ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.h();
        akVarB.g("action", this.f27052a);
        al alVar = this.f27053d;
        akVarB.g("uiState", alVar == null ? null : alVar.toString());
        akVarB.g("contentEi", this.f27054e);
        akVarB.g("contentVed", this.f27055f);
        akVarB.g("dataReference", null);
        akVarB.g("clientLeafVe", this.f27056g);
        akVarB.g("featureFprint", null);
        akVarB.g("isFeatureFprintScrubbed", null);
        return akVarB.toString();
    }

    public final synchronized void w() {
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final synchronized void y(at atVar) {
        try {
            super.y(atVar);
            el elVar = (el) em.f41323a.q();
            if (!elVar.f15117b.G()) {
                elVar.x();
            }
            ac acVar = this.f27052a;
            bi biVar = elVar.f15117b;
            em emVar = (em) biVar;
            emVar.f41326c = acVar.f26957a.V;
            emVar.f41325b |= 2;
            al alVar = this.f27053d;
            if (alVar != null) {
                if (!biVar.G()) {
                    elVar.x();
                }
                em emVar2 = (em) elVar.f15117b;
                emVar2.f41327d = alVar;
                emVar2.f41325b |= 8;
            }
            String str = this.f27054e;
            if (str != null) {
                if (!elVar.f15117b.G()) {
                    elVar.x();
                }
                em emVar3 = (em) elVar.f15117b;
                emVar3.f41325b |= 16;
                emVar3.f41328e = str;
            }
            if (this.f27055f != null) {
                en enVar = (en) eo.f41335a.q();
                String str2 = this.f27055f;
                if (!enVar.f15117b.G()) {
                    enVar.x();
                }
                eo eoVar = (eo) enVar.f15117b;
                str2.getClass();
                eoVar.f41337b |= 2;
                eoVar.f41338c = str2;
                if (!elVar.f15117b.G()) {
                    elVar.x();
                }
                em emVar4 = (em) elVar.f15117b;
                eo eoVar2 = (eo) enVar.v();
                eoVar2.getClass();
                emVar4.f41329f = eoVar2;
                emVar4.f41325b |= 32;
            }
            cg cgVar = this.f27056g;
            if (cgVar != null) {
                cb cbVarB = ae.b(cgVar);
                if (!elVar.f15117b.G()) {
                    elVar.x();
                }
                em emVar5 = (em) elVar.f15117b;
                cbVarB.getClass();
                emVar5.f41330g = cbVarB;
                emVar5.f41325b |= 64;
            }
            bk bkVar = this.f27057h;
            if (bkVar != null) {
                if (!elVar.f15117b.G()) {
                    elVar.x();
                }
                em emVar6 = (em) elVar.f15117b;
                emVar6.f41333j = bkVar;
                emVar6.f41325b |= 512;
            }
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            em emVar7 = (em) elVar.v();
            au auVar2 = au.f41011a;
            emVar7.getClass();
            auVar.f41022k = emVar7;
            auVar.f41013b |= 4096;
            y yVar = ((au) atVar.f15117b).f41017f;
            if (yVar == null) {
                yVar = y.f41434a;
            }
            bb bbVar = (bb) yVar.H(5);
            bbVar.z(yVar);
            x xVar = (x) bbVar;
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar3 = (au) atVar.f15117b;
            y yVar2 = (y) xVar.v();
            yVar2.getClass();
            auVar3.f41017f = yVar2;
            auVar3.f41013b |= 64;
        } catch (Throwable th) {
            throw th;
        }
    }
}
