package com.google.android.libraries.navigation.internal.sm;

import android.content.Context;
import com.google.android.libraries.navigation.internal.abb.lc;
import com.google.android.libraries.navigation.internal.abb.ld;
import com.google.android.libraries.navigation.internal.abb.le;
import com.google.android.libraries.navigation.internal.abb.lf;
import com.google.android.libraries.navigation.internal.abb.lg;
import com.google.android.libraries.navigation.internal.abb.lh;
import com.google.android.libraries.navigation.internal.abb.li;
import com.google.android.libraries.navigation.internal.abb.lj;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.am;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.hw;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.di.ao;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yv.br;
import com.google.android.libraries.navigation.internal.yv.bv;
import com.google.android.libraries.navigation.internal.yv.ci;
import com.google.android.libraries.navigation.internal.yv.cj;
import com.google.android.libraries.navigation.internal.yv.cv;
import com.google.android.libraries.navigation.internal.yv.cx;
import com.google.android.libraries.navigation.internal.yv.dp;
import com.google.android.libraries.navigation.internal.yv.em;
import com.google.android.libraries.navigation.internal.yv.en;
import com.google.android.libraries.navigation.internal.yv.ew;
import com.google.android.libraries.navigation.internal.yv.ex;
import com.google.android.libraries.navigation.internal.ze.bl;
import j$.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ez f35782a;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f35783w = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sm.p");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final long f35784x = TimeUnit.MINUTES.toMillis(5);
    private final com.google.android.libraries.navigation.internal.ir.e A;
    private final com.google.android.libraries.navigation.internal.kc.b B;
    private final com.google.android.libraries.navigation.internal.dd.a C;
    private final com.google.android.libraries.navigation.internal.gk.q G;
    private final an H;
    private final AtomicInteger I;
    private final ArrayList J;
    private boolean K;
    private final AtomicBoolean L;
    private final AtomicReference M;
    private final m N;
    private final o O;
    private final com.google.android.libraries.navigation.internal.rn.a P;
    private final com.google.android.libraries.navigation.internal.zc.c Q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f35785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final aa f35786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f35787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f35788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ac f35789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ac f35790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f35791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public br f35792i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public bv f35794k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final an f35798o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public er f35800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f35801r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f35802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f35803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.rg.b f35804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final k f35805v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.n f35806y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Executor f35807z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f35793j = Long.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f35795l = Long.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayDeque f35796m = new ArrayDeque();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayDeque f35797n = new ArrayDeque();
    private final AtomicBoolean D = new AtomicBoolean(false);
    private final w E = new w();
    private final com.google.android.libraries.navigation.internal.nh.t F = new l(this);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35799p = false;

    static {
        ev evVar = new ev();
        evVar.e(0, com.google.android.libraries.navigation.internal.yv.q.IN_VEHICLE);
        evVar.e(1, com.google.android.libraries.navigation.internal.yv.q.ON_BICYCLE);
        evVar.e(2, com.google.android.libraries.navigation.internal.yv.q.ON_FOOT);
        evVar.e(3, com.google.android.libraries.navigation.internal.yv.q.STILL);
        evVar.e(4, com.google.android.libraries.navigation.internal.yv.q.UNKNOWN);
        evVar.e(5, com.google.android.libraries.navigation.internal.yv.q.TILTING);
        evVar.e(6, com.google.android.libraries.navigation.internal.yv.q.EXITING_VEHICLE);
        evVar.e(7, com.google.android.libraries.navigation.internal.yv.q.WALKING);
        evVar.e(8, com.google.android.libraries.navigation.internal.yv.q.RUNNING);
        evVar.e(9, com.google.android.libraries.navigation.internal.yv.q.OFF_BODY);
        evVar.e(15, com.google.android.libraries.navigation.internal.yv.q.SLEEPING);
        evVar.e(16, com.google.android.libraries.navigation.internal.yv.q.IN_ROAD_VEHICLE);
        evVar.e(17, com.google.android.libraries.navigation.internal.yv.q.IN_RAIL_VEHICLE);
        evVar.e(18, com.google.android.libraries.navigation.internal.yv.q.IN_TWO_WHEELER_VEHICLE);
        evVar.e(19, com.google.android.libraries.navigation.internal.yv.q.IN_FOUR_WHEELER_VEHICLE);
        evVar.e(20, com.google.android.libraries.navigation.internal.yv.q.IN_CAR);
        evVar.e(21, com.google.android.libraries.navigation.internal.yv.q.IN_BUS);
        f35782a = evVar.d();
    }

    public p(Context context, com.google.android.libraries.navigation.internal.gc.l lVar, com.google.android.libraries.navigation.internal.rp.k kVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.hc.ab abVar, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.rn.a aVar, Executor executor, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar, bl blVar, com.google.android.libraries.navigation.internal.kc.b bVar2, com.google.android.libraries.navigation.internal.dd.a aVar2, com.google.android.libraries.navigation.internal.au.k kVar2, com.google.android.libraries.navigation.internal.ay.c cVar, com.google.android.libraries.navigation.internal.gk.q qVar, aa aaVar, com.google.android.libraries.navigation.internal.gk.d dVar2, an anVar, an anVar2, com.google.android.libraries.navigation.internal.zc.c cVar2) {
        int i7 = er.f39868d;
        this.f35800q = lr.f40142a;
        this.J = new ArrayList();
        this.K = false;
        this.L = new AtomicBoolean(false);
        this.M = new AtomicReference(null);
        this.f35801r = Long.MIN_VALUE;
        this.f35802s = false;
        this.f35803t = 0L;
        this.f35806y = nVar;
        this.P = aVar;
        this.f35807z = executor;
        this.A = eVar;
        this.f35785b = bVar;
        this.B = bVar2;
        this.C = aVar2;
        this.G = qVar;
        this.Q = cVar2;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.I = atomicInteger;
        this.f35786c = aaVar;
        this.f35798o = anVar;
        h hVar = new h(bVar2, blVar, aaVar, abVar);
        ac acVar = new ac();
        this.f35790g = acVar;
        ac acVar2 = new ac();
        this.f35789f = acVar2;
        e eVar2 = new e(bVar, aaVar);
        this.f35788e = eVar2;
        this.f35791h = new d(dVar, lVar, context, kVar, kVar2, cVar, qVar, anVar2);
        this.f35787d = new z(dVar, eVar, bVar, blVar, aaVar, acVar, acVar2, eVar2, hVar, atomicInteger);
        this.f35805v = new k(context);
        this.N = new m(this);
        this.O = new o(this);
        this.H = com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    public static am b(Duration duration) {
        try {
            return com.google.android.libraries.navigation.internal.adj.b.a(duration);
        } catch (IllegalArgumentException unused) {
            return com.google.android.libraries.navigation.internal.adj.a.f15362a;
        }
    }

    public final n a(int i7) {
        for (int i8 = 0; i8 < this.J.size(); i8++) {
            n nVar = (n) this.J.get(i8);
            if (nVar.f35775a == i7) {
                this.J.remove(i8);
                return nVar;
            }
        }
        return null;
    }

    public final hx c(boolean z6) {
        ap.NAVIGATION_INTERNAL.f();
        long jC = this.f35785b.c();
        int iMax = 0;
        int i7 = 0;
        while (i7 < this.J.size()) {
            if (jC >= ((n) this.J.get(i7)).f35780f) {
                this.J.remove(i7);
                i7--;
            }
            i7++;
        }
        int iA = ew.a(this.f35786c.f35689a.f41841z);
        if (iA == 0) {
            iA = ew.f41811a;
        }
        ar.k(iA == ew.f41812b);
        if (!i("getReportingParams")) {
            return null;
        }
        ex exVar = this.f35786c.f35689a;
        boolean z7 = exVar.f41820e;
        boolean z8 = exVar.f41819d && exVar.f41827l > 0 && !this.f35788e.d();
        if (!z7 && !z8) {
            return null;
        }
        AtomicInteger atomicInteger = this.I;
        e eVar = this.f35788e;
        int andIncrement = atomicInteger.getAndIncrement();
        int iA2 = eVar.c() ? this.f35788e.a() : -1;
        boolean z9 = z6 || this.f35799p;
        ac acVarB = z7 ? this.f35790g.b(z9) : this.f35790g.clone();
        ac acVarB2 = z8 ? this.f35789f.b(z9) : this.f35789f.clone();
        this.J.add(new n(andIncrement, acVarB, acVarB2, (!z7 || z9) ? acVarB.clone() : acVarB.b(true), iA2, jC + f35784x));
        lh lhVar = (lh) li.f9310a.q();
        if (!lhVar.f15117b.G()) {
            lhVar.x();
        }
        bi biVar = lhVar.f15117b;
        li liVar = (li) biVar;
        liVar.f9312b |= 1;
        liVar.f9315e = z7;
        aa aaVar = this.f35786c;
        if (!biVar.G()) {
            lhVar.x();
        }
        boolean z10 = aaVar.f35696h;
        li liVar2 = (li) lhVar.f15117b;
        liVar2.f9312b |= 4;
        liVar2.f9316f = z10;
        al alVarB = al.b(this.f35786c.f35689a.A);
        if (alVarB == null) {
            alVarB = al.DRIVE;
        }
        boolean z11 = alVarB == al.TRANSIT;
        if (!lhVar.f15117b.G()) {
            lhVar.x();
        }
        li liVar3 = (li) lhVar.f15117b;
        liVar3.f9313c = 12;
        liVar3.f9314d = Boolean.valueOf(z11);
        int i8 = acVarB.f35710a;
        if (!lhVar.f15117b.G()) {
            lhVar.x();
        }
        bi biVar2 = lhVar.f15117b;
        li liVar4 = (li) biVar2;
        liVar4.f9312b |= 128;
        liVar4.f9321k = i8;
        int i9 = acVarB.f35711b;
        if (!biVar2.G()) {
            lhVar.x();
        }
        bi biVar3 = lhVar.f15117b;
        li liVar5 = (li) biVar3;
        liVar5.f9312b |= 256;
        liVar5.f9322l = i9;
        z zVar = this.f35787d;
        if (!biVar3.G()) {
            lhVar.x();
        }
        long j7 = zVar.f35820b;
        bi biVar4 = lhVar.f15117b;
        li liVar6 = (li) biVar4;
        liVar6.f9312b |= 8;
        liVar6.f9317g = j7;
        int i10 = this.f35786c.f35689a.f41830o;
        if (!biVar4.G()) {
            lhVar.x();
        }
        bi biVar5 = lhVar.f15117b;
        li liVar7 = (li) biVar5;
        liVar7.f9312b |= 16;
        liVar7.f9318h = i10;
        int i11 = this.f35786c.f35689a.f41840y;
        if (!biVar5.G()) {
            lhVar.x();
        }
        li liVar8 = (li) lhVar.f15117b;
        liVar8.f9312b |= 1024;
        liVar8.f9323m = i11;
        li liVar9 = (li) lhVar.v();
        ld ldVar = (ld) lg.f9302a.q();
        if (!ldVar.f15117b.G()) {
            ldVar.x();
        }
        bi biVar6 = ldVar.f15117b;
        lg lgVar = (lg) biVar6;
        lgVar.f9304b |= 1;
        lgVar.f9305c = z8;
        int i12 = acVarB2.f35710a;
        if (!biVar6.G()) {
            ldVar.x();
        }
        bi biVar7 = ldVar.f15117b;
        lg lgVar2 = (lg) biVar7;
        lgVar2.f9304b |= 4;
        lgVar2.f9307e = i12;
        int i13 = acVarB2.f35711b;
        if (!biVar7.G()) {
            ldVar.x();
        }
        lg lgVar3 = (lg) ldVar.f15117b;
        lgVar3.f9304b |= 8;
        lgVar3.f9308f = i13;
        le leVar = (le) lf.f9296a.q();
        int i14 = this.f35786c.f35689a.f41827l;
        if (!leVar.f15117b.G()) {
            leVar.x();
        }
        bi biVar8 = leVar.f15117b;
        lf lfVar = (lf) biVar8;
        lfVar.f9298b |= 1;
        lfVar.f9299c = i14;
        int i15 = this.f35786c.f35689a.f41828m;
        if (!biVar8.G()) {
            leVar.x();
        }
        bi biVar9 = leVar.f15117b;
        lf lfVar2 = (lf) biVar9;
        lfVar2.f9298b |= 2;
        lfVar2.f9300d = i15;
        int i16 = this.f35786c.f35689a.f41829n;
        if (!biVar9.G()) {
            leVar.x();
        }
        lf lfVar3 = (lf) leVar.f15117b;
        lfVar3.f9298b |= 4;
        lfVar3.f9301e = i16;
        if (!ldVar.f15117b.G()) {
            ldVar.x();
        }
        lg lgVar4 = (lg) ldVar.f15117b;
        lf lfVar4 = (lf) leVar.v();
        lfVar4.getClass();
        lgVar4.f9309g = lfVar4;
        lgVar4.f9304b |= 16;
        lg lgVar5 = (lg) ldVar.v();
        hw hwVar = (hw) hx.f17170a.q();
        long jA = this.f35786c.a();
        if (!hwVar.f15117b.G()) {
            hwVar.x();
        }
        bi biVar10 = hwVar.f15117b;
        hx hxVar = (hx) biVar10;
        hxVar.f17172b |= 2;
        hxVar.f17174d = jA;
        aa aaVar2 = this.f35786c;
        if (!biVar10.G()) {
            hwVar.x();
        }
        long j8 = aaVar2.f35691c;
        bi biVar11 = hwVar.f15117b;
        hx hxVar2 = (hx) biVar11;
        hxVar2.f17172b |= 4;
        hxVar2.f17175e = j8;
        if (!biVar11.G()) {
            hwVar.x();
        }
        hx hxVar3 = (hx) hwVar.f15117b;
        hxVar3.f17172b |= 128;
        hxVar3.f17179i = andIncrement;
        lc lcVar = (lc) lj.f9324a.q();
        if (!lcVar.f15117b.G()) {
            lcVar.x();
        }
        lj ljVar = (lj) lcVar.f15117b;
        liVar9.getClass();
        ljVar.f9327c = liVar9;
        ljVar.f9326b |= 1;
        if (!lcVar.f15117b.G()) {
            lcVar.x();
        }
        lj ljVar2 = (lj) lcVar.f15117b;
        lgVar5.getClass();
        ljVar2.f9328d = lgVar5;
        ljVar2.f9326b |= 2;
        if (!hwVar.f15117b.G()) {
            hwVar.x();
        }
        hx hxVar4 = (hx) hwVar.f15117b;
        lj ljVar3 = (lj) lcVar.v();
        ljVar3.getClass();
        hxVar4.f17173c = ljVar3;
        hxVar4.f17172b |= 1;
        e eVar2 = this.f35788e;
        if (!eVar2.c()) {
            iMax = eVar2.f35728a.f35693e;
        } else if (!eVar2.f35737j) {
            iMax = z6 ? eVar2.f35728a.f35693e : Math.max(eVar2.f35728a.f35693e - eVar2.f35736i, 0);
        }
        if (!hwVar.f15117b.G()) {
            hwVar.x();
        }
        bi biVar12 = hwVar.f15117b;
        hx hxVar5 = (hx) biVar12;
        hxVar5.f17172b |= 32;
        hxVar5.f17177g = iMax;
        aa aaVar3 = this.f35786c;
        if (!biVar12.G()) {
            hwVar.x();
        }
        int i17 = aaVar3.f35694f;
        bi biVar13 = hwVar.f15117b;
        hx hxVar6 = (hx) biVar13;
        hxVar6.f17172b |= 64;
        hxVar6.f17178h = i17;
        aa aaVar4 = this.f35786c;
        String str = aaVar4.f35699k ? aaVar4.f35692d : null;
        if (str != null) {
            if (!biVar13.G()) {
                hwVar.x();
            }
            hx hxVar7 = (hx) hwVar.f15117b;
            hxVar7.f17172b |= 8;
            hxVar7.f17176f = str;
        }
        return (hx) hwVar.v();
    }

    public final void d(String str, com.google.android.libraries.navigation.internal.di.o oVar, boolean z6) {
        u uVar;
        if (i(str)) {
            ao aoVar = oVar.o().B;
            long j7 = oVar.o().f22614r;
            w wVar = this.E;
            if (aoVar == null) {
                uVar = new u(null, null);
            } else {
                dp dpVarA = w.a(wVar.f35814b, aoVar, j7, wVar.f35813a, new v() { // from class: com.google.android.libraries.navigation.internal.sm.r
                    @Override // com.google.android.libraries.navigation.internal.sm.v
                    public final boolean a(com.google.android.libraries.navigation.internal.di.an anVar) {
                        return anVar.f22626c;
                    }
                });
                dp dpVarA2 = w.a(wVar.f35814b, aoVar, j7, wVar.f35813a, new v() { // from class: com.google.android.libraries.navigation.internal.sm.s
                    @Override // com.google.android.libraries.navigation.internal.sm.v
                    public final boolean a(com.google.android.libraries.navigation.internal.di.an anVar) {
                        return anVar.f22627d;
                    }
                });
                long j8 = wVar.f35813a + 1;
                wVar.f35813a = j8;
                if (j8 == 2147483648L) {
                    wVar.f35813a = 0L;
                }
                wVar.f35814b = aoVar;
                uVar = new u(dpVarA, dpVarA2);
            }
            dp dpVar = uVar.f35811a;
            if (dpVar != null) {
                z zVar = this.f35787d;
                cv cvVar = (cv) cx.f41661a.q();
                if (!cvVar.f15117b.G()) {
                    cvVar.x();
                }
                cx cxVar = (cx) cvVar.f15117b;
                cxVar.f41665d = dpVar;
                cxVar.f41664c = 46;
                zVar.c(cvVar);
            }
            dp dpVar2 = uVar.f35812b;
            if (dpVar2 != null) {
                z zVar2 = this.f35787d;
                cv cvVar2 = (cv) cx.f41661a.q();
                if (!cvVar2.f15117b.G()) {
                    cvVar2.x();
                }
                cx cxVar2 = (cx) cvVar2.f15117b;
                cxVar2.f41665d = dpVar2;
                cxVar2.f41664c = 47;
                zVar2.c(cvVar2);
            }
            if (oVar.o().f22608l || oVar.o().f22609m || oVar.o().f22611o) {
                ci ciVar = (ci) cj.f41594a.q();
                boolean z7 = oVar.o().f22608l;
                if (!ciVar.f15117b.G()) {
                    ciVar.x();
                }
                cj cjVar = (cj) ciVar.f15117b;
                cjVar.f41596b |= 2;
                cjVar.f41598d = z7;
                boolean z8 = oVar.o().f22609m;
                if (!ciVar.f15117b.G()) {
                    ciVar.x();
                }
                cj cjVar2 = (cj) ciVar.f15117b;
                cjVar2.f41596b |= 4;
                cjVar2.f41599e = z8;
                boolean z9 = oVar.o().f22611o;
                if (!ciVar.f15117b.G()) {
                    ciVar.x();
                }
                cj cjVar3 = (cj) ciVar.f15117b;
                cjVar3.f41596b |= 8;
                cjVar3.f41600f = z9;
                long j9 = oVar.o().f22614r;
                if (j9 != -1) {
                    if (!ciVar.f15117b.G()) {
                        ciVar.x();
                    }
                    cj cjVar4 = (cj) ciVar.f15117b;
                    cjVar4.f41596b |= 1;
                    cjVar4.f41597c = j9;
                }
                cv cvVar3 = (cv) cx.f41661a.q();
                if (!cvVar3.f15117b.G()) {
                    cvVar3.x();
                }
                cx cxVar3 = (cx) cvVar3.f15117b;
                cj cjVar5 = (cj) ciVar.v();
                cjVar5.getClass();
                cxVar3.f41665d = cjVar5;
                cxVar3.f41664c = 5;
                this.f35787d.d(cvVar3, Long.valueOf(oVar.k()), false, null, null);
            }
            long jK = oVar.k();
            br brVar = this.f35792i;
            if (brVar != null) {
                if (jK - this.f35793j <= this.f35786c.f35689a.f41821f) {
                    cv cvVar4 = (cv) cx.f41661a.q();
                    if (!cvVar4.f15117b.G()) {
                        cvVar4.x();
                    }
                    cx cxVar4 = (cx) cvVar4.f15117b;
                    cxVar4.f41665d = brVar;
                    cxVar4.f41664c = 20;
                    this.f35787d.c(cvVar4);
                }
                this.f35792i = null;
                this.f35793j = Long.MIN_VALUE;
            }
            long jK2 = oVar.k();
            bv bvVar = this.f35794k;
            if (bvVar != null) {
                if (jK2 - this.f35795l <= this.f35786c.f35689a.f41821f) {
                    cv cvVar5 = (cv) cx.f41661a.q();
                    if (!cvVar5.f15117b.G()) {
                        cvVar5.x();
                    }
                    cx cxVar5 = (cx) cvVar5.f15117b;
                    cxVar5.f41665d = bvVar;
                    cxVar5.f41664c = 19;
                    this.f35787d.c(cvVar5);
                }
                this.f35794k = null;
                this.f35795l = Long.MIN_VALUE;
            }
            long jK3 = oVar.k();
            this.f35796m.size();
            if (!this.f35796m.isEmpty()) {
                while (!this.f35796m.isEmpty()) {
                    com.google.android.libraries.navigation.internal.rw.b bVar = (com.google.android.libraries.navigation.internal.rw.b) this.f35796m.peekLast();
                    Long l6 = (Long) this.f35797n.peekLast();
                    if (bVar != null && l6 != null) {
                        if (jK3 - l6.longValue() > this.f35786c.f35689a.f41821f) {
                            break;
                        }
                        this.f35796m.removeLast();
                        this.f35797n.removeLast();
                        j();
                    } else {
                        this.f35796m.removeLast();
                        this.f35797n.removeLast();
                    }
                }
            }
            this.f35787d.e(oVar, false);
        }
        this.f35787d.f(z6);
    }

    public final void e() {
        this.L.set(true);
        this.M.set(com.google.android.libraries.navigation.internal.zc.c.a());
        int iA = ew.a(this.f35786c.f35689a.f41841z);
        if (iA == 0) {
            iA = ew.f41811a;
        }
        if (iA == ew.f41812b) {
            c.f35716a.d(this.f35786c.a());
        }
        com.google.android.libraries.navigation.internal.ir.e eVar = this.A;
        fv fvVar = new fv();
        ap apVar = ap.NAVIGATION_INTERNAL;
        fvVar.b(com.google.android.libraries.navigation.internal.sk.d.class, new q(0, com.google.android.libraries.navigation.internal.sk.d.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.a.class, new q(1, com.google.android.libraries.navigation.internal.rw.a.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sk.c.class, new q(2, com.google.android.libraries.navigation.internal.sk.c.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.di.p.class, new q(3, com.google.android.libraries.navigation.internal.di.p.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.h.class, new q(4, com.google.android.libraries.navigation.internal.rw.h.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.c.class, new q(5, com.google.android.libraries.navigation.internal.sb.c.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.b.class, new q(6, com.google.android.libraries.navigation.internal.sb.b.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sk.b.class, new q(7, com.google.android.libraries.navigation.internal.sk.b.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rq.e.class, new q(8, com.google.android.libraries.navigation.internal.rq.e.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rq.c.class, new q(9, com.google.android.libraries.navigation.internal.rq.c.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.i.class, new q(10, com.google.android.libraries.navigation.internal.sb.i.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.dd.d.class, new q(11, com.google.android.libraries.navigation.internal.dd.d.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sp.b.class, new q(12, com.google.android.libraries.navigation.internal.sp.b.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.dd.f.class, new q(13, com.google.android.libraries.navigation.internal.dd.f.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.b.class, new q(14, com.google.android.libraries.navigation.internal.rw.b.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.dd.j.class, new q(15, com.google.android.libraries.navigation.internal.dd.j.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sk.g.class, new q(16, com.google.android.libraries.navigation.internal.sk.g.class, this, apVar));
        eVar.c(this, fvVar.a());
        this.f35806y.a(this.N, this.f35807z);
        this.P.c(this.O, this.f35807z);
        this.A.a(new com.google.android.libraries.navigation.internal.rw.d());
        if (this.D.compareAndSet(false, true)) {
            this.f35798o.g();
        }
    }

    public final void f(boolean z6, Runnable runnable) {
        this.L.set(false);
        this.M.set(null);
        this.f35806y.b(this.N);
        this.P.d(this.O);
        this.A.e(this);
        if (i("onSessionStop")) {
            em emVar = (em) en.f41784a.q();
            if (!emVar.f15117b.G()) {
                emVar.x();
            }
            en enVar = (en) emVar.f15117b;
            enVar.f41786b |= 1;
            enVar.f41787c = z6;
            cv cvVar = (cv) cx.f41661a.q();
            if (!cvVar.f15117b.G()) {
                cvVar.x();
            }
            cx cxVar = (cx) cvVar.f15117b;
            en enVar2 = (en) emVar.v();
            enVar2.getClass();
            cxVar.f41665d = enVar2;
            cxVar.f41664c = 21;
            this.f35787d.c(cvVar);
            com.google.android.libraries.navigation.internal.di.o oVarB = this.C.b();
            if (oVarB != null) {
                this.f35787d.e(oVarB, true);
            }
        }
        if (this.D.compareAndSet(true, false)) {
            this.f35798o.g();
        }
        z zVar = this.f35787d;
        if (zVar.f35821c != Long.MAX_VALUE) {
            zVar.b(runnable, zVar.a(zVar.f35819a.c()));
        }
        int i7 = er.f39868d;
        this.f35800q = lr.f40142a;
    }

    public final boolean g(int i7) {
        return this.f35788e.d() || i7 < this.f35786c.f35694f;
    }

    public final boolean h() {
        return this.L.get();
    }

    public final boolean i(String str) {
        al alVar = this.f35788e.f35735h;
        if (alVar != al.DRIVE && alVar != al.TAXICAB && alVar != al.TWO_WHEELER && alVar != al.TRANSIT && alVar != al.WALK && alVar != al.BICYCLE) {
            return false;
        }
        if (alVar == al.WALK) {
            boolean z6 = this.G.f25036a.ax;
            return false;
        }
        if (alVar == al.BICYCLE) {
            boolean z7 = this.G.f25036a.ay;
            return false;
        }
        int iA = ew.a(this.f35786c.f35689a.f41841z);
        if (iA == 0) {
            iA = ew.f41811a;
        }
        if (iA == ew.f41812b && !this.f35788e.c()) {
            return false;
        }
        if (!this.f35786c.f35689a.f41820e && this.f35788e.d()) {
            return false;
        }
        if (!this.K) {
            this.K = true;
            com.google.android.libraries.navigation.internal.ir.e eVar = this.A;
            aa aaVar = this.f35786c;
            boolean z8 = aaVar.f35696h;
            eVar.a(new com.google.android.libraries.navigation.internal.rw.g(aaVar.a()));
        }
        return true;
    }

    public final void j() {
        throw null;
    }
}
