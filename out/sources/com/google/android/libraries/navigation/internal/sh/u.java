package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.afb.gs;
import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.bs.bc;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ro.eu;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yu.bv;
import com.google.android.libraries.navigation.internal.yu.ca;
import com.google.android.libraries.navigation.internal.yu.cb;
import com.google.android.libraries.navigation.internal.yu.cd;
import com.google.android.libraries.navigation.internal.yu.ce;
import com.google.android.libraries.navigation.internal.yu.cg;
import com.google.android.libraries.navigation.internal.yu.ch;
import com.google.android.libraries.navigation.internal.yu.ci;
import com.google.android.libraries.navigation.internal.yu.cj;
import com.google.android.libraries.navigation.internal.yu.cp;
import com.google.android.libraries.navigation.internal.yu.cq;
import com.google.android.libraries.navigation.internal.yu.db;
import com.google.android.libraries.navigation.internal.yu.dc;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f35588a = TimeUnit.SECONDS.toMillis(30);
    private long A;
    private Long B;
    private final eu F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ad f35589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public aj f35590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f35591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public aa f35592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f35593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f35594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f35595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f35596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f35597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f35598k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.o f35599l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f35603p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f35604q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.n f35605r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.f f35606s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Executor f35607t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f35608u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jp.n f35609v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f35610w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sl.a f35611x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Set f35612y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sl.c f35613z;
    private final List C = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f35600m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35601n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f35602o = false;
    private final t D = new t(this);
    private final s E = new s(this);

    public u(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.rc.f fVar, Executor executor, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.sl.c cVar, com.google.android.libraries.navigation.internal.jp.n nVar2, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.sl.a aVar, Set set, eu euVar) {
        this.f35604q = eVar;
        this.f35605r = nVar;
        this.f35606s = fVar;
        this.f35607t = executor;
        this.f35608u = bVar;
        this.f35609v = nVar2;
        this.f35610w = dVar;
        this.f35613z = cVar;
        this.f35611x = aVar;
        this.f35612y = set;
        this.F = euVar;
    }

    private final int f() {
        return (int) ((this.f35608u.c() - this.A) / 1000);
    }

    private final int g() {
        return com.google.android.libraries.navigation.internal.yy.b.b(Math.max(0.0d, this.f35597j), RoundingMode.HALF_UP);
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        this.f35603p = 0;
        this.f35589b = new ad();
        this.f35590c = new aj();
        this.f35591d = new d();
        this.f35613z.p();
        this.f35592e = new aa();
        this.f35593f = null;
        this.A = this.f35608u.c();
        this.f35611x.a();
        this.f35594g = 0.0d;
        this.f35595h = 0.0d;
        this.f35596i = this.f35608u.c();
        this.f35597j = 0.0d;
        this.f35598k = this.f35610w.x(com.google.android.libraries.navigation.internal.hi.y.aa, false);
        this.B = null;
        this.C.clear();
        this.f35600m = false;
        this.f35601n = false;
        this.f35602o = false;
        Iterator it = this.f35612y.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.ru.d) it.next()).c();
        }
        if (this.F.e()) {
            this.f35613z.r(this.F.a());
        } else {
            this.f35613z.r(null);
        }
        com.google.android.libraries.navigation.internal.ir.e eVar = this.f35604q;
        fv fvVar = new fv();
        ap apVar = ap.UI_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.tm.a.class, new w(0, com.google.android.libraries.navigation.internal.tm.a.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sk.f.class, new w(1, com.google.android.libraries.navigation.internal.sk.f.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rv.a.class, new w(2, com.google.android.libraries.navigation.internal.rv.a.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.p002do.a.class, new w(3, com.google.android.libraries.navigation.internal.p002do.a.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.di.p.class, new w(4, com.google.android.libraries.navigation.internal.di.p.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sk.b.class, new w(5, com.google.android.libraries.navigation.internal.sk.b.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sk.a.class, new w(6, com.google.android.libraries.navigation.internal.sk.a.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.g.class, new w(7, com.google.android.libraries.navigation.internal.rw.g.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rq.f.class, new w(8, com.google.android.libraries.navigation.internal.rq.f.class, this, ap.WEARABLE_DATA));
        eVar.c(this, fvVar.a());
        this.f35605r.a(this.D, this.f35607t);
        this.f35606s.c(this.E, this.f35607t);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01b9  */
    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        int i7;
        this.f35605r.b(this.D);
        this.f35606s.d(this.E);
        this.f35604q.e(this);
        bv bvVar = (bv) cq.f41171a.q();
        int i8 = this.f35603p;
        if (i8 != 0 && i8 != cd.f41132a) {
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar = (cq) bvVar.f15117b;
            int i9 = i8 - 1;
            if (i8 == 0) {
                throw null;
            }
            cqVar.f41175e = i9;
            cqVar.f41172b |= 1;
        }
        int iF = f();
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        cq cqVar2 = (cq) bvVar.f15117b;
        cqVar2.f41172b |= 2048;
        cqVar2.f41185o = iF;
        int iG = g();
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        cq cqVar3 = (cq) bvVar.f15117b;
        cqVar3.f41172b |= 4096;
        cqVar3.f41186p = iG;
        int iC = c();
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        bi biVar = bvVar.f15117b;
        cq cqVar4 = (cq) biVar;
        cqVar4.f41172b |= 8192;
        cqVar4.f41187q = iC;
        boolean z7 = this.f35601n;
        if (!biVar.G()) {
            bvVar.x();
        }
        bi biVar2 = bvVar.f15117b;
        cq cqVar5 = (cq) biVar2;
        cqVar5.f41172b |= 1073741824;
        cqVar5.A = z7;
        boolean z8 = this.f35600m;
        if (!biVar2.G()) {
            bvVar.x();
        }
        bi biVar3 = bvVar.f15117b;
        cq cqVar6 = (cq) biVar3;
        cqVar6.f41172b |= 524288;
        cqVar6.f41191u = z8;
        boolean z9 = this.f35598k;
        if (!biVar3.G()) {
            bvVar.x();
        }
        cq cqVar7 = (cq) bvVar.f15117b;
        cqVar7.f41172b |= 16777216;
        cqVar7.f41194x = z9;
        int i10 = com.google.android.libraries.navigation.internal.tl.a.a(this.f35610w).f36651d;
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        cq cqVar8 = (cq) bvVar.f15117b;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        cqVar8.f41195y = i11;
        cqVar8.f41172b |= NTLMConstants.FLAG_UNIDENTIFIED_8;
        boolean zX = this.f35610w.x(com.google.android.libraries.navigation.internal.hi.y.aK, true);
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        bi biVar4 = bvVar.f15117b;
        cq cqVar9 = (cq) biVar4;
        cqVar9.f41173c |= 2;
        cqVar9.B = zX;
        boolean z10 = this.f35602o;
        if (!biVar4.G()) {
            bvVar.x();
        }
        cq cqVar10 = (cq) bvVar.f15117b;
        cqVar10.f41174d |= 32768;
        cqVar10.aj = z10;
        if (!this.C.isEmpty()) {
            List list = this.C;
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar11 = (cq) bvVar.f15117b;
            bz bzVar = cqVar11.ai;
            if (!bzVar.c()) {
                cqVar11.ai = bi.y(bzVar);
            }
            com.google.android.libraries.navigation.internal.adh.b.n(list, cqVar11.ai);
        }
        String strI = this.f35610w.i(com.google.android.libraries.navigation.internal.hi.y.aG, "");
        if (!strI.isEmpty()) {
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar12 = (cq) bvVar.f15117b;
            cqVar12.f41174d |= 512;
            cqVar12.ag = strI;
        }
        if (this.f35610w.x(com.google.android.libraries.navigation.internal.hi.y.T, false)) {
            i7 = com.google.android.libraries.navigation.internal.yu.bi.f41068a;
        } else {
            com.google.android.libraries.navigation.internal.rp.l lVarA = com.google.android.libraries.navigation.internal.rp.l.a(this.f35610w.a(com.google.android.libraries.navigation.internal.hi.y.U, com.google.android.libraries.navigation.internal.rp.l.UNMUTED.f34701d));
            if (lVarA == null) {
                i7 = 0;
            } else {
                int iOrdinal = lVarA.ordinal();
                if (iOrdinal == 0) {
                    i7 = com.google.android.libraries.navigation.internal.yu.bi.f41070c;
                } else if (iOrdinal == 1) {
                    i7 = com.google.android.libraries.navigation.internal.yu.bi.f41069b;
                } else if (iOrdinal != 2) {
                    i7 = 0;
                } else {
                    i7 = com.google.android.libraries.navigation.internal.yu.bi.f41068a;
                }
            }
        }
        if (i7 != 0) {
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar13 = (cq) bvVar.f15117b;
            cqVar13.f41196z = i7 - 1;
            cqVar13.f41172b |= 134217728;
        }
        boolean zX2 = this.f35610w.x(com.google.android.libraries.navigation.internal.hi.y.ca, false);
        if (!bvVar.f15117b.G()) {
            bvVar.x();
        }
        cq cqVar14 = (cq) bvVar.f15117b;
        cqVar14.f41174d |= 16384;
        cqVar14.ah = zX2;
        ad adVar = this.f35589b;
        if (adVar != null && !adVar.f35424c.isEmpty()) {
            ab abVarB = adVar.b();
            ac acVar = adVar.f35423b;
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            ci ciVar = acVar.f35421a;
            cq cqVar15 = (cq) bvVar.f15117b;
            cj cjVar = (cj) ciVar.v();
            cjVar.getClass();
            cqVar15.af = cjVar;
            cqVar15.f41174d |= 16;
            al alVar = abVarB.f35409b;
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            bi biVar5 = bvVar.f15117b;
            cq cqVar16 = (cq) biVar5;
            cqVar16.f41176f = alVar.f14776k;
            cqVar16.f41172b |= 2;
            int i12 = abVarB.f35414g;
            if (!biVar5.G()) {
                bvVar.x();
            }
            bi biVar6 = bvVar.f15117b;
            cq cqVar17 = (cq) biVar6;
            cqVar17.f41172b |= 256;
            cqVar17.f41183m = i12;
            int i13 = abVarB.f35416i;
            if (!biVar6.G()) {
                bvVar.x();
            }
            bi biVar7 = bvVar.f15117b;
            cq cqVar18 = (cq) biVar7;
            cqVar18.f41172b |= 4;
            cqVar18.f41177g = i13;
            if (abVarB.f35413f) {
                int i14 = abVarB.f35415h;
                if (!biVar7.G()) {
                    bvVar.x();
                }
                cq cqVar19 = (cq) bvVar.f15117b;
                cqVar19.f41172b |= 8;
                cqVar19.f41178h = i14;
            }
            int i15 = abVarB.f35417j;
            if (i15 > 0) {
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar20 = (cq) bvVar.f15117b;
                cqVar20.f41172b |= 16;
                cqVar20.f41179i = i15;
            }
            int i16 = abVarB.f35418k;
            if (i16 > 0) {
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar21 = (cq) bvVar.f15117b;
                cqVar21.f41172b |= 32;
                cqVar21.f41180j = i16;
            }
            int i17 = abVarB.f35419l;
            if (i17 > 0) {
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar22 = (cq) bvVar.f15117b;
                cqVar22.f41172b |= 64;
                cqVar22.f41181k = i17;
            }
            for (cg cgVar : adVar.f35425d) {
                ce ceVar = (ce) ch.f41142a.q();
                if (!ceVar.f15117b.G()) {
                    ceVar.x();
                }
                ch chVar = (ch) ceVar.f15117b;
                chVar.f41145c = cgVar.f41141d;
                chVar.f41144b |= 1;
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar23 = (cq) bvVar.f15117b;
                ch chVar2 = (ch) ceVar.v();
                chVar2.getClass();
                bz bzVar2 = cqVar23.f41189s;
                if (!bzVar2.c()) {
                    cqVar23.f41189s = bi.y(bzVar2);
                }
                cqVar23.f41189s.add(chVar2);
            }
            if (adVar.f35426e != null && adVar.f35427f != null) {
                int iA = adVar.a(abVarB);
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar24 = (cq) bvVar.f15117b;
                cqVar24.f41172b |= 1048576;
                cqVar24.f41192v = iA;
            }
            com.google.android.libraries.navigation.internal.bs.cg[] cgVarArr = abVarB.f35410c;
            if (cgVarArr != null) {
                int length = cgVarArr.length - 1;
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar25 = (cq) bvVar.f15117b;
                cqVar25.f41172b |= 512;
                cqVar25.f41184n = length;
            }
            dc dcVar = abVarB.f35420m;
            if (dcVar != null) {
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar26 = (cq) bvVar.f15117b;
                cqVar26.f41182l = dcVar;
                cqVar26.f41172b |= 128;
            }
        }
        aj ajVar = this.f35590c;
        if (ajVar != null) {
            for (cp cpVar : ajVar.f35450f) {
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar27 = (cq) bvVar.f15117b;
                cpVar.getClass();
                bz bzVar3 = cqVar27.f41193w;
                if (!bzVar3.c()) {
                    cqVar27.f41193w = bi.y(bzVar3);
                }
                cqVar27.f41193w.add(cpVar);
            }
        }
        d dVar = this.f35591d;
        if (dVar != null) {
            int iB = dVar.b();
            if (iB != 0) {
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar28 = (cq) bvVar.f15117b;
                cqVar28.C = iB - 1;
                cqVar28.f41173c |= 4;
            }
            com.google.android.libraries.navigation.internal.yu.ag agVarA = dVar.f35455b.a();
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar29 = (cq) bvVar.f15117b;
            agVarA.getClass();
            cqVar29.D = agVarA;
            cqVar29.f41173c |= 8;
            com.google.android.libraries.navigation.internal.yu.ag agVarA2 = dVar.f35456c.a();
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar30 = (cq) bvVar.f15117b;
            agVarA2.getClass();
            cqVar30.E = agVarA2;
            cqVar30.f41173c |= 16;
            com.google.android.libraries.navigation.internal.yu.ag agVarA3 = dVar.f35457d.a();
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar31 = (cq) bvVar.f15117b;
            agVarA3.getClass();
            cqVar31.F = agVarA3;
            cqVar31.f41173c |= 32;
            int i18 = (int) dVar.f35458e;
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar32 = (cq) bvVar.f15117b;
            cqVar32.f41172b |= 262144;
            cqVar32.f41190t = i18;
        }
        this.f35613z.a(bvVar);
        aa aaVar = this.f35592e;
        if (aaVar != null) {
            com.google.android.libraries.navigation.internal.yu.d dVar2 = aaVar.f35407d;
            z zVar = aaVar.f35405b;
            com.google.android.libraries.navigation.internal.yu.ag agVarA4 = zVar.f35632a.a();
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar33 = (cq) bvVar.f15117b;
            agVarA4.getClass();
            cqVar33.G = agVarA4;
            cqVar33.f41173c |= 64;
            com.google.android.libraries.navigation.internal.yu.ag agVarA5 = zVar.f35633b.a();
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar34 = (cq) bvVar.f15117b;
            agVarA5.getClass();
            cqVar34.H = agVarA5;
            cqVar34.f41173c |= 128;
            com.google.android.libraries.navigation.internal.yu.ag agVarA6 = zVar.f35634c.a();
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            cq cqVar35 = (cq) bvVar.f15117b;
            agVarA6.getClass();
            cqVar35.I = agVarA6;
            cqVar35.f41173c |= 256;
            int i19 = zVar.f35635d;
            if (!bvVar.f15117b.G()) {
                bvVar.x();
            }
            bi biVar8 = bvVar.f15117b;
            cq cqVar36 = (cq) biVar8;
            cqVar36.f41173c |= 512;
            cqVar36.J = i19;
            int i20 = zVar.f35636e;
            if (!biVar8.G()) {
                bvVar.x();
            }
            bi biVar9 = bvVar.f15117b;
            cq cqVar37 = (cq) biVar9;
            cqVar37.f41173c |= 1024;
            cqVar37.K = i20;
            int i21 = zVar.f35637f;
            if (!biVar9.G()) {
                bvVar.x();
            }
            bi biVar10 = bvVar.f15117b;
            cq cqVar38 = (cq) biVar10;
            cqVar38.f41173c |= 16384;
            cqVar38.O = i21;
            int i22 = zVar.f35639h;
            if (!biVar10.G()) {
                bvVar.x();
            }
            bi biVar11 = bvVar.f15117b;
            cq cqVar39 = (cq) biVar11;
            cqVar39.f41173c |= 2048;
            cqVar39.L = i22;
            int i23 = zVar.f35640i;
            if (!biVar11.G()) {
                bvVar.x();
            }
            bi biVar12 = bvVar.f15117b;
            cq cqVar40 = (cq) biVar12;
            cqVar40.f41173c |= 8192;
            cqVar40.N = i23;
            int i24 = zVar.f35638g;
            if (!biVar12.G()) {
                bvVar.x();
            }
            bi biVar13 = bvVar.f15117b;
            cq cqVar41 = (cq) biVar13;
            cqVar41.f41173c |= 4096;
            cqVar41.M = i24;
            int i25 = zVar.f35641j;
            if (!biVar13.G()) {
                bvVar.x();
            }
            bi biVar14 = bvVar.f15117b;
            cq cqVar42 = (cq) biVar14;
            cqVar42.f41172b |= 16384;
            cqVar42.f41188r = i25;
            if (dVar2 != null) {
                if (!biVar14.G()) {
                    bvVar.x();
                }
                cq cqVar43 = (cq) bvVar.f15117b;
                cqVar43.P = dVar2;
                cqVar43.f41173c |= 32768;
            }
            gs gsVarListIterator = aaVar.f35404a.keySet().listIterator();
            while (gsVarListIterator.hasNext()) {
                long jLongValue = gsVarListIterator.next().longValue();
                z zVar2 = (z) aaVar.f35404a.aN(jLongValue);
                ca caVar = (ca) cb.f41117a.q();
                if (!caVar.f15117b.G()) {
                    caVar.x();
                }
                cb cbVar = (cb) caVar.f15117b;
                cbVar.f41119b |= 1;
                cbVar.f41120c = jLongValue;
                com.google.android.libraries.navigation.internal.yu.ag agVarA7 = zVar2.f35632a.a();
                if (!caVar.f15117b.G()) {
                    caVar.x();
                }
                cb cbVar2 = (cb) caVar.f15117b;
                agVarA7.getClass();
                cbVar2.f41124g = agVarA7;
                cbVar2.f41119b |= 16;
                com.google.android.libraries.navigation.internal.yu.ag agVarA8 = zVar2.f35633b.a();
                if (!caVar.f15117b.G()) {
                    caVar.x();
                }
                cb cbVar3 = (cb) caVar.f15117b;
                agVarA8.getClass();
                cbVar3.f41128k = agVarA8;
                cbVar3.f41119b |= 256;
                com.google.android.libraries.navigation.internal.yu.ag agVarA9 = zVar2.f35634c.a();
                if (!caVar.f15117b.G()) {
                    caVar.x();
                }
                cb cbVar4 = (cb) caVar.f15117b;
                agVarA9.getClass();
                cbVar4.f41125h = agVarA9;
                cbVar4.f41119b |= 32;
                int i26 = zVar2.f35635d;
                if (!caVar.f15117b.G()) {
                    caVar.x();
                }
                bi biVar15 = caVar.f15117b;
                cb cbVar5 = (cb) biVar15;
                cbVar5.f41119b |= 64;
                cbVar5.f41126i = i26;
                int i27 = zVar2.f35636e;
                if (!biVar15.G()) {
                    caVar.x();
                }
                bi biVar16 = caVar.f15117b;
                cb cbVar6 = (cb) biVar16;
                cbVar6.f41119b |= 128;
                cbVar6.f41127j = i27;
                int i28 = zVar2.f35637f;
                if (!biVar16.G()) {
                    caVar.x();
                }
                bi biVar17 = caVar.f15117b;
                cb cbVar7 = (cb) biVar17;
                cbVar7.f41119b |= 1024;
                cbVar7.f41130m = i28;
                int i29 = zVar2.f35639h;
                if (!biVar17.G()) {
                    caVar.x();
                }
                bi biVar18 = caVar.f15117b;
                cb cbVar8 = (cb) biVar18;
                cbVar8.f41119b |= 512;
                cbVar8.f41129l = i29;
                int i30 = zVar2.f35640i;
                if (!biVar18.G()) {
                    caVar.x();
                }
                bi biVar19 = caVar.f15117b;
                cb cbVar9 = (cb) biVar19;
                cbVar9.f41119b |= 8;
                cbVar9.f41123f = i30;
                int i31 = zVar2.f35638g;
                if (!biVar19.G()) {
                    caVar.x();
                }
                bi biVar20 = caVar.f15117b;
                cb cbVar10 = (cb) biVar20;
                cbVar10.f41119b |= 4;
                cbVar10.f41122e = i31;
                int i32 = zVar2.f35641j;
                if (!biVar20.G()) {
                    caVar.x();
                }
                cb cbVar11 = (cb) caVar.f15117b;
                cbVar11.f41119b |= 2;
                cbVar11.f41121d = i32;
                cb cbVar12 = (cb) caVar.v();
                if (!bvVar.f15117b.G()) {
                    bvVar.x();
                }
                cq cqVar44 = (cq) bvVar.f15117b;
                cbVar12.getClass();
                bz bzVar4 = cqVar44.Q;
                if (!bzVar4.c()) {
                    cqVar44.Q = bi.y(bzVar4);
                }
                cqVar44.Q.add(cbVar12);
            }
        }
        Iterator it = this.f35612y.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.ru.d) it.next()).b();
        }
        cq cqVar45 = (cq) bvVar.v();
        com.google.android.libraries.navigation.internal.di.o oVar = this.f35599l;
        this.f35609v.e(new com.google.android.libraries.navigation.internal.sk.e(cqVar45, oVar != null ? oVar.r() : null, this.f35608u));
        Iterator it2 = this.f35612y.iterator();
        while (it2.hasNext()) {
            ((com.google.android.libraries.navigation.internal.ru.d) it2.next()).a();
        }
    }

    public final int c() {
        double d7 = -this.f35595h;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return com.google.android.libraries.navigation.internal.hw.t.e(com.google.android.libraries.navigation.internal.yy.b.b(d7, roundingMode), false) == 1 ? com.google.android.libraries.navigation.internal.yy.b.b(this.f35594g + this.f35595h, roundingMode) : com.google.android.libraries.navigation.internal.yy.b.b(this.f35594g, roundingMode);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0210  */
    /* JADX WARN: Code duplicated, block: B:59:0x0214  */
    /* JADX WARN: Code duplicated, block: B:61:0x021e  */
    /* JADX WARN: Code duplicated, block: B:63:0x022f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0239  */
    /* JADX WARN: Code duplicated, block: B:67:0x024b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0255  */
    public final void d(bd bdVar, com.google.android.libraries.navigation.internal.rg.b bVar, com.google.android.libraries.navigation.internal.rg.b bVar2) {
        ac acVar;
        int iOrdinal;
        ci ciVar;
        ci ciVar2;
        ci ciVar3;
        ad adVar = this.f35589b;
        if (adVar != null) {
            long epochMilli = this.f35608u.g().toEpochMilli();
            boolean z6 = epochMilli != 0;
            ar.k(z6);
            if (adVar.f35424c.isEmpty() || !ad.c(ht.d(((ab) go.d(adVar.f35424c)).f35410c), bVar.f34054b.F())) {
                if (adVar.f35424c.isEmpty()) {
                    adVar.f35426e = bVar.f34054b.v(0).f21035c;
                } else if (bVar2 != null) {
                    ab abVar = (ab) go.d(adVar.f35424c);
                    boolean z7 = abVar.f35413f;
                    com.google.android.libraries.navigation.internal.bs.ab abVar2 = bVar2.f34062j;
                    abVar.f35413f = z7 && abVar2.d();
                    abVar.f35414g -= bVar2.f34061i;
                    abVar.f35415h = (int) (((long) abVar.f35415h) - abVar2.c().toSeconds());
                    abVar.f35416i = (int) (((long) abVar.f35416i) - ((com.google.android.libraries.navigation.internal.bs.j) abVar2).f21115a.toSeconds());
                }
                bn bnVarU = bVar.f34054b.u();
                if (bnVarU != null) {
                    bd bdVar2 = bVar.f34054b;
                    adVar.f35424c.add(new ab(epochMilli, bdVar2.f20980h, (com.google.android.libraries.navigation.internal.bs.cg[]) bdVar2.F().toArray(new com.google.android.libraries.navigation.internal.bs.cg[0]), bnVarU.f21035c));
                }
            } else {
                bd bdVar3 = bVar.f34054b;
                ar.k(z6);
                long j7 = epochMilli - ((ab) go.d(adVar.f35424c)).f35408a;
                bc bcVar = ((ab) go.d(adVar.f35424c)).f35412e;
                bc bcVar2 = bc.ONLINE;
                if (bcVar == bcVar2 || bdVar3.O != bcVar2 || j7 >= ad.f35422a) {
                    bd bdVar4 = bVar.f34054b;
                    if (adVar.f35424c.size() == 1 && epochMilli - ((ab) adVar.f35424c.get(0)).f35408a < ad.f35422a && ad.c(ht.d(((ab) adVar.f35424c.get(0)).f35410c), bdVar4.F())) {
                    }
                }
                acVar = adVar.f35423b;
                iOrdinal = bVar.f34054b.O.ordinal();
                if (iOrdinal != 0) {
                    ciVar = acVar.f35421a;
                    if (!ciVar.f15117b.G()) {
                        ciVar.x();
                    }
                    cj cjVar = (cj) ciVar.f15117b;
                    cj cjVar2 = cj.f41146a;
                    cjVar.f41148b |= 1;
                    cjVar.f41149c = true;
                } else if (iOrdinal != 1) {
                    ciVar2 = acVar.f35421a;
                    if (!ciVar2.f15117b.G()) {
                        ciVar2.x();
                    }
                    cj cjVar3 = (cj) ciVar2.f15117b;
                    cj cjVar4 = cj.f41146a;
                    cjVar3.f41148b |= 4;
                    cjVar3.f41151e = true;
                } else if (iOrdinal == 2) {
                    ciVar3 = acVar.f35421a;
                    if (!ciVar3.f15117b.G()) {
                        ciVar3.x();
                    }
                    cj cjVar5 = (cj) ciVar3.f15117b;
                    cj cjVar6 = cj.f41146a;
                    cjVar5.f41148b |= 2;
                    cjVar5.f41150d = true;
                }
            }
            ((ab) go.d(adVar.f35424c)).f35412e = bVar.f34054b.O;
            ((ab) go.d(adVar.f35424c)).f35414g = bVar.f34061i;
            com.google.android.libraries.navigation.internal.bs.ab abVar3 = bVar.f34062j;
            ((ab) go.d(adVar.f35424c)).f35413f = abVar3.d();
            ((ab) go.d(adVar.f35424c)).f35415h = (int) abVar3.c().toSeconds();
            ((ab) go.d(adVar.f35424c)).f35416i = (int) ((com.google.android.libraries.navigation.internal.bs.j) abVar3).f21115a.toSeconds();
            ((ab) go.d(adVar.f35424c)).f35417j = bVar.f34054b.I;
            ((ab) go.d(adVar.f35424c)).f35418k = bVar.f34054b.J;
            ab abVar4 = (ab) go.d(adVar.f35424c);
            bd bdVar5 = bVar.f34054b;
            abVar4.f35419l = bdVar5.L;
            com.google.android.libraries.navigation.internal.adh.x xVar = bdVar5.V;
            if (xVar != null) {
                db dbVar = (db) dc.f41239a.q();
                ((ab) go.d(adVar.f35424c)).f35420m = null;
                try {
                    try {
                        com.google.android.libraries.navigation.internal.adh.ac acVarK = xVar.k();
                        com.google.android.libraries.navigation.internal.adh.ar arVar = com.google.android.libraries.navigation.internal.adh.ar.f15069a;
                        di diVar = di.f15213a;
                        dbVar.p(acVarK, com.google.android.libraries.navigation.internal.adh.ar.f15069a);
                        acVarK.z(0);
                        ((ab) go.d(adVar.f35424c)).f35420m = (dc) dbVar.v();
                    } catch (cc e7) {
                        throw e7;
                    } catch (IOException e8) {
                        throw new RuntimeException("Reading " + dbVar.getClass().getName() + " from a ByteString threw an IOException (should never happen).", e8);
                    }
                } catch (IOException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1672)).p("Could not convert a serializedRoadTrafficExperimentalData bytes into RoadTrafficLoggedExperimentalData");
                }
            }
            acVar = adVar.f35423b;
            iOrdinal = bVar.f34054b.O.ordinal();
            if (iOrdinal != 0) {
                ciVar = acVar.f35421a;
                if (!ciVar.f15117b.G()) {
                    ciVar.x();
                }
                cj cjVar7 = (cj) ciVar.f15117b;
                cj cjVar8 = cj.f41146a;
                cjVar7.f41148b |= 1;
                cjVar7.f41149c = true;
            } else if (iOrdinal != 1) {
                ciVar2 = acVar.f35421a;
                if (!ciVar2.f15117b.G()) {
                    ciVar2.x();
                }
                cj cjVar9 = (cj) ciVar2.f15117b;
                cj cjVar10 = cj.f41146a;
                cjVar9.f41148b |= 4;
                cjVar9.f41151e = true;
            } else if (iOrdinal == 2) {
                ciVar3 = acVar.f35421a;
                if (!ciVar3.f15117b.G()) {
                    ciVar3.x();
                }
                cj cjVar11 = (cj) ciVar3.f15117b;
                cj cjVar12 = cj.f41146a;
                cjVar11.f41148b |= 2;
                cjVar11.f41150d = true;
            }
        }
        aa aaVar = this.f35592e;
        if (aaVar != null) {
            aaVar.f35405b.b(bdVar);
            gi giVarListIterator = aaVar.f35404a.values().listIterator();
            while (giVarListIterator.hasNext()) {
                ((z) giVarListIterator.next()).b(bdVar);
            }
        }
    }

    public final void e() {
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarE = com.google.android.libraries.navigation.internal.ya.al.b(this).c("DURATION_SECONDS", f()).c("SAVED_TIME", c()).c("WASTED_TIME", g()).e("REACHED_DESTINATION", this.f35600m).e("HAS_BLUETOOTH_AUDIO_CONNECTION", this.f35601n);
        akVarE.g("routeStats", this.f35589b);
        akVarE.g("stepCompletionStats", this.f35590c);
        akVarE.g("locationStats", this.f35591d);
        akVarE.g("textToSpeechStats", this.f35613z);
        akVarE.g("routeSnappingStats", this.f35592e);
        return akVarE.toString();
    }
}
