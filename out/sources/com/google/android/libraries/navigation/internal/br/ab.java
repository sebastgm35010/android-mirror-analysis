package com.google.android.libraries.navigation.internal.br;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fp;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.fs;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.gl;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.nu.au;
import com.google.android.libraries.navigation.internal.pt.ax;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lw;
import j$.time.Duration;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f20744a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.br.ab");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ez f20745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.cs.t f20746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile er f20747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.oc.j f20748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f20749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pt.al f20750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.cz.b f20751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.ai f20752i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final au f20753j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.ag f20754k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pt.h f20755l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public er f20756m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f20757n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nw.h f20758o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Executor f20759p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f20760q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bp.al f20761r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f20762s;

    public ab(List list, com.google.android.libraries.navigation.internal.ya.an anVar, com.google.android.libraries.navigation.internal.pt.al alVar, com.google.android.libraries.navigation.internal.cz.b bVar, com.google.android.libraries.navigation.internal.nu.ai aiVar, au auVar, com.google.android.libraries.navigation.internal.nu.ag agVar, com.google.android.libraries.navigation.internal.pt.h hVar, com.google.android.libraries.navigation.internal.nw.h hVar2, Context context, Executor executor, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.bp.al alVar2, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.eg.h hVar3, boolean z8) {
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        this.f20747d = erVar;
        this.f20757n = er.o(fu.n(list));
        this.f20749f = anVar;
        this.f20750g = alVar;
        this.f20751h = null;
        this.f20752i = aiVar;
        this.f20753j = auVar;
        this.f20754k = agVar;
        this.f20755l = hVar;
        this.f20758o = hVar2;
        this.f20759p = executor;
        this.f20748e = null;
        this.f20762s = z7;
        this.f20761r = alVar2;
        this.f20746c = new com.google.android.libraries.navigation.internal.cs.t(context, auVar, (com.google.android.libraries.navigation.internal.ny.h) anVar.b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.br.v
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((com.google.android.libraries.navigation.internal.nx.b) obj).g();
            }
        }).f(), z7, z6, null, dVar, null, hVar3);
        this.f20756m = erVar;
        this.f20745b = lw.f40155b;
        this.f20760q = z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        er erVar = this.f20747d;
        int i7 = ((lr) erVar).f40144c;
        for (int i8 = 0; i8 < i7; i8++) {
            ((ax) erVar.get(i8)).c();
        }
        this.f20747d = lr.f40142a;
    }

    public final boolean b(com.google.android.libraries.navigation.internal.nt.c cVar, ej ejVar) {
        boolean zK;
        fe feVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13833k;
        if (feVar == null) {
            feVar = fe.f13816a;
        }
        com.google.android.libraries.navigation.internal.bt.e eVarB = com.google.android.libraries.navigation.internal.bt.e.b(feVar, this.f20753j);
        if (!eVarB.f21235b) {
            return false;
        }
        gl glVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13834l;
        if (glVar == null) {
            glVar = gl.f13977a;
        }
        if (glVar.f13981d == null) {
            com.google.android.libraries.navigation.internal.aco.aj ajVar = com.google.android.libraries.navigation.internal.aco.aj.f13356a;
        }
        String strD = com.google.android.libraries.navigation.internal.bu.l.d(ejVar, this.f20762s);
        int i7 = ejVar.f13731c;
        com.google.android.libraries.navigation.internal.zp.d dVar = (i7 == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13826d;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        int i8 = dVar.f42553c;
        com.google.android.libraries.navigation.internal.zp.d dVar2 = (i7 == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13826d;
        if (dVar2 == null) {
            dVar2 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        long j7 = dVar2.f42553c;
        boolean z6 = this.f20760q;
        Duration durationOfSeconds = Duration.ofSeconds(j7);
        if (z6) {
            com.google.android.libraries.navigation.internal.cs.t tVar = this.f20746c;
            if (!eVarB.f21236c) {
                durationOfSeconds = com.google.android.libraries.navigation.internal.cs.t.f22095a;
            }
            zK = tVar.g(cVar, durationOfSeconds, strD, ejVar);
        } else {
            zK = this.f20746c.k(cVar, true == eVarB.f21236c ? i8 : 0, strD, ejVar);
        }
        if (this.f20760q && zK) {
            fq fqVar = ((ed) cVar.c().f15117b).f11887u;
            if (fqVar == null) {
                fqVar = fq.f12061a;
            }
            bh bhVar = fs.f12086w;
            bh bhVarS = bi.s(bhVar);
            fqVar.h(bhVarS);
            if (!fqVar.A.n(bhVarS.f15126d)) {
                dw dwVarC = cVar.c();
                bb bbVar = (bb) fqVar.H(5);
                bbVar.z(fqVar);
                fp fpVar = (fp) bbVar;
                fpVar.E(bhVar, cx.f11733a);
                if (!dwVarC.f15117b.G()) {
                    dwVarC.x();
                }
                ed edVar = (ed) dwVarC.f15117b;
                fq fqVar2 = (fq) fpVar.v();
                fqVar2.getClass();
                edVar.f11887u = fqVar2;
                edVar.f11868b |= 131072;
                return true;
            }
        }
        return zK;
    }

    public final boolean c(ej ejVar) {
        fe feVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13833k;
        if (feVar == null) {
            feVar = fe.f13816a;
        }
        return com.google.android.libraries.navigation.internal.bt.e.b(feVar, this.f20753j).f21235b;
    }
}
