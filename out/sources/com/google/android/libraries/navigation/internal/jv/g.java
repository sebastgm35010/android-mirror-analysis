package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yu.ar;
import com.google.android.libraries.navigation.internal.yu.as;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.bd;
import com.google.android.libraries.navigation.internal.yu.be;
import com.google.android.libraries.navigation.internal.yu.eh;
import com.google.android.libraries.navigation.internal.yu.ej;
import com.google.android.libraries.navigation.internal.yu.ek;
import com.google.android.libraries.navigation.internal.yu.x;
import com.google.android.libraries.navigation.internal.yu.y;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f27028a = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final at f27029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f27030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ys.d f27031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private an f27032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ju.o f27033h;

    public g(long j7) {
        this(j7, j7, com.google.android.libraries.navigation.internal.ju.o.f26989a);
    }

    private final synchronized au w() {
        at atVar;
        atVar = (at) au.f41011a.r((au) this.f27029d.v());
        y(atVar);
        return (au) atVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.jv.c
    public synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            au auVarW = w();
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar = (lc) lbVar.f15117b;
            lc lcVar2 = lc.f17489a;
            auVarW.getClass();
            lcVar.f17500k = auVarW;
            lcVar.f17491b |= 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int n() {
        return ((au) this.f27029d.f15117b).f41015d;
    }

    public void o(List list) {
        p(list);
    }

    protected final synchronized void p(List list) {
        com.google.android.libraries.navigation.internal.yw.b bVarA;
        com.google.android.libraries.navigation.internal.yw.d dVarA;
        com.google.android.libraries.navigation.internal.yw.d dVarC;
        try {
            at atVar = this.f27029d;
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            au auVar2 = au.f41011a;
            auVar.f41019h = dj.f15216a;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.libraries.navigation.internal.ju.l lVar = (com.google.android.libraries.navigation.internal.ju.l) it.next();
                ar arVar = (ar) as.f41004a.q();
                com.google.android.libraries.navigation.internal.js.c cVarA = lVar.a();
                if (cVarA != null && (dVarC = cVarA.c()) != null) {
                    if (!arVar.f15117b.G()) {
                        arVar.x();
                    }
                    as asVar = (as) arVar.f15117b;
                    asVar.f41007c = dVarC;
                    asVar.f41006b |= 1;
                }
                if (lVar.b() != null && (dVarA = com.google.android.libraries.navigation.internal.js.a.a(lVar.b())) != null) {
                    if (!arVar.f15117b.G()) {
                        arVar.x();
                    }
                    as asVar2 = (as) arVar.f15117b;
                    asVar2.f41008d = dVarA;
                    asVar2.f41006b |= 2;
                }
                if (lVar.c() != null && (bVarA = com.google.android.libraries.navigation.internal.ju.k.a(lVar.c())) != null) {
                    if (!arVar.f15117b.G()) {
                        arVar.x();
                    }
                    as asVar3 = (as) arVar.f15117b;
                    asVar3.f41009e = bVarA;
                    asVar3.f41006b |= 4;
                }
                at atVar2 = this.f27029d;
                if (!atVar2.f15117b.G()) {
                    atVar2.x();
                }
                au auVar3 = (au) atVar2.f15117b;
                as asVar4 = (as) arVar.v();
                asVar4.getClass();
                bz bzVar = auVar3.f41019h;
                if (!bzVar.c()) {
                    auVar3.f41019h = bi.y(bzVar);
                }
                auVar3.f41019h.add(asVar4);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean q() {
        return (((au) this.f27029d.f15117b).f41013b & 4) != 0;
    }

    public final synchronized void r(com.google.android.libraries.navigation.internal.ys.d dVar) {
        this.f27031f = dVar;
    }

    public final synchronized void s(com.google.android.libraries.navigation.internal.yu.m mVar) {
        try {
            at atVar = this.f27029d;
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            au auVar2 = au.f41011a;
            mVar.getClass();
            auVar.f41020i = mVar;
            auVar.f41013b |= 512;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void t(int[] iArr) {
        this.f27030e = iArr;
    }

    public final synchronized void u(int i7) {
        try {
            at atVar = this.f27029d;
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            au auVar2 = au.f41011a;
            auVar.f41013b |= 4;
            auVar.f41015d = i7;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void v(ej ejVar) {
        this.f27032g = an.i(ejVar);
    }

    public synchronized void y(at atVar) {
        try {
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            au auVar2 = au.f41011a;
            auVar.f41021j = bj.f15127a;
            for (int i7 : this.f27030e) {
                if (!atVar.f15117b.G()) {
                    atVar.x();
                }
                au auVar3 = (au) atVar.f15117b;
                bq bqVar = auVar3.f41021j;
                if (!bqVar.c()) {
                    auVar3.f41021j = bi.w(bqVar);
                }
                auVar3.f41021j.h(i7);
            }
            y yVar = ((au) atVar.f15117b).f41017f;
            if (yVar == null) {
                yVar = y.f41434a;
            }
            bb bbVar = (bb) yVar.H(5);
            bbVar.z(yVar);
            x xVar = (x) bbVar;
            com.google.android.libraries.navigation.internal.ys.d dVar = this.f27031f;
            if (dVar != null) {
                com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
                if (!xVar.f15117b.G()) {
                    xVar.x();
                }
                y yVar2 = (y) xVar.f15117b;
                yVar2.f41442h = dVar;
                yVar2.f41436b |= 2048;
            }
            ej ejVar = (ej) this.f27032g.f();
            if (ejVar != null) {
                eh ehVar = (eh) ek.f41319a.q();
                if (!ehVar.f15117b.G()) {
                    ehVar.x();
                }
                ek ekVar = (ek) ehVar.f15117b;
                ekVar.f41322c = ejVar.f41318d;
                ekVar.f41321b |= 1;
                ek ekVar2 = (ek) ehVar.v();
                if (!atVar.f15117b.G()) {
                    atVar.x();
                }
                au auVar4 = (au) atVar.f15117b;
                ekVar2.getClass();
                auVar4.f41016e = ekVar2;
                auVar4.f41013b |= 32;
            }
            com.google.android.libraries.navigation.internal.wa.b bVarC = com.google.android.libraries.navigation.internal.wa.b.c();
            long j7 = bVarC.f38191n;
            double d7 = bVarC.f38192o;
            long jMax = Math.max(0L, j7);
            int iMax = (int) Math.max(0L, Math.min(2147483647L, Math.round(d7 / 1024.0d)));
            int iMax2 = (int) Math.max(0L, Math.min(2147483647L, Math.round(bVarC.f38193p / 1024.0d)));
            bd bdVar = (bd) be.f41055a.q();
            if (!bdVar.f15117b.G()) {
                bdVar.x();
            }
            bi biVar = bdVar.f15117b;
            be beVar = (be) biVar;
            beVar.f41057b |= 1;
            beVar.f41058c = jMax;
            if (!biVar.G()) {
                bdVar.x();
            }
            bi biVar2 = bdVar.f15117b;
            be beVar2 = (be) biVar2;
            beVar2.f41057b |= 4;
            beVar2.f41060e = iMax;
            if (!biVar2.G()) {
                bdVar.x();
            }
            be beVar3 = (be) bdVar.f15117b;
            beVar3.f41057b |= 2;
            beVar3.f41059d = iMax2;
            int i8 = com.google.android.libraries.navigation.internal.kj.a.f27663a;
            be beVar4 = (be) bdVar.v();
            if (!xVar.f15117b.G()) {
                xVar.x();
            }
            y yVar3 = (y) xVar.f15117b;
            beVar4.getClass();
            yVar3.f41441g = beVar4;
            yVar3.f41436b |= 128;
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar5 = (au) atVar.f15117b;
            y yVar4 = (y) xVar.v();
            yVar4.getClass();
            auVar5.f41017f = yVar4;
            auVar5.f41013b |= 64;
        } catch (Throwable th) {
            throw th;
        }
    }

    public g(long j7, long j8, com.google.android.libraries.navigation.internal.ju.o oVar) {
        super(j7, j8);
        this.f27030e = f27028a;
        this.f27031f = null;
        this.f27032g = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f27029d = (at) au.f41011a.q();
        this.f27033h = oVar;
    }
}
