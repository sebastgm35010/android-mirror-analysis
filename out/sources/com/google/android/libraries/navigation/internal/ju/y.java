package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.ez;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ys.bh;
import com.google.android.libraries.navigation.internal.ys.bi;
import com.google.android.libraries.navigation.internal.ys.bj;
import com.google.android.libraries.navigation.internal.ys.bk;
import com.google.android.libraries.navigation.internal.ys.ca;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.yu.ay;
import com.google.android.libraries.navigation.internal.yw.al;

/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public al f27001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f27002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cf f27003c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ez f27005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.za.n f27006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27007g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acy.b f27009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f27010j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bj f27004d = (bj) bk.f40756a.q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z f27008h = aa.g();

    public final ab a() {
        ab abVar = new ab(this.f27001a, this.f27010j, this.f27002b, this.f27003c, (bk) this.f27004d.v(), this.f27005e, null, false, this.f27008h.a(), this.f27009i, null);
        if (!abVar.k()) {
            ((com.google.android.libraries.navigation.internal.ye.h) ab.f26941a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 727)).p("Attempted to build invalid UE3 params, see http://go/gmm-logging-errors#general-validity");
        }
        return abVar;
    }

    @Deprecated
    public final ab b() {
        return new ab(this.f27001a, this.f27010j, this.f27002b, this.f27003c, (bk) this.f27004d.v(), this.f27005e, null, false, this.f27008h.a(), this.f27009i, null);
    }

    public final bi c() {
        com.google.android.libraries.navigation.internal.ht.b bVar = ((i) this.f27008h).f26978d;
        bi biVar = bi.f40740a;
        return (bi) com.google.android.libraries.navigation.internal.ht.b.e(bVar, (dg) biVar.H(7), biVar);
    }

    public final void d(String str) {
        if (true == aq.c(str)) {
            str = null;
        }
        this.f27010j = str;
    }

    public final void e(com.google.android.libraries.navigation.internal.yt.l lVar) {
        bi biVarC = c();
        if (biVarC == null) {
            biVarC = bi.f40740a;
        }
        bb bbVar = (bb) biVarC.H(5);
        bbVar.z(biVarC);
        bh bhVar = (bh) bbVar;
        if (!bhVar.f15117b.G()) {
            bhVar.x();
        }
        bi biVar = (bi) bhVar.f15117b;
        lVar.getClass();
        biVar.f40748h = lVar;
        biVar.f40745e |= 128;
        h((bi) bhVar.v());
    }

    public final void f(ay ayVar) {
        bj bjVar = this.f27004d;
        if (!bjVar.f15117b.G()) {
            bjVar.x();
        }
        bk bkVar = (bk) bjVar.f15117b;
        bk bkVar2 = bk.f40756a;
        ayVar.getClass();
        bkVar.f40759c = ayVar;
        bkVar.f40758b |= 8;
    }

    public final void g(com.google.android.libraries.navigation.internal.yw.ac acVar) {
        ((i) this.f27008h).f26976b = com.google.android.libraries.navigation.internal.ht.b.a(acVar);
    }

    public final void h(bi biVar) {
        ((i) this.f27008h).f26978d = com.google.android.libraries.navigation.internal.ht.b.a(biVar);
    }

    public final void i(ca caVar) {
        this.f27008h.c(caVar);
    }
}
