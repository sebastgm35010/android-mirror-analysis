package com.google.android.libraries.navigation.internal.ro;

import android.content.Context;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
class dv implements dx, com.google.android.libraries.navigation.internal.rp.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34499v = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.dv");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f34500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f34501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct f34502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rs.d f34503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ao f34504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final cn f34505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rp.p f34506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f34507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f34508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rp.c f34509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rp.g f34510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f34511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Resources f34512m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.f f34513n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f34514o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ds f34515p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final dt f34516q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f34518s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Executor f34521w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f34517r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicBoolean f34519t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a f34520u = new dq(this);

    public dv(Executor executor, com.google.android.libraries.navigation.internal.ze.bl blVar, ao aoVar, ct ctVar, com.google.android.libraries.navigation.internal.rs.d dVar, com.google.android.libraries.navigation.internal.hi.d dVar2, com.google.android.libraries.navigation.internal.rp.g gVar, com.google.android.libraries.navigation.internal.rp.c cVar, Context context, Resources resources, com.google.android.libraries.navigation.internal.rp.p pVar, cn cnVar, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.gk.d dVar3, ds dsVar, dt dtVar) {
        this.f34500a = executor;
        this.f34501b = blVar;
        this.f34521w = new com.google.android.libraries.navigation.internal.ze.bx(blVar);
        this.f34502c = ctVar;
        this.f34503d = dVar;
        this.f34507h = dVar2;
        this.f34510k = gVar;
        this.f34509j = cVar;
        this.f34511l = context;
        this.f34512m = resources;
        this.f34506g = pVar;
        this.f34505f = cnVar;
        this.f34504e = aoVar;
        this.f34513n = fVar;
        this.f34514o = dVar3;
        this.f34515p = dsVar;
        this.f34516q = dtVar;
    }

    final com.google.android.libraries.navigation.internal.ze.bh a(final boolean z6) {
        this.f34503d.c();
        return com.google.android.libraries.navigation.internal.ze.j.h(b(), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ro.dd
            /* JADX WARN: Code duplicated, block: B:100:0x01d6 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:101:0x01d8  */
            /* JADX WARN: Code duplicated, block: B:103:0x01e0  */
            /* JADX WARN: Code duplicated, block: B:123:0x0253  */
            /* JADX WARN: Code duplicated, block: B:69:0x012b  */
            /* JADX WARN: Code duplicated, block: B:93:0x01b4  */
            /* JADX WARN: Code duplicated, block: B:94:0x01b6  */
            /* JADX WARN: Code duplicated, block: B:97:0x01c7  */
            /* JADX WARN: Code duplicated, block: B:99:0x01cf  */
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                ew ewVar;
                c cVarA;
                c cVarA2;
                int i7;
                long[] jArr;
                com.google.android.libraries.navigation.internal.bs.bs bsVar;
                long[] jArr2;
                es esVar;
                dv dvVar = this.f34478a;
                if (dvVar.f34508i != null) {
                    return Boolean.TRUE;
                }
                boolean z7 = z6;
                if (!z7 && dvVar.f34518s != null) {
                    return Boolean.FALSE;
                }
                if (dvVar.f34517r.get()) {
                    return Boolean.FALSE;
                }
                ArrayList arrayList = new ArrayList();
                com.google.android.libraries.navigation.internal.rs.d dVar = dvVar.f34503d;
                com.google.android.libraries.navigation.internal.rs.c cVar = dVar.f34794c;
                if (cVar == com.google.android.libraries.navigation.internal.rs.c.SILENT) {
                    dvVar.h(dvVar.f34505f.a(dvVar.f34512m, com.google.android.libraries.navigation.internal.ef.g.A, com.google.android.libraries.navigation.internal.rp.r.NORMAL));
                    return Boolean.TRUE;
                }
                if (cVar == com.google.android.libraries.navigation.internal.rs.c.DELAY) {
                    dvVar.h(new ch(Long.parseLong(dVar.c())));
                    return Boolean.TRUE;
                }
                c cfVar = null;
                if (cVar == com.google.android.libraries.navigation.internal.rs.c.URI) {
                    throw null;
                }
                if (cVar == com.google.android.libraries.navigation.internal.rs.c.PREROLL_SOUND_ONLY) {
                    if (dvVar.f34502c.e(dvVar.f34510k)) {
                        return Boolean.FALSE;
                    }
                    dvVar.h(dvVar.f34515p.b().a(dvVar.f34503d));
                    return Boolean.TRUE;
                }
                if (l.w(dvVar.f34510k, dvVar.f34506g, dvVar.f34513n)) {
                    ds dsVar = dvVar.f34515p;
                    com.google.android.libraries.navigation.internal.rs.d dVar2 = dvVar.f34503d;
                    ai aiVarC = dsVar.c();
                    com.google.android.libraries.navigation.internal.bs.bs bsVar2 = dVar2.f34795d;
                    if (bsVar2 == null) {
                        esVar = null;
                    } else {
                        com.google.android.libraries.navigation.internal.rs.c cVar2 = dVar2.f34794c;
                        com.google.android.libraries.navigation.internal.bs.bn bnVarA = bsVar2.a();
                        if (cVar2 == com.google.android.libraries.navigation.internal.rs.c.ERROR) {
                            jArr2 = et.f34593d;
                        } else if (com.google.android.libraries.navigation.internal.bs.bw.d(bnVarA.f21036d)) {
                            int iOrdinal = bnVarA.f21037e.ordinal();
                            if (iOrdinal != 0) {
                                jArr2 = iOrdinal != 1 ? et.f34592c : et.f34591b;
                            } else {
                                jArr2 = et.f34590a;
                            }
                        } else {
                            jArr2 = et.f34594e;
                        }
                        esVar = new es(((et) aiVarC).f34595f, jArr2);
                    }
                    cd.a(esVar, arrayList);
                }
                if (l.x(dvVar.f34510k, dvVar.f34506g, dvVar.f34513n)) {
                    ds dsVar2 = dvVar.f34515p;
                    com.google.android.libraries.navigation.internal.rs.d dVar3 = dvVar.f34503d;
                    ex exVarF = dsVar2.f();
                    int iOrdinal2 = dVar3.f34794c.ordinal();
                    if (iOrdinal2 == 0) {
                        i7 = com.google.android.libraries.navigation.internal.kn.a.f27677g;
                    } else if (iOrdinal2 == 1 && (bsVar = dVar3.f34795d) != null) {
                        com.google.android.libraries.navigation.internal.rs.c cVar3 = dVar3.f34794c;
                        com.google.android.libraries.navigation.internal.bs.bn bnVarA2 = bsVar.a();
                        if (cVar3 == com.google.android.libraries.navigation.internal.rs.c.ERROR) {
                            i7 = com.google.android.libraries.navigation.internal.kn.a.f27676f;
                        } else if (com.google.android.libraries.navigation.internal.bs.bw.d(bnVarA2.f21036d)) {
                            int iOrdinal3 = bnVarA2.f21037e.ordinal();
                            if (iOrdinal3 == 0) {
                                i7 = com.google.android.libraries.navigation.internal.kn.a.f27672b;
                            } else if (iOrdinal3 == 1) {
                                i7 = com.google.android.libraries.navigation.internal.kn.a.f27673c;
                            } else if (iOrdinal3 != 2) {
                                i7 = com.google.android.libraries.navigation.internal.kn.a.f27675e;
                            } else {
                                i7 = com.google.android.libraries.navigation.internal.kn.a.f27674d;
                            }
                        } else {
                            i7 = com.google.android.libraries.navigation.internal.kn.a.f27675e;
                        }
                    } else {
                        i7 = com.google.android.libraries.navigation.internal.kn.a.f27678h;
                    }
                    com.google.android.libraries.navigation.internal.ir.e eVar = exVarF.f34610g;
                    int i8 = i7 - 1;
                    if (i7 == 0) {
                        throw null;
                    }
                    switch (i8) {
                        case 0:
                        case 7:
                            jArr = ex.f34609f;
                            break;
                        case 1:
                            jArr = ex.f34604a;
                            break;
                        case 2:
                            jArr = ex.f34605b;
                            break;
                        case 3:
                            jArr = ex.f34606c;
                            break;
                        case 4:
                        case 6:
                            jArr = ex.f34608e;
                            break;
                        case 5:
                            jArr = ex.f34607d;
                            break;
                        default:
                            jArr = ex.f34609f;
                            break;
                    }
                    ewVar = new ew(eVar, jArr, i7, dVar3.c());
                } else {
                    ewVar = new ew(dvVar.f34515p.f().f34610g, ex.f34609f, com.google.android.libraries.navigation.internal.kn.a.f27678h, dvVar.f34503d.c());
                }
                cd.a(ewVar, arrayList);
                if (l.v(dvVar.f34510k, dvVar.f34502c, dvVar.f34513n)) {
                    cd.a(dvVar.f34515p.b().a(dvVar.f34503d), arrayList);
                    ds dsVar3 = dvVar.f34515p;
                    com.google.android.libraries.navigation.internal.rp.g gVar = dvVar.f34510k;
                    dz dzVarD = dsVar3.d();
                    if (((com.google.android.libraries.navigation.internal.rp.i) gVar.f34679l).f34689a || dvVar.f34514o.O().f17368c) {
                        if (!dvVar.f34507h.i(com.google.android.libraries.navigation.internal.hi.y.aG, "").isEmpty()) {
                            cVarA = null;
                        } else if (dzVarD.f(dvVar.f34503d)) {
                            cVarA = dzVarD.a(dvVar.f34503d);
                        } else {
                            if (z7) {
                                dzVarD.d(dvVar.f34503d, dvVar, com.google.android.libraries.navigation.internal.sz.c.NOW, dvVar.f34510k);
                                dvVar.f34515p.e().a(dvVar.f34503d);
                                return Boolean.FALSE;
                            }
                            cVarA = dzVarD.a(dvVar.f34503d);
                            if (cVarA == null) {
                                dvVar.f34515p.h().i();
                            }
                        }
                    } else if (l.f34616a.contains(dvVar.f34503d.f34794c)) {
                        cVarA = null;
                    } else if (!dvVar.f34507h.i(com.google.android.libraries.navigation.internal.hi.y.aG, "").isEmpty()) {
                        cVarA = null;
                    } else if (dzVarD.f(dvVar.f34503d)) {
                        cVarA = dzVarD.a(dvVar.f34503d);
                    } else {
                        if (z7) {
                            dzVarD.d(dvVar.f34503d, dvVar, com.google.android.libraries.navigation.internal.sz.c.NOW, dvVar.f34510k);
                            dvVar.f34515p.e().a(dvVar.f34503d);
                            return Boolean.FALSE;
                        }
                        cVarA = dzVarD.a(dvVar.f34503d);
                        if (cVarA == null) {
                            dvVar.f34515p.h().i();
                        }
                    }
                    if (cVarA == null) {
                        cVarA = dvVar.f34515p.e().a(dvVar.f34503d);
                    }
                    if (cVarA == null) {
                        if (!z7) {
                            return Boolean.FALSE;
                        }
                        ds dsVar4 = dvVar.f34515p;
                        com.google.android.libraries.navigation.internal.rs.d dVar4 = dvVar.f34503d;
                        ci ciVar = (ci) dsVar4.a();
                        com.google.android.libraries.navigation.internal.rp.r rVarA = com.google.android.libraries.navigation.internal.rp.r.a(ciVar.f34414c);
                        int iOrdinal4 = dVar4.f34794c.ordinal();
                        if (iOrdinal4 == 0) {
                            cVarA2 = ciVar.f34413b.a(ciVar.f34412a, com.google.android.libraries.navigation.internal.ef.g.f23825f, rVarA);
                        } else if (iOrdinal4 == 1) {
                            cVarA2 = ciVar.f34413b.a(ciVar.f34412a, com.google.android.libraries.navigation.internal.ef.g.f23820a, rVarA);
                        } else if (iOrdinal4 != 3) {
                            cVarA2 = iOrdinal4 != 6 ? null : ciVar.f34413b.a(ciVar.f34412a, com.google.android.libraries.navigation.internal.ef.g.B, rVarA);
                        } else {
                            cVarA2 = ciVar.f34413b.a(ciVar.f34412a, com.google.android.libraries.navigation.internal.ef.g.f23821b, rVarA);
                        }
                        cd.a(cVarA2, arrayList);
                    }
                    cd.a(cVarA, arrayList);
                }
                if (!arrayList.isEmpty()) {
                    cfVar = arrayList.size() == 1 ? (c) arrayList.get(0) : new cf((c[]) arrayList.toArray(new c[arrayList.size()]));
                }
                dvVar.h(cfVar);
                return Boolean.TRUE;
            }
        }, this.f34501b);
    }

    final com.google.android.libraries.navigation.internal.ze.bh b() {
        return com.google.android.libraries.navigation.internal.ze.ax.i(new dr(this), this.f34521w);
    }

    final void c() {
        com.google.android.libraries.navigation.internal.ze.ax.m(b(), new dk(this), this.f34501b);
    }

    public final void d() {
        this.f34500a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.dg
            @Override // java.lang.Runnable
            public final void run() {
                dv dvVar = this.f34482a;
                dvVar.f34516q.m();
                l.n(dvVar.f34509j);
            }
        });
    }

    public final void e() {
        com.google.android.libraries.navigation.internal.ze.ax.m(b(), new dp(this), this.f34501b);
    }

    final void f() {
        com.google.android.libraries.navigation.internal.ze.ax.m(a(true), new dj(this), this.f34501b);
    }

    final void g() {
        this.f34503d.c();
        com.google.android.libraries.navigation.internal.ze.ax.m(a(false), new di(this), this.f34501b);
    }

    final void h(final c cVar) {
        this.f34521w.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.dh
            @Override // java.lang.Runnable
            public final void run() {
                this.f34483a.f34508i = cVar;
            }
        });
    }

    final boolean i(com.google.android.libraries.navigation.internal.rs.d dVar) {
        com.google.android.libraries.navigation.internal.bs.bs bsVar;
        com.google.android.libraries.navigation.internal.aco.df dfVar;
        com.google.android.libraries.navigation.internal.rs.d dVar2 = this.f34503d;
        com.google.android.libraries.navigation.internal.bs.bs bsVar2 = dVar2.f34795d;
        if (bsVar2 == null || (bsVar = dVar.f34795d) == null || (dfVar = bsVar2.f21073a) == com.google.android.libraries.navigation.internal.aco.df.SUCCESS || dfVar != bsVar.f21073a || !dVar2.equals(dVar) || !bsVar2.a().f21035c.equals(bsVar.a().f21035c)) {
            return true;
        }
        bsVar2.b();
        bsVar2.a();
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.dx
    public final void j() {
        this.f34501b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.dc
            @Override // java.lang.Runnable
            public final void run() {
                dv dvVar = this.f34477a;
                if (dvVar.f34518s != null) {
                    dvVar.f34518s = null;
                    dvVar.f();
                }
            }
        });
    }
}
