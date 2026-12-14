package com.google.android.libraries.navigation.internal.bs;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.abb.mv;
import com.google.android.libraries.navigation.internal.aco.cm;
import com.google.android.libraries.navigation.internal.aco.dc;
import com.google.android.libraries.navigation.internal.aco.df;
import com.google.android.libraries.navigation.internal.aco.dv;
import com.google.android.libraries.navigation.internal.aco.ea;
import com.google.android.libraries.navigation.internal.aco.ed;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.en;
import com.google.android.libraries.navigation.internal.aco.eo;
import com.google.android.libraries.navigation.internal.aco.et;
import com.google.android.libraries.navigation.internal.aco.eu;
import com.google.android.libraries.navigation.internal.aco.ev;
import com.google.android.libraries.navigation.internal.aco.fa;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.fn;
import com.google.android.libraries.navigation.internal.aco.ft;
import com.google.android.libraries.navigation.internal.aco.fw;
import com.google.android.libraries.navigation.internal.aco.gs;
import com.google.android.libraries.navigation.internal.aco.gt;
import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.ht;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.iv;
import com.google.android.libraries.navigation.internal.aco.iw;
import com.google.android.libraries.navigation.internal.aco.ix;
import com.google.android.libraries.navigation.internal.aco.jc;
import com.google.android.libraries.navigation.internal.aco.jd;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.aco.jg;
import com.google.android.libraries.navigation.internal.aco.ji;
import com.google.android.libraries.navigation.internal.aco.jk;
import com.google.android.libraries.navigation.internal.aco.jm;
import com.google.android.libraries.navigation.internal.aco.kd;
import com.google.android.libraries.navigation.internal.aco.kg;
import com.google.android.libraries.navigation.internal.aco.ko;
import com.google.android.libraries.navigation.internal.aco.ks;
import com.google.android.libraries.navigation.internal.aef.he;
import com.google.android.libraries.navigation.internal.aef.hi;
import com.google.android.libraries.navigation.internal.aef.hk;
import com.google.android.libraries.navigation.internal.aef.hl;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.hs;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.hz;
import com.google.android.libraries.navigation.internal.aef.ii;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lc;
import com.google.android.libraries.navigation.internal.yc.ll;
import com.google.android.libraries.navigation.internal.yc.lr;
import j$.time.Duration;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class bd {
    private static final fu X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f20973a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bs.bd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicLong f20974b;
    public boolean A;
    public int B;
    public volatile je C;
    public final double[] D;
    final double[] E;
    public final ab F;
    public er G;
    public int H;
    public final int I;
    public final int J;
    public final String K;
    public final int L;
    public final com.google.android.libraries.navigation.internal.aco.bm.a M;
    public final hv N;
    public final bc O;
    public final boolean P;
    public com.google.android.libraries.navigation.internal.adh.x S;
    public int T;
    public final List U;
    public final com.google.android.libraries.navigation.internal.adh.x V;
    public final long W;
    private final long Y;
    private volatile hi aa;
    private final int ab;
    private final int ac;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ij f20975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final cb f20977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public er f20978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f20979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acv.al f20980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f20981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bn[] f20982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ak f20983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.bj f20984l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f20985m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public er f20986n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final er f20987o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f20988p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile al f20989q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile al f20990r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile ig f20991s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile mv f20992t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a f20993u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile bi f20994v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile String f20995w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f20996x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f20997y;
    private ca Z = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f20998z = "";
    public final bb Q = new bb();
    public ig.a R = ig.a.DELAY_NODATA;

    static {
        new com.google.android.libraries.navigation.internal.yc.ba(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.bs.az
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return Integer.valueOf(((bp) obj).f21062b);
            }
        }, lc.f40119a);
        X = fu.r(com.google.android.libraries.navigation.internal.acv.al.DRIVE, com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER, com.google.android.libraries.navigation.internal.acv.al.TAXI, com.google.android.libraries.navigation.internal.acv.al.TAXICAB);
        f20974b = new AtomicLong(1L);
    }

    public bd(ba baVar) {
        com.google.android.libraries.navigation.internal.acv.al alVar;
        ig.a aVarB;
        cb cbVar = baVar.f20939a;
        com.google.android.libraries.navigation.internal.ya.ar.q(cbVar);
        this.f20977e = cbVar;
        this.W = f20974b.incrementAndGet();
        this.f20978f = baVar.f20940b;
        this.f20994v = baVar.f20941c;
        this.f20995w = baVar.f20942d;
        this.f20980h = baVar.f20943e;
        this.f20979g = baVar.H;
        this.Y = baVar.I;
        this.ac = baVar.K;
        bn[] bnVarArr = baVar.f20946h;
        this.f20982j = bnVarArr == null ? new bn[0] : bnVarArr;
        com.google.android.libraries.geo.mapcore.api.model.ak akVar = baVar.f20947i;
        if (akVar == null || akVar.e() == 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) f20973a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('M')).p("Empty polyline in route.");
            this.f20983k = com.google.android.libraries.geo.mapcore.api.model.ak.l(er.q(new com.google.android.libraries.geo.mapcore.api.model.z(0, 0)));
        } else {
            this.f20983k = akVar;
        }
        this.f20985m = baVar.f20948j;
        this.f20988p = baVar.f20949k;
        this.H = baVar.f20950l;
        this.F = baVar.f20951m;
        this.ab = baVar.f20952n;
        this.I = baVar.f20954p;
        this.J = baVar.f20955q;
        this.K = baVar.f20956r;
        this.L = baVar.f20957s;
        this.f20981i = baVar.f20962x;
        this.M = baVar.f20963y;
        this.N = baVar.f20964z;
        List list = baVar.C;
        com.google.android.libraries.navigation.internal.ya.ar.q(list);
        this.U = list;
        ij ijVar = baVar.D;
        ac.n(ijVar);
        this.f20975c = ijVar;
        bc bcVar = baVar.A;
        if (bcVar == null) {
            int iA = ii.a(ijVar.f17221e);
            bcVar = (iA == 0 ? ii.f17212a : iA) == ii.f17214c ? bc.OFFLINE : bc.ONLINE;
        }
        this.O = bcVar;
        this.f20976d = baVar.F;
        this.V = baVar.J;
        this.C = baVar.f20960v;
        this.aa = baVar.f20961w;
        this.f20993u = baVar.f20959u;
        kg kgVar = cbVar.f21096a;
        if ((kgVar.f14341b & 2097152) != 0) {
            this.S = kgVar.f14359t;
        } else {
            this.S = null;
        }
        this.f20992t = null;
        er erVar = baVar.f20944f;
        com.google.android.libraries.navigation.internal.ya.ar.q(erVar);
        this.f20986n = erVar;
        cj.a(erVar.size());
        er erVar2 = baVar.f20945g;
        com.google.android.libraries.navigation.internal.ya.ar.q(erVar2);
        this.f20987o = erVar2;
        em emVar = new em();
        boolean z6 = true;
        if (cbVar.b() > 0) {
            com.google.android.libraries.navigation.internal.ya.ar.k(cbVar.b() == this.f20986n.size() + (-1));
            for (as asVar : cbVar.f21097b) {
                if ((asVar.d().f14137b & 256) != 0) {
                    cm cmVar = asVar.d().f14144i;
                    aVarB = ig.a.b((cmVar == null ? cm.f13573a : cmVar).f13577d);
                    if (aVarB == null) {
                        aVarB = ig.a.DELAY_NODATA;
                    }
                } else {
                    aVarB = ig.a.DELAY_NODATA;
                }
                emVar.h(aVarB);
            }
        } else {
            for (int i7 = 0; i7 < this.f20986n.size() - 1; i7++) {
                emVar.h(ig.a.DELAY_NODATA);
            }
        }
        this.G = emVar.g();
        double[] dArr = new double[this.f20983k.e()];
        this.D = dArr;
        double[] dArr2 = new double[this.f20983k.e()];
        this.E = dArr2;
        this.f20984l = new com.google.android.libraries.navigation.internal.ps.bj(this.f20983k);
        com.google.android.libraries.geo.mapcore.api.model.ak akVar2 = this.f20983k;
        if (akVar2.e() != 0) {
            double dC = 0.0d;
            dArr[0] = 0.0d;
            dArr2[0] = 0.0d;
            double d7 = 0.0d;
            for (int i8 = 1; i8 < dArr.length; i8++) {
                int i9 = i8 - 1;
                dC += (double) akVar2.c(i9);
                d7 += (double) akVar2.d(i9);
                dArr[i8] = dC;
                dArr2[i8] = d7;
            }
        }
        bn[] bnVarArr2 = this.f20982j;
        for (int i10 = 1; i10 < bnVarArr2.length; i10++) {
            bn bnVar = bnVarArr2[i10 - 1];
            bn bnVar2 = bnVarArr2[i10];
            bnVar.M = bnVar2;
            bnVar2.N = bnVar;
        }
        if (this.f20980h == com.google.android.libraries.navigation.internal.acv.al.TRANSIT) {
            if (this.H == 0) {
                this.H = (int) Math.round(a(this.f20983k.e() - 1));
            }
            for (bn bnVar3 : this.f20982j) {
                if (this.f20980h == com.google.android.libraries.navigation.internal.acv.al.TRANSIT && bnVar3.f21044l == 0) {
                    double dA = a(bnVar3.f21043k);
                    bn bnVar4 = bnVar3.N;
                    bnVar3.f21044l = (int) Math.round(bnVar4 != null ? dA - a(bnVar4.f21043k) : dA);
                }
            }
        }
        boolean zH = da.c(this.f20986n).h(new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.bs.aw
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                com.google.android.libraries.navigation.internal.ye.j jVar = bd.f20973a;
                return ((cg) obj).a() > 0;
            }
        });
        bn[] bnVarArr3 = this.f20982j;
        int i11 = bw.f21083a;
        if (bnVarArr3.length != 0) {
            int i12 = 0;
            while (true) {
                if (i12 >= bnVarArr3.length) {
                    if (this.Y > 0 || zH) {
                        break;
                    } else {
                        break;
                    }
                } else {
                    bn bnVar5 = bnVarArr3[i12];
                    if (bnVar5 != null && !bnVar5.A.isEmpty()) {
                        i12++;
                    }
                }
                z6 = false;
                break;
            }
        }
        z6 = false;
        break;
        this.P = z6;
        O(X.contains(this.f20980h) ? baVar.f20958t : null, 0);
        hp hpVar = this.f20975c.f17219c;
        N((hpVar == null ? hp.f17126a : hpVar).f17131e, baVar.F, baVar.f20939a.h(), p(this.f20975c), baVar.G);
        if (this.f20982j.length != 0 || (alVar = this.f20980h) == com.google.android.libraries.navigation.internal.acv.al.TAXI || alVar == com.google.android.libraries.navigation.internal.acv.al.FLY || alVar == com.google.android.libraries.navigation.internal.acv.al.DRIVE) {
            return;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.FULL)).F(78)).x("%s routes must have >=1 steps (trip=%s)", this.f20980h.name(), this.f20977e.i());
    }

    public static dv H(ej ejVar, int i7) {
        int i8;
        dv dvVar = (dv) ej.f13728a.r(ejVar);
        com.google.android.libraries.navigation.internal.bq.e eVar = com.google.android.libraries.navigation.internal.bq.e.SELECTED_WITH_TRAFFIC;
        int i9 = ejVar.f13731c;
        if (i9 == 0) {
            i8 = com.google.android.libraries.navigation.internal.aco.em.f13775j;
        } else if (i9 == 18) {
            i8 = com.google.android.libraries.navigation.internal.aco.em.f13766a;
        } else if (i9 == 25) {
            i8 = com.google.android.libraries.navigation.internal.aco.em.f13769d;
        } else if (i9 == 22) {
            i8 = com.google.android.libraries.navigation.internal.aco.em.f13767b;
        } else if (i9 != 23) {
            switch (i9) {
                case 27:
                    i8 = com.google.android.libraries.navigation.internal.aco.em.f13770e;
                    break;
                case 28:
                    i8 = com.google.android.libraries.navigation.internal.aco.em.f13771f;
                    break;
                case 29:
                    i8 = com.google.android.libraries.navigation.internal.aco.em.f13772g;
                    break;
                case 30:
                    i8 = com.google.android.libraries.navigation.internal.aco.em.f13773h;
                    break;
                case 31:
                    i8 = com.google.android.libraries.navigation.internal.aco.em.f13774i;
                    break;
                default:
                    i8 = 0;
                    break;
            }
        } else {
            i8 = com.google.android.libraries.navigation.internal.aco.em.f13768c;
        }
        if (i8 == 0) {
            throw null;
        }
        int i10 = i8 - 1;
        if (i10 == 0) {
            eo eoVar = i9 == 18 ? (eo) ejVar.f13732d : eo.f13777a;
            en enVar = (en) eo.f13777a.r(eoVar);
            int i11 = eoVar.f13780c + i7;
            if (!enVar.f15117b.G()) {
                enVar.x();
            }
            eo eoVar2 = (eo) enVar.f15117b;
            eoVar2.f13779b |= 1;
            eoVar2.f13780c = i11;
            if (!dvVar.f15117b.G()) {
                dvVar.x();
            }
            ej ejVar2 = (ej) dvVar.f15117b;
            eo eoVar3 = (eo) enVar.v();
            eoVar3.getClass();
            ejVar2.f13732d = eoVar3;
            ejVar2.f13731c = 18;
        } else if (i10 == 1) {
            ff ffVar = i9 == 22 ? (ff) ejVar.f13732d : ff.f13822a;
            et etVar = (et) ff.f13822a.r(ffVar);
            if ((ffVar.f13824b & 256) != 0) {
                ev evVar = ffVar.f13831i;
                if (evVar == null) {
                    evVar = ev.f13791a;
                }
                ev evVarAc = ac(evVar, i7);
                if (!etVar.f15117b.G()) {
                    etVar.x();
                }
                ff ffVar2 = (ff) etVar.f15117b;
                evVarAc.getClass();
                ffVar2.f13831i = evVarAc;
                ffVar2.f13824b |= 256;
            }
            fe feVar = ffVar.f13833k;
            if ((feVar == null ? fe.f13816a : feVar).f13819c == 4) {
                if (feVar == null) {
                    feVar = fe.f13816a;
                }
                com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) feVar.H(5);
                bbVar.z(feVar);
                fa faVar = (fa) bbVar;
                fe feVar2 = ffVar.f13833k;
                if (feVar2 == null) {
                    feVar2 = fe.f13816a;
                }
                ev evVarAc2 = ac(feVar2.f13819c == 4 ? (ev) feVar2.f13820d : ev.f13791a, i7);
                if (!faVar.f15117b.G()) {
                    faVar.x();
                }
                fe feVar3 = (fe) faVar.f15117b;
                evVarAc2.getClass();
                feVar3.f13820d = evVarAc2;
                feVar3.f13819c = 4;
                if (!etVar.f15117b.G()) {
                    etVar.x();
                }
                ff ffVar3 = (ff) etVar.f15117b;
                fe feVar4 = (fe) faVar.v();
                feVar4.getClass();
                ffVar3.f13833k = feVar4;
                ffVar3.f13824b |= 512;
            }
            if (!dvVar.f15117b.G()) {
                dvVar.x();
            }
            ej ejVar3 = (ej) dvVar.f15117b;
            ff ffVar4 = (ff) etVar.v();
            ffVar4.getClass();
            ejVar3.f13732d = ffVar4;
            ejVar3.f13731c = 22;
        } else if (i10 == 7) {
            ed edVar = i9 == 30 ? (ed) ejVar.f13732d : ed.f13711a;
            ea eaVar = (ea) ed.f13711a.r(edVar);
            if ((edVar.f13713b & 1) != 0) {
                com.google.android.libraries.navigation.internal.aco.bm bmVar = edVar.f13714c;
                if (bmVar == null) {
                    bmVar = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
                }
                com.google.android.libraries.navigation.internal.aco.bk bkVar = (com.google.android.libraries.navigation.internal.aco.bk) com.google.android.libraries.navigation.internal.aco.bm.f13465a.r(bmVar);
                int i12 = bmVar.f13468c + i7;
                if (!bkVar.f15117b.G()) {
                    bkVar.x();
                }
                com.google.android.libraries.navigation.internal.aco.bm bmVar2 = (com.google.android.libraries.navigation.internal.aco.bm) bkVar.f15117b;
                bmVar2.f13467b |= 1;
                bmVar2.f13468c = i12;
                if (!eaVar.f15117b.G()) {
                    eaVar.x();
                }
                ed edVar2 = (ed) eaVar.f15117b;
                com.google.android.libraries.navigation.internal.aco.bm bmVar3 = (com.google.android.libraries.navigation.internal.aco.bm) bkVar.v();
                bmVar3.getClass();
                edVar2.f13714c = bmVar3;
                edVar2.f13713b |= 1;
            }
            if (!dvVar.f15117b.G()) {
                dvVar.x();
            }
            ej ejVar4 = (ej) dvVar.f15117b;
            ed edVar3 = (ed) eaVar.v();
            edVar3.getClass();
            ejVar4.f13732d = edVar3;
            ejVar4.f13731c = 30;
        }
        return dvVar;
    }

    public static je J(je jeVar, int i7) {
        ix ixVar = jeVar.f14251j;
        if (((ixVar == null ? ix.f14207a : ixVar).f14209b & 1) == 0) {
            return jeVar;
        }
        if (ixVar == null) {
            ixVar = ix.f14207a;
        }
        jd jdVar = ixVar.f14210c;
        if (jdVar == null) {
            jdVar = jd.f14236a;
        }
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) jeVar.H(5);
        bbVar.z(jeVar);
        iv ivVar = (iv) bbVar;
        ix ixVar2 = jeVar.f14251j;
        if (ixVar2 == null) {
            ixVar2 = ix.f14207a;
        }
        com.google.android.libraries.navigation.internal.adh.bb bbVar2 = (com.google.android.libraries.navigation.internal.adh.bb) ixVar2.H(5);
        bbVar2.z(ixVar2);
        iw iwVar = (iw) bbVar2;
        com.google.android.libraries.navigation.internal.adh.bb bbVar3 = (com.google.android.libraries.navigation.internal.adh.bb) jdVar.H(5);
        bbVar3.z(jdVar);
        jc jcVar = (jc) bbVar3;
        int i8 = jdVar.f14239c + i7;
        if (!jcVar.f15117b.G()) {
            jcVar.x();
        }
        jd jdVar2 = (jd) jcVar.f15117b;
        jdVar2.f14238b |= 1;
        jdVar2.f14239c = i8;
        if (!iwVar.f15117b.G()) {
            iwVar.x();
        }
        ix ixVar3 = (ix) iwVar.f15117b;
        jd jdVar3 = (jd) jcVar.v();
        jdVar3.getClass();
        ixVar3.f14210c = jdVar3;
        ixVar3.f14209b |= 1;
        if (!ivVar.f15117b.G()) {
            ivVar.x();
        }
        je jeVar2 = (je) ivVar.f15117b;
        ix ixVar4 = (ix) iwVar.v();
        ixVar4.getClass();
        jeVar2.f14251j = ixVar4;
        jeVar2.f14243b |= 64;
        return (je) ivVar.v();
    }

    /* JADX WARN: Code duplicated, block: B:213:0x047d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static ba ab(ac acVar, long j7, long j8, int i7, Context context, int i8, er erVar, er erVar2, boolean z6, hv hvVar) {
        er erVarO;
        int i9;
        String str;
        ba baVar;
        cb cbVar;
        int length;
        bp bpVar;
        bp bpVar2;
        je jeVar;
        jm jmVar;
        ej ejVar;
        com.google.android.libraries.navigation.internal.acv.al alVarB;
        cb cbVar2;
        as asVar;
        int i10;
        ba baVar2;
        String quantityString;
        String str2;
        com.google.android.libraries.navigation.internal.acv.al alVar = null;
        if (acVar == null) {
            return null;
        }
        cb cbVarE = acVar.e(i7);
        com.google.android.libraries.navigation.internal.acv.al alVarB2 = com.google.android.libraries.navigation.internal.acv.al.b(cbVarE.f().f14138c);
        if (alVarB2 == null) {
            alVarB2 = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
        }
        if (alVarB2 != com.google.android.libraries.navigation.internal.acv.al.BIKESHARING ? !cbVarE.j() : !(cbVarE.j() && v.a(cbVarE).f21206d)) {
            return null;
        }
        com.google.android.libraries.navigation.internal.acv.al alVarB3 = com.google.android.libraries.navigation.internal.acv.al.b(cbVarE.f().f14138c);
        if (alVarB3 == null) {
            alVarB3 = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
        }
        int iB = acVar.l() ? acVar.b() : acVar.a();
        int i11 = 0;
        if (iB < 0 || iB >= acVar.c()) {
            iB = 0;
        }
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) hvVar.H(5);
        bbVar.z(hvVar);
        hs hsVar = (hs) bbVar;
        com.google.android.libraries.navigation.internal.adh.bi biVar = hsVar.f15117b;
        com.google.android.libraries.navigation.internal.acv.n nVar = ((hv) biVar).f17164t;
        if (nVar == null) {
            nVar = com.google.android.libraries.navigation.internal.acv.n.f14844a;
        }
        if ((nVar.f14846b & 1) != 0) {
            com.google.android.libraries.navigation.internal.acv.n nVar2 = ((hv) biVar).f17164t;
            if (nVar2 == null) {
                nVar2 = com.google.android.libraries.navigation.internal.acv.n.f14844a;
            }
            com.google.android.libraries.navigation.internal.acv.i iVar = (com.google.android.libraries.navigation.internal.acv.i) com.google.android.libraries.navigation.internal.acv.n.f14844a.r(nVar2);
            if (!iVar.f15117b.G()) {
                iVar.x();
            }
            com.google.android.libraries.navigation.internal.acv.n nVar3 = (com.google.android.libraries.navigation.internal.acv.n) iVar.f15117b;
            nVar3.f14848d = null;
            nVar3.f14846b &= -2;
            hl hlVar = acVar.j().f17129c;
            if (hlVar == null) {
                hlVar = hl.f17090a;
            }
            iVar.c(da.c(hlVar.f17104n).b(new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.bs.ax
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    return (((hk) obj).f17088b & 1) != 0;
                }
            }).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.bs.ay
                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj) {
                    com.google.android.libraries.navigation.internal.ye.j jVar = bd.f20973a;
                    com.google.android.libraries.navigation.internal.acv.j jVar2 = (com.google.android.libraries.navigation.internal.acv.j) com.google.android.libraries.navigation.internal.acv.k.f14836a.q();
                    com.google.android.libraries.navigation.internal.acr.h hVar = ((hk) obj).f17089c;
                    if (hVar == null) {
                        hVar = com.google.android.libraries.navigation.internal.acr.h.f14613a;
                    }
                    if (!jVar2.f15117b.G()) {
                        jVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.acv.k kVar = (com.google.android.libraries.navigation.internal.acv.k) jVar2.f15117b;
                    hVar.getClass();
                    kVar.f14839c = hVar;
                    kVar.f14838b |= 2;
                    return (com.google.android.libraries.navigation.internal.acv.k) jVar2.v();
                }
            }));
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar2 = (hv) hsVar.f15117b;
            com.google.android.libraries.navigation.internal.acv.n nVar4 = (com.google.android.libraries.navigation.internal.acv.n) iVar.v();
            nVar4.getClass();
            hvVar2.f17164t = nVar4;
            hvVar2.f17147c |= 2048;
        }
        ba baVar3 = new ba(cbVarE);
        if (acVar.f20880b.f17101k.size() != 1) {
            int i12 = er.f39868d;
            erVarO = lr.f40142a;
            break;
        }
        com.google.android.libraries.navigation.internal.aco.bb bbVar2 = (com.google.android.libraries.navigation.internal.aco.bb) acVar.f20880b.f17101k.get(0);
        int i13 = 0;
        while (true) {
            if (i13 >= bbVar2.f13425b.size()) {
                int i14 = er.f39868d;
                erVarO = lr.f40142a;
                break;
            }
            com.google.android.libraries.navigation.internal.aco.ba baVar4 = (com.google.android.libraries.navigation.internal.aco.ba) bbVar2.f13425b.get(i13);
            if (baVar4.f13419b == 1 && ((Integer) baVar4.f13420c).intValue() == i7) {
                erVarO = er.o(baVar4.f13421d);
                break;
            }
            i13++;
        }
        baVar3.f20940b = erVarO;
        baVar3.H = j7;
        baVar3.I = j8;
        baVar3.f20943e = alVarB3;
        baVar3.K = i8;
        baVar3.f20962x = z6;
        baVar3.f20964z = (hv) hsVar.v();
        boolean z7 = i7 == iB;
        baVar3.D = acVar.f20879a;
        baVar3.E = acVar.f20881c;
        baVar3.F = i7;
        baVar3.G = z7;
        hl hlVar2 = acVar.f20880b;
        baVar3.B = (hlVar2.f17092b & 4096) != 0 ? com.google.android.libraries.navigation.internal.adh.x.t(hlVar2.f17102l.B()) : null;
        com.google.android.libraries.geo.mapcore.api.model.ak akVarF = acVar.f(cbVarE);
        if (akVarF == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f20973a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('K')).p("Trip had no compact polyline.");
        } else {
            baVar3.f20948j = (cbVarE.j() && cbVarE.a() < acVar.f20880b.f17099i.size()) ? ((he) acVar.f20880b.f17099i.get(cbVarE.a())).f17081e : 0;
        }
        if (akVarF == null || akVarF.e() == 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.SMALL)).F(71)).p("Bad polyline in route builder.");
            return null;
        }
        if (akVarF.e() == 1) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.SMALL)).F(74)).p("Single vertex polyline in route builder.");
        }
        baVar3.f20947i = akVarF;
        id idVarD = cbVarE.b() > 1 ? cbVarE.c(0).d() : cbVarE.f();
        com.google.android.libraries.navigation.internal.zp.d dVar = idVarD.f14141f;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        int i15 = dVar.f42553c;
        cm cmVar = idVarD.f14144i;
        if (cmVar == null) {
            cmVar = cm.f13573a;
        }
        int i16 = cmVar.f13575b;
        if ((i16 & 1) != 0) {
            com.google.android.libraries.navigation.internal.zp.d dVar2 = cmVar.f13576c;
            if (dVar2 == null) {
                dVar2 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
            }
            i9 = dVar2.f42553c;
        } else {
            i9 = i15;
        }
        baVar3.f20952n = i9;
        baVar3.f20953o = i9 - i15;
        com.google.android.libraries.navigation.internal.aco.cb cbVar3 = cmVar.f13579f;
        baVar3.f20954p = (cbVar3 == null ? com.google.android.libraries.navigation.internal.aco.cb.f13533a : cbVar3).f13535b;
        baVar3.f20955q = (cbVar3 == null ? com.google.android.libraries.navigation.internal.aco.cb.f13533a : cbVar3).f13536c;
        if (cbVar3 == null) {
            cbVar3 = com.google.android.libraries.navigation.internal.aco.cb.f13533a;
        }
        baVar3.f20956r = cbVar3.f13537d;
        com.google.android.libraries.navigation.internal.zp.d dVar3 = cmVar.f13580g;
        if (dVar3 == null) {
            dVar3 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        baVar3.f20957s = dVar3.f42553c;
        baVar3.f20941c = cbVarE.f21098c;
        kg kgVar = cbVarE.f21096a;
        baVar3.f20942d = (kgVar.f14341b & 524288) != 0 ? kgVar.f14358s : null;
        if ((i16 & 64) != 0) {
            baVar3.J = cmVar.f13581h;
        }
        String str3 = "";
        if (alVarB3 == com.google.android.libraries.navigation.internal.acv.al.TRANSIT) {
            as asVarC = cbVarE.c(0);
            cg cgVar = (cg) erVar.get(1);
            Resources resources = context.getResources();
            fw fwVarE = cbVarE.e();
            at atVarA = at.a();
            int iA = asVarC.a();
            jm jmVar2 = null;
            while (i11 < iA) {
                bp bpVarB = asVarC.b(i11);
                String str4 = str3;
                id idVarG = bpVarB.g();
                int i17 = iA;
                com.google.android.libraries.navigation.internal.acv.al alVar2 = com.google.android.libraries.navigation.internal.acv.al.WALK;
                if ((idVarG.f14137b & 1) != 0) {
                    alVarB = com.google.android.libraries.navigation.internal.acv.al.b(idVarG.f14138c);
                    if (alVarB == null) {
                        alVarB = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
                    }
                } else {
                    alVarB = alVar2;
                }
                int iA2 = bpVarB.a();
                if (alVarB != alVar) {
                    atVarA.f20937d = null;
                    atVarA.c();
                }
                if (alVarB == com.google.android.libraries.navigation.internal.acv.al.DRIVE || alVarB == com.google.android.libraries.navigation.internal.acv.al.TAXI || alVarB == com.google.android.libraries.navigation.internal.acv.al.BICYCLE || alVarB == com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) {
                    cbVar2 = cbVarE;
                    asVar = asVarC;
                    i10 = i11;
                    baVar2 = baVar3;
                    au.f(bpVarB, atVarA, akVarF, cgVar, fwVarE);
                } else {
                    if (alVarB == alVar2) {
                        int i18 = 0;
                        while (i18 < iA2) {
                            int i19 = atVarA.f20936c;
                            bn bnVarB = bpVarB.b(i18, i19, atVarA.f20934a.size());
                            cb cbVar4 = cbVarE;
                            atVarA.f20936c = i19 + bnVarB.A.size();
                            String string = bnVarB.f21048p.toString();
                            if (jmVar2 != null && !atVarA.f20934a.isEmpty()) {
                                List list = atVarA.f20934a;
                                list.add(au.a(list.size(), atVarA.b(), jmVar2, bnVarB, akVarF, resources));
                            }
                            if (iA2 == 1 && com.google.android.libraries.navigation.internal.ya.aq.c(string) && (idVarG.f14137b & 2) != 0) {
                                string = idVarG.f14139d;
                            }
                            com.google.android.libraries.navigation.internal.ya.ao aoVarB = au.b(akVarF, bnVarB.f21043k);
                            bm bmVarA = bnVarB.a();
                            bmVarA.f21013g = atVarA.f20934a.size();
                            bmVarA.f21012f = akVarF.j(bnVarB.f21043k);
                            bmVarA.f21015i = string;
                            bmVarA.f21021o = ((Float) aoVarB.f39444a).floatValue();
                            bmVarA.f21022p = ((Float) aoVarB.f39445b).floatValue();
                            au.d(bmVarA, atVarA.f20937d);
                            atVarA.f20934a.add(new bn(bmVarA));
                            atVarA.f20937d = bnVarB.f21033a;
                            i18++;
                            cbVarE = cbVar4;
                            baVar3 = baVar3;
                            asVarC = asVarC;
                            jmVar2 = null;
                        }
                        cbVar2 = cbVarE;
                        asVar = asVarC;
                        baVar2 = baVar3;
                    } else {
                        cbVar2 = cbVarE;
                        asVar = asVarC;
                        baVar2 = baVar3;
                        if (alVarB != com.google.android.libraries.navigation.internal.acv.al.TRANSIT) {
                            i10 = i11;
                            alVarB.name();
                        } else if (iA2 > 0 && bpVarB.j()) {
                            int i20 = atVarA.f20936c;
                            bn bnVarB2 = bpVarB.b(0, i20, atVarA.f20934a.size());
                            atVarA.f20936c = i20 + bnVarB2.A.size();
                            if (jmVar2 == null) {
                                jmVar2 = null;
                            } else if (!atVarA.f20934a.isEmpty()) {
                                List list2 = atVarA.f20934a;
                                list2.add(au.a(list2.size(), atVarA.b(), jmVar2, bnVarB2, akVarF, resources));
                            }
                            jm jmVarH = bpVarB.h();
                            ji jiVar = jmVarH.f14274c;
                            if (jiVar == null) {
                                jiVar = ji.f14259a;
                            }
                            String str5 = jiVar.f14262c;
                            String str6 = idVarG.f14139d;
                            jm jmVarH2 = bpVarB.h();
                            String strC = au.c(bpVarB.f().f14116b);
                            if (strC != null) {
                                i10 = i11;
                            } else {
                                if (jmVarH2.f14279h.size() == 0) {
                                    i10 = i11;
                                    ((com.google.android.libraries.navigation.internal.ye.h) au.f20938a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('>')).p("Could not compute the route name. No block transfer legs.");
                                } else {
                                    i10 = i11;
                                    jg jgVar = ((com.google.android.libraries.navigation.internal.aco.t) jmVarH2.f14279h.get(0)).f14531b;
                                    if (jgVar == null) {
                                        jgVar = jg.f14255a;
                                    }
                                    strC = au.c(jgVar.f14257b);
                                    if (strC == null) {
                                        ((com.google.android.libraries.navigation.internal.ye.h) au.f20938a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('=')).p("Could not find a route name in the renderable components.");
                                    }
                                }
                                strC = str4;
                            }
                            String strC2 = com.google.android.libraries.navigation.internal.bu.s.c(bpVarB.f().f14116b);
                            if (strC2 == null) {
                                jm jmVarH3 = bpVarB.h();
                                if (jmVarH3.f14279h.size() == 0) {
                                    strC2 = null;
                                } else {
                                    jg jgVar2 = ((com.google.android.libraries.navigation.internal.aco.t) jmVarH3.f14279h.get(0)).f14531b;
                                    if (jgVar2 == null) {
                                        jgVar2 = jg.f14255a;
                                    }
                                    strC2 = com.google.android.libraries.navigation.internal.bu.s.c(jgVar2.f14257b);
                                }
                            }
                            if ((idVarG.f14137b & 32) != 0) {
                                jk jkVar = idVarG.f14142g;
                                if (jkVar == null) {
                                    jkVar = jk.f14266a;
                                }
                                int i21 = jkVar.f14268b;
                                quantityString = resources.getQuantityString(com.google.android.libraries.navigation.internal.qa.d.f33212b, i21, Integer.valueOf(i21));
                            } else {
                                quantityString = null;
                            }
                            dc dcVar = jmVarH.f14277f;
                            if (dcVar == null) {
                                dcVar = dc.f13613a;
                            }
                            if (dcVar == null) {
                                str2 = str4;
                            } else {
                                int i22 = dcVar.f13615b;
                                if ((i22 & 2) != 0) {
                                    str2 = dcVar.f13617d;
                                } else if ((i22 & 1) != 0) {
                                    str2 = dcVar.f13616c;
                                } else {
                                    str2 = str4;
                                }
                            }
                            String string2 = jmVar2 == null ? resources.getString(com.google.android.libraries.navigation.internal.qa.e.f33232t, com.google.android.libraries.navigation.internal.bu.t.a(resources, strC, str2, str6), str5) : resources.getString(com.google.android.libraries.navigation.internal.qa.e.f33234v, com.google.android.libraries.navigation.internal.bu.t.a(resources, strC, str2, str6), str5);
                            if (string2 != null) {
                                com.google.android.libraries.navigation.internal.ya.ao aoVarB2 = au.b(akVarF, bnVarB2.f21043k);
                                bm bmVarA2 = bnVarB2.a();
                                bmVarA2.f21013g = atVarA.f20934a.size();
                                bmVarA2.f21015i = string2;
                                bmVarA2.f21012f = akVarF.j(bnVarB2.f21043k);
                                bmVarA2.f21014h = bnVarB2.f21043k;
                                bmVarA2.A = strC2;
                                bmVarA2.B = quantityString;
                                bmVarA2.f21021o = ((Float) aoVarB2.f39444a).floatValue();
                                bmVarA2.f21022p = ((Float) aoVarB2.f39445b).floatValue();
                                bmVarA2.f21007a = com.google.android.libraries.navigation.internal.zp.l.DEPART;
                                if (atVarA.f20934a.isEmpty()) {
                                    br brVar = new br();
                                    brVar.f21064a = df.PREPARE;
                                    brVar.b();
                                    bmVarA2.f21025s = er.q(new bs(brVar));
                                }
                                atVarA.f20934a.add(new bn(bmVarA2));
                            }
                            jmVar2 = jmVarH;
                        }
                    }
                    i10 = i11;
                }
                i11 = i10 + 1;
                str3 = str4;
                iA = i17;
                alVar = alVarB;
                cbVarE = cbVar2;
                baVar3 = baVar2;
                asVarC = asVar;
            }
            cb cbVar5 = cbVarE;
            as asVar2 = asVarC;
            str = str3;
            ba baVar5 = baVar3;
            if (jmVar2 == null) {
                jmVar = null;
            } else if (atVarA.f20934a.isEmpty()) {
                jmVar = jmVar2;
            } else {
                List list3 = atVarA.f20934a;
                list3.add(au.a(list3.size(), atVarA.b(), jmVar2, null, akVarF, resources));
                jmVar = null;
            }
            String strT = cgVar.T();
            if (jmVar != null) {
                ji jiVar2 = jmVar.f14275d;
                if (jiVar2 == null) {
                    jiVar2 = ji.f14259a;
                }
                strT = jiVar2.f14262c;
            }
            int iE = akVarF.e() - 1;
            com.google.android.libraries.navigation.internal.ya.ao aoVarB3 = au.b(akVarF, iE);
            bm bmVar = new bm();
            bmVar.f21012f = akVarF.i();
            bmVar.f21007a = com.google.android.libraries.navigation.internal.zp.l.DESTINATION;
            bmVar.f21008b = hq.SIDE_UNSPECIFIED;
            bmVar.f21009c = com.google.android.libraries.navigation.internal.aco.hs.TURN_UNKNOWN;
            bmVar.f21014h = iE;
            bmVar.f21021o = ((Float) aoVarB3.f39444a).floatValue();
            bmVar.f21022p = ((Float) aoVarB3.f39445b).floatValue();
            bmVar.f21015i = strT;
            bmVar.f21013g = atVarA.f20934a.size();
            int iA3 = asVar2.a();
            if (iA3 > 0) {
                bp bpVarB2 = asVar2.b(iA3 - 1);
                ejVar = null;
                for (int iA4 = bpVarB2.a() - 1; iA4 >= 0; iA4--) {
                    ht htVarE = bpVarB2.e(iA4);
                    int i23 = bw.f21083a;
                    id idVar = htVarE.f14086d;
                    if (idVar == null) {
                        idVar = id.f14135a;
                    }
                    Iterator it = idVar.f14143h.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            ejVar = null;
                            break;
                        }
                        ej ejVar2 = (ej) it.next();
                        fn fnVarB = fn.b(ejVar2.f13735g);
                        if (fnVarB == null) {
                            fnVarB = fn.UNKNOWN;
                        }
                        if (fnVarB.equals(fn.SIDE_OF_ROAD)) {
                            ejVar = ejVar2;
                            break;
                        }
                    }
                    if (ejVar != null) {
                        break;
                    }
                }
            } else {
                ejVar = null;
            }
            if (ejVar != null) {
                bmVar.f21024r = er.q(ejVar);
            }
            br brVar2 = new br();
            brVar2.f21064a = df.SUCCESS;
            brVar2.b();
            bmVar.f21025s = er.q(new bs(brVar2));
            atVarA.f20934a.add(new bn(bmVar));
            baVar = baVar5;
            baVar.f20946h = atVarA.d();
            cbVar = cbVar5;
        } else {
            str = "";
            baVar = baVar3;
            if (alVarB3 == com.google.android.libraries.navigation.internal.acv.al.BIKESHARING) {
                Resources resources2 = context.getResources();
                u uVarA = v.a(cbVarE);
                cbVar = cbVarE;
                bn[] bnVarArrE = au.e(cbVar.f21097b, akVarF, erVar, cbVar.e());
                if (uVarA.equals(u.DOCKLESS_BIKESHARING)) {
                    int i24 = 0;
                    while (i24 < bnVarArrE.length - 1) {
                        bn bnVar = bnVarArrE[i24];
                        int i25 = i24 + 1;
                        bn bnVar2 = bnVarArrE[i25];
                        if (bnVar.f21036d == com.google.android.libraries.navigation.internal.zp.l.DESTINATION && bnVar.f21052t && (bpVar2 = bnVar2.f21034b) != null) {
                            id idVar2 = bpVar2.f21061a.f14121c;
                            if (idVar2 == null) {
                                idVar2 = id.f14135a;
                            }
                            com.google.android.libraries.navigation.internal.aco.p pVar = idVar2.f14146k;
                            if (pVar == null) {
                                pVar = com.google.android.libraries.navigation.internal.aco.p.f14517a;
                            }
                            if ((pVar.f14519b & 1) != 0) {
                                com.google.android.libraries.navigation.internal.aco.bs bsVarD = bpVar2.d();
                                bn bnVar3 = bnVarArrE[i24];
                                int i26 = bw.f21083a;
                                bm bmVarA3 = bnVar3.a();
                                int i27 = com.google.android.libraries.navigation.internal.ca.g.f21523l;
                                Object[] objArr = new Object[1];
                                ft ftVar = bsVarD.f13493d;
                                if (ftVar == null) {
                                    ftVar = ft.f13896a;
                                }
                                objArr[0] = ftVar.f13899c;
                                bmVarA3.f21015i = resources2.getString(i27, objArr);
                                bmVarA3.f21016j = null;
                                ft ftVar2 = bsVarD.f13493d;
                                if (ftVar2 == null) {
                                    ftVar2 = ft.f13896a;
                                }
                                com.google.android.libraries.navigation.internal.aco.ah ahVar = ftVar2.f13900d;
                                if (ahVar == null) {
                                    ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
                                }
                                bmVarA3.A = ahVar.f13352d;
                                bmVarA3.f21024r = lr.f40142a;
                                bmVarA3.I = true;
                                bnVarArrE[i24] = new bn(bmVarA3);
                            }
                        }
                        i24 = i25;
                    }
                } else if (uVarA.equals(u.DOCKED_BIKESHARING)) {
                    int i28 = 0;
                    while (true) {
                        length = bnVarArrE.length;
                        if (i28 >= length - 1) {
                            break;
                        }
                        bn bnVar4 = bnVarArrE[i28];
                        int i29 = i28 + 1;
                        bn bnVar5 = bnVarArrE[i29];
                        if (bnVar4.f21036d == com.google.android.libraries.navigation.internal.zp.l.DESTINATION && bnVar4.f21052t) {
                            bp bpVar3 = bnVar4.f21034b;
                            if (bpVar3 == null || !bpVar3.i()) {
                                bp bpVar4 = bnVar5.f21034b;
                                if (bpVar4 != null && bpVar4.i()) {
                                    bnVarArrE[i28] = bw.b(resources2, bpVar4.c(), bnVarArrE[i28]);
                                }
                            } else {
                                com.google.android.libraries.navigation.internal.aco.bq bqVarC = bpVar3.c();
                                bm bmVarA4 = bnVarArrE[i28].a();
                                com.google.android.libraries.navigation.internal.aco.bo boVar = bqVarC.f13487e;
                                if (boVar == null) {
                                    boVar = com.google.android.libraries.navigation.internal.aco.bo.f13476a;
                                }
                                int i30 = boVar.f13480d;
                                bmVarA4.f21015i = resources2.getString(com.google.android.libraries.navigation.internal.ca.g.f21521j) + " · " + resources2.getQuantityString(com.google.android.libraries.navigation.internal.ca.e.f21504b, i30, Integer.valueOf(i30));
                                bmVarA4.f21016j = null;
                                ft ftVar3 = bqVarC.f13485c;
                                if (ftVar3 == null) {
                                    ftVar3 = ft.f13896a;
                                }
                                com.google.android.libraries.navigation.internal.aco.ah ahVar2 = ftVar3.f13900d;
                                if (ahVar2 == null) {
                                    ahVar2 = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
                                }
                                bmVarA4.A = ahVar2.f13352d;
                                bmVarA4.f21024r = lr.f40142a;
                                bnVarArrE[i28] = new bn(bmVarA4);
                            }
                        }
                        i28 = i29;
                    }
                    if (length != 0 && (bpVar = bnVarArrE[0].f21034b) != null && bpVar.i()) {
                        bn bnVarB3 = bw.b(resources2, bpVar.c(), bnVarArrE[0]);
                        Object[] objArrA = ll.a(bnVarArrE, length + 1);
                        objArrA[0] = bnVarB3;
                        System.arraycopy(bnVarArrE, 0, objArrA, 1, length);
                        bnVarArrE = (bn[]) objArrA;
                    }
                }
                baVar.f20946h = bnVarArrE;
            } else {
                cbVar = cbVarE;
                if (cbVar.b() > 0) {
                    baVar.f20946h = au.e(cbVar.f21097b, akVarF, erVar, cbVar.e());
                }
            }
        }
        id idVarF = cbVar.f();
        cm cmVar2 = idVarF.f14144i;
        if (cmVar2 == null) {
            cmVar2 = cm.f13573a;
        }
        i iVar2 = new i();
        com.google.android.libraries.navigation.internal.zp.d dVar4 = idVarF.f14141f;
        if (dVar4 == null) {
            dVar4 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        iVar2.b(Duration.ofSeconds(dVar4.f42553c));
        if ((cmVar2.f13575b & 1) != 0) {
            com.google.android.libraries.navigation.internal.zp.d dVar5 = cmVar2.f13576c;
            if (dVar5 == null) {
                dVar5 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
            }
            iVar2.f21113a = Duration.ofSeconds(dVar5.f42553c);
        }
        baVar.f20951m = iVar2.a();
        com.google.android.libraries.navigation.internal.aco.bm bmVar2 = idVarF.f14140e;
        if (bmVar2 == null) {
            bmVar2 = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
        }
        baVar.f20950l = bmVar2.f13468c;
        baVar.f20949k = (idVarF.f14137b & 2) != 0 ? idVarF.f14139d : str;
        baVar.f20944f = er.o(erVar);
        baVar.f20945g = er.o(erVar2);
        com.google.android.libraries.navigation.internal.aco.bm bmVar3 = idVarF.f14140e;
        if (((bmVar3 == null ? com.google.android.libraries.navigation.internal.aco.bm.f13465a : bmVar3).f13467b & 4) != 0) {
            if (bmVar3 == null) {
                bmVar3 = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
            }
            com.google.android.libraries.navigation.internal.aco.bm.a aVarB = com.google.android.libraries.navigation.internal.aco.bm.a.b(bmVar3.f13469d);
            if (aVarB == null) {
                aVarB = com.google.android.libraries.navigation.internal.aco.bm.a.REGIONAL;
            }
            baVar.f20963y = aVarB;
        } else {
            if ((idVarF.f14137b & 4) != 0) {
                ((com.google.android.libraries.navigation.internal.ye.h) f20973a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('H')).p("Attempt to create a route from a Trip that doesn't have recommended distance units");
            }
            baVar.f20963y = com.google.android.libraries.navigation.internal.aco.bm.a.KILOMETERS;
        }
        baVar.f20958t = cbVar.g();
        kg kgVar2 = cbVar.f21096a;
        if ((kgVar2.f14341b & 131072) != 0) {
            jeVar = kgVar2.f14356q;
            if (jeVar == null) {
                jeVar = je.f14241a;
            }
        } else {
            jeVar = null;
        }
        baVar.f20960v = jeVar;
        baVar.f20961w = (acVar.f20880b.f17092b & 65536) != 0 ? acVar.i() : null;
        baVar.C = cbVar.f21096a.f14352m;
        if ((hvVar.f17147c & 8192) != 0) {
            baVar.f20959u = e.a(cbVar.f21097b);
        }
        return baVar;
    }

    private static ev ac(ev evVar, int i7) {
        eu euVar = (eu) ev.f13791a.r(evVar);
        int i8 = evVar.f13794c + i7;
        if (!euVar.f15117b.G()) {
            euVar.x();
        }
        ev evVar2 = (ev) euVar.f15117b;
        evVar2.f13793b |= 1;
        evVar2.f13794c = i8;
        return (ev) euVar.v();
    }

    private final boolean ad(bn bnVar) {
        com.google.android.libraries.navigation.internal.zp.l lVar = bnVar.f21036d;
        com.google.android.libraries.navigation.internal.zp.l lVar2 = com.google.android.libraries.navigation.internal.zp.l.DESTINATION;
        com.google.android.libraries.navigation.internal.acv.al alVar = com.google.android.libraries.navigation.internal.acv.al.TRANSIT;
        boolean z6 = lVar == lVar2;
        if (this.f20980h == alVar) {
            return z6 && bnVar.f21041i == k() + (-1);
        }
        return z6;
    }

    public static int p(ij ijVar) {
        hz hzVar = ijVar.f17222f;
        if (((hzVar == null ? hz.f17180a : hzVar).f17182b & 1) == 0) {
            return -1;
        }
        if (hzVar == null) {
            hzVar = hz.f17180a;
        }
        return hzVar.f17183c;
    }

    public final com.google.android.libraries.geo.mapcore.api.model.z A(double d7) {
        if (d7 < 0.0d || d7 > this.H) {
            return null;
        }
        List listL = L();
        int iH = h(d7);
        if (iH == listL.size() - 1) {
            return (com.google.android.libraries.geo.mapcore.api.model.z) listL.get(iH);
        }
        double dA = a(iH);
        int i7 = iH + 1;
        double dA2 = a(i7) - dA;
        double d8 = dA2 != 0.0d ? (d7 - dA) / dA2 : 0.0d;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = (com.google.android.libraries.geo.mapcore.api.model.z) listL.get(iH);
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = (com.google.android.libraries.geo.mapcore.api.model.z) listL.get(i7);
        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = new com.google.android.libraries.geo.mapcore.api.model.z();
        com.google.android.libraries.geo.mapcore.api.model.z.H(zVar, zVar2, (float) d8, zVar3);
        return zVar3;
    }

    public final com.google.android.libraries.geo.mapcore.api.model.an B(com.google.android.libraries.geo.mapcore.api.model.z zVar, double d7) {
        com.google.android.libraries.navigation.internal.ps.bj bjVar = this.f20984l;
        return bjVar.f(zVar, d7, bjVar.f32532c.e() - 1);
    }

    public final com.google.android.libraries.geo.mapcore.api.model.au C() {
        return new com.google.android.libraries.geo.mapcore.api.model.au(this.f20983k, 0, o() + 1);
    }

    public final com.google.android.libraries.navigation.internal.ya.an D() {
        hp hpVar = this.f20975c.f17219c;
        if (hpVar == null) {
            hpVar = hp.f17126a;
        }
        hl hlVar = hpVar.f17129c;
        if (hlVar == null) {
            hlVar = hl.f17090a;
        }
        ks ksVar = hlVar.f17100j;
        if (ksVar == null) {
            ksVar = ks.f14393a;
        }
        if ((ksVar.f14395b & 2) == 0) {
            return com.google.android.libraries.navigation.internal.ya.a.f39427a;
        }
        ko koVar = ksVar.f14397d;
        if (koVar == null) {
            koVar = ko.f14379a;
        }
        com.google.android.libraries.navigation.internal.acv.ad adVarB = com.google.android.libraries.navigation.internal.acv.ad.b(koVar.f14382c);
        if (adVarB == null) {
            adVarB = com.google.android.libraries.navigation.internal.acv.ad.REROUTE_TYPE_BETTER_ETA;
        }
        return com.google.android.libraries.navigation.internal.ya.an.i(adVarB);
    }

    public final er E() {
        er erVar = this.f20986n;
        return erVar.subList(1, erVar.size());
    }

    public final er F() {
        er erVar = this.f20986n;
        if (erVar != null) {
            return erVar;
        }
        int i7 = er.f39868d;
        return lr.f40142a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final er G() {
        em emVar = new em();
        for (int i7 = 1; i7 < this.f20986n.size(); i7++) {
            cg cgVar = (cg) this.f20986n.get(i7);
            com.google.android.libraries.geo.mapcore.api.model.r rVarN = cgVar.n();
            if (rVarN != null) {
                s sVar = new s();
                sVar.b(0L);
                sVar.c(0);
                sVar.f21194b = 0;
                sVar.f21193a = rVarN;
                com.google.android.libraries.geo.mapcore.api.model.j jVarM = cgVar.m();
                if (jVarM != null) {
                    sVar.b(jVarM.f3756c);
                }
                int iK = cgVar.K();
                if (iK != 0) {
                    sVar.f21194b = iK;
                    sVar.c(cgVar.a());
                }
                ci ciVarA = sVar.a();
                com.google.android.libraries.navigation.internal.ya.ar.r(((t) ciVarA).f21198a, "Missing required position.");
                emVar.h(ciVarA);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) f20973a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('L')).p("Resolved destination with null lat/lng");
            }
        }
        return emVar.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ig.a I() {
        return (ig.a) this.G.get(0);
    }

    public final String K() {
        return this.f20977e.f21096a.f14343d;
    }

    public final List L() {
        return this.f20983k.p();
    }

    public final List M() {
        bn[] bnVarArrY = Y();
        ArrayList arrayList = new ArrayList(bnVarArrY.length);
        int i7 = 0;
        while (i7 < bnVarArrY.length) {
            arrayList.add(new com.google.android.libraries.geo.mapcore.api.model.au(this.f20983k, i7 == 0 ? 0 : bnVarArrY[i7 - 1].f21043k, bnVarArrY[i7].f21043k + 1));
            i7++;
        }
        return arrayList;
    }

    public final void N(String str, int i7, String str2, int i8, boolean z6) {
        this.f20997y = i7;
        this.f20998z = str2;
        this.f20996x = str;
        this.B = i8;
        this.A = z6;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void O(ig igVar, int i7) {
        double dA;
        al alVar;
        ig igVar2 = igVar;
        if (this.f20989q == null) {
            this.f20989q = al.c(this.f20982j);
        }
        if (igVar2 == null || igVar2.f14154c.size() < 2) {
            this.f20990r = null;
        } else {
            al alVarC = al.c(this.f20982j);
            if (alVarC == null) {
                alVar = new al(al.d(igVar, i7));
            } else {
                ah[] ahVarArrD = al.d(igVar, i7);
                ah[] ahVarArr = (ah[]) go.j(Arrays.asList(alVarC.f20920a), (Object[]) Array.newInstance((Class<?>) ah.class, 0));
                int length = ahVarArr.length - 1;
                ah ahVar = ahVarArr[length];
                ArrayList arrayList = new ArrayList();
                int i8 = ahVarArrD[ahVarArrD.length - 1].f20912a;
                if (ahVar.f20912a > i8) {
                    while (length >= 0) {
                        ah ahVar2 = ahVarArr[length];
                        if (ahVar2.f20912a <= i8) {
                            break;
                        }
                        arrayList.add(ahVar2);
                        length--;
                    }
                    dA = alVarC.a(i8);
                } else {
                    dA = 0.0d;
                }
                for (int length2 = ahVarArrD.length - 1; length2 >= 0; length2--) {
                    ah ahVar3 = ahVarArrD[length2];
                    arrayList.add(new ah(ahVar3.f20912a, (int) Math.round(((double) ahVar3.f20913b) + dA), true));
                }
                ah ahVar4 = (ah) go.d(arrayList);
                double d7 = ahVar4.f20913b;
                double dA2 = alVarC.a(ahVar4.f20912a);
                int length3 = ahVarArr.length;
                while (true) {
                    length3--;
                    if (length3 < 0) {
                        break;
                    }
                    ah ahVar5 = ahVarArr[length3];
                    int i9 = ahVar5.f20912a;
                    if (i9 < ahVar4.f20912a) {
                        arrayList.add(new ah(i9, (int) Math.round((((double) ahVar5.f20913b) - dA2) + d7), false));
                    }
                }
                alVar = new al((ah[]) com.google.android.libraries.navigation.internal.yc.ht.g(arrayList).toArray(new ah[0]));
            }
            this.f20990r = alVar;
        }
        if (igVar2 != null) {
            if (igVar2.f14154c.size() >= 2) {
                ig.a aVarB = ig.a.b(igVar2.f14161j);
                if (aVarB == null) {
                    aVarB = ig.a.DELAY_NODATA;
                }
                this.R = aVarB;
            }
            synchronized (this.Q) {
                bb bbVar = this.Q;
                bbVar.f20967c = null;
                bbVar.f20968d = null;
                this.f20991s = igVar2;
            }
        }
        igVar2 = null;
        this.R = ig.a.DELAY_NODATA;
        synchronized (this.Q) {
            bb bbVar2 = this.Q;
            bbVar2.f20967c = null;
            bbVar2.f20968d = null;
            this.f20991s = igVar2;
        }
    }

    public final boolean P(bn bnVar) {
        bn[] bnVarArr = this.f20982j;
        int i7 = bnVar.f21041i;
        return i7 < bnVarArr.length && bnVarArr[i7] == bnVar;
    }

    public final boolean Q(int i7) {
        return i7 >= 0 && i7 < Y().length;
    }

    public final boolean R() {
        ig igVar = this.f20991s;
        if (igVar == null || igVar.f14154c.size() < 2) {
            return false;
        }
        Iterator it = igVar.f14154c.iterator();
        while (it.hasNext()) {
            int iA = gs.a(((gt) it.next()).f14004e);
            if (iA == 0) {
                iA = gs.f13993a;
            }
            if (iA != gs.f13993a) {
                return true;
            }
        }
        return false;
    }

    public final boolean S() {
        return this.ac == 0;
    }

    public final boolean T() {
        return this.f20977e.f21096a.f14355p;
    }

    public final boolean U() {
        return X.contains(this.f20980h);
    }

    public final boolean V() {
        com.google.android.libraries.navigation.internal.acv.al alVar = this.f20980h;
        if (alVar != com.google.android.libraries.navigation.internal.acv.al.DRIVE && alVar != com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) {
            return false;
        }
        hv hvVar = this.N;
        if ((hvVar.f17146b & 134217728) == 0) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aco.d dVar = hvVar.f17162r;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.aco.d.f13604a;
        }
        return (dVar.f13606b & 4) != 0;
    }

    public final int[] W(double d7) {
        bn[] bnVarArrY = Y();
        int[] iArr = new int[bnVarArrY.length];
        for (int i7 = 0; i7 < bnVarArrY.length; i7++) {
            iArr[i7] = (int) Math.max(0L, Math.round(a(bnVarArrY[i7].f21043k) - d7));
        }
        return iArr;
    }

    public final int[] X(double d7) {
        bn[] bnVarArrY = Y();
        int[] iArr = new int[bnVarArrY.length];
        for (int i7 = 0; i7 < bnVarArrY.length; i7++) {
            iArr[i7] = s(d7, a(bnVarArrY[i7].f21043k));
        }
        return iArr;
    }

    public final bn[] Y() {
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            bn[] bnVarArr = this.f20982j;
            if (i7 >= bnVarArr.length) {
                return (bn[]) arrayList.toArray(new bn[0]);
            }
            bn bnVar = bnVarArr[i7];
            if (ad(bnVar)) {
                arrayList.add(bnVar);
            }
            i7++;
        }
    }

    public final bn[] Z() {
        return (bn[]) Arrays.copyOf(this.f20982j, m());
    }

    public final double a(int i7) {
        return this.E[i7];
    }

    public final List aa(com.google.android.libraries.geo.mapcore.api.model.z zVar, double d7, int i7, int i8) {
        com.google.android.libraries.navigation.internal.ps.bj bjVar = this.f20984l;
        com.google.android.libraries.navigation.internal.ya.ar.b(bjVar.f32532c.e() > 0, "startVertexIndex is out of range.");
        PriorityQueue priorityQueue = new PriorityQueue(Math.min(11, i8), Collections.reverseOrder());
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = new com.google.android.libraries.geo.mapcore.api.model.z();
        com.google.android.libraries.geo.mapcore.api.model.z zVar4 = new com.google.android.libraries.geo.mapcore.api.model.z();
        com.google.android.libraries.geo.mapcore.api.model.z zVarJ = bjVar.f32532c.j(0);
        com.google.android.libraries.navigation.internal.ps.bi biVar = new com.google.android.libraries.navigation.internal.ps.bi(bjVar, com.google.android.libraries.geo.mapcore.api.model.ap.h(zVar, (int) (d7 + 1.0d)), 0, i7);
        int i9 = -2;
        while (biVar.hasNext()) {
            int iIntValue = biVar.next().intValue();
            bjVar.f32532c.t(iIntValue, zVar2);
            if (iIntValue - i9 > 1) {
                bjVar.f32532c.t(iIntValue, zVar4);
                if (!biVar.hasNext()) {
                    double dH = zVar.h(zVar2);
                    if (dH > d7) {
                        break;
                    }
                    com.google.android.libraries.navigation.internal.ps.bj.g(priorityQueue, zVar2, dH, iIntValue, i8);
                    break;
                }
                biVar = biVar;
                zVarJ = zVarJ;
            } else {
                double dJ = com.google.android.libraries.geo.mapcore.api.model.z.j(zVar4, zVar2, zVar, zVar3);
                if (dJ <= d7) {
                    com.google.android.libraries.navigation.internal.ps.bj.g(priorityQueue, zVar3, dJ, i9, i8);
                }
                zVar4.U(zVar2);
                zVarJ.U(zVar3);
            }
            zVarJ = zVarJ;
            i9 = iIntValue;
            biVar = biVar;
        }
        ArrayList arrayListE = com.google.android.libraries.navigation.internal.yc.ht.e(priorityQueue.size());
        for (com.google.android.libraries.navigation.internal.ps.bf bfVar = (com.google.android.libraries.navigation.internal.ps.bf) priorityQueue.poll(); bfVar != null; bfVar = (com.google.android.libraries.navigation.internal.ps.bf) priorityQueue.poll()) {
            com.google.android.libraries.geo.mapcore.api.model.ak akVar = bjVar.f32532c;
            arrayListE.add(bfVar.a(akVar, akVar.e() - 1, zVar4, zVar2));
        }
        Collections.reverse(arrayListE);
        return arrayListE;
    }

    public final double b(com.google.android.libraries.geo.mapcore.api.model.an anVar) {
        double[] dArr = this.E;
        int i7 = anVar.f3648c;
        return dArr[i7] + ((double) anVar.f3646a.l(this.f20983k.j(i7)));
    }

    public final double c(com.google.android.libraries.navigation.internal.abh.d dVar) {
        int i7;
        int i8 = dVar.f10500c;
        if (i8 < 0 || (i7 = i8 + 1) >= this.E.length) {
            return Double.NaN;
        }
        return this.E[i8] + (((double) dVar.f10501d) / com.google.android.libraries.geo.mapcore.api.model.z.f(com.google.android.libraries.geo.mapcore.api.model.z.c((this.f20983k.f(i8) + this.f20983k.f(i7)) / 2)));
    }

    public final double d(com.google.android.libraries.geo.mapcore.api.model.an anVar) {
        double[] dArr = this.D;
        int i7 = anVar.f3648c;
        return dArr[i7] + ((double) this.f20983k.j(i7).h(anVar.f3646a));
    }

    public final double e(double d7) {
        if (d7 < 0.0d) {
            return -1.0d;
        }
        double[] dArr = this.E;
        if (d7 > dArr[dArr.length - 1]) {
            return -1.0d;
        }
        int iH = h(d7);
        double[] dArr2 = this.E;
        double d8 = dArr2[iH];
        if (d7 == d8) {
            return this.D[iH];
        }
        if (d7 <= d8) {
            return -1.0d;
        }
        int i7 = iH + 1;
        double d9 = dArr2[i7];
        if (d7 >= d9) {
            return -1.0d;
        }
        double d10 = d7 - d8;
        double d11 = d9 - d8;
        double[] dArr3 = this.D;
        double d12 = dArr3[i7];
        double d13 = dArr3[iH];
        return d13 + ((d10 / d11) * (d12 - d13));
    }

    public final double f(double d7) {
        if (this.f20990r != null) {
            return this.f20990r.a(d7);
        }
        if (this.f20989q != null) {
            return this.f20989q.a(d7);
        }
        return 0.0d;
    }

    public final int g(double d7) {
        int iBinarySearch = Arrays.binarySearch(this.E, d7);
        return iBinarySearch < 0 ? Math.min(-(iBinarySearch + 1), this.E.length - 1) : iBinarySearch;
    }

    public final int h(double d7) {
        int iBinarySearch = Arrays.binarySearch(this.E, d7);
        return iBinarySearch < 0 ? Math.max(0, -(iBinarySearch + 2)) : iBinarySearch;
    }

    public final int i() {
        return (int) Math.round(a(o()));
    }

    public final int j() {
        return this.f20980h != com.google.android.libraries.navigation.internal.acv.al.TRANSIT ? this.ab : r();
    }

    public final int k() {
        return this.f20982j.length;
    }

    public final int l(int i7) {
        int i8 = -1;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            bn[] bnVarArr = this.f20982j;
            if (i9 >= bnVarArr.length) {
                return 0;
            }
            i10++;
            if (ad(bnVarArr[i9])) {
                i8++;
            }
            if (i8 == i7) {
                return i10;
            }
            i9++;
        }
    }

    public final int m() {
        return l(0);
    }

    public final int n() {
        return this.f20986n.size();
    }

    public final int o() {
        bn bnVarU = u();
        if (bnVarU == null) {
            return 0;
        }
        return bnVarU.f21043k;
    }

    public final int q() {
        return this.f20977e.f21096a.f14357r;
    }

    public final int r() {
        kd kdVar = this.f20977e.f21096a.f14361v;
        if (kdVar == null) {
            kdVar = kd.f14330a;
        }
        com.google.android.libraries.navigation.internal.zp.d dVar = kdVar.f14332b;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        return dVar.f42555e;
    }

    public final int s(double d7, double d8) {
        if (d8 <= d7) {
            return 0;
        }
        return (int) Math.round(f(d7) - f(d8));
    }

    public final int t(double d7) {
        return s(d7, i());
    }

    public final String toString() {
        return String.valueOf(this.W);
    }

    public final bn u() {
        int i7 = 0;
        while (true) {
            bn[] bnVarArr = this.f20982j;
            if (i7 >= bnVarArr.length) {
                return null;
            }
            bn bnVar = bnVarArr[i7];
            if (ad(bnVar)) {
                return bnVar;
            }
            i7++;
        }
    }

    public final bn v(int i7) {
        return this.f20982j[i7];
    }

    public final synchronized ca w() {
        ca caVar;
        try {
            if (this.Z == null) {
                this.Z = new ca(this);
            }
            caVar = this.Z;
            com.google.android.libraries.navigation.internal.ya.ar.q(caVar);
        } catch (Throwable th) {
            throw th;
        }
        return caVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cg x() {
        return (cg) this.f20986n.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cg y() {
        return (cg) this.f20986n.get(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cg z(int i7) {
        return (cg) this.f20986n.get(i7);
    }
}
