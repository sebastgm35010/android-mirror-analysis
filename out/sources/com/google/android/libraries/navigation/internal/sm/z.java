package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.abb.lc;
import com.google.android.libraries.navigation.internal.abb.ld;
import com.google.android.libraries.navigation.internal.abb.lg;
import com.google.android.libraries.navigation.internal.abb.lh;
import com.google.android.libraries.navigation.internal.abb.li;
import com.google.android.libraries.navigation.internal.abb.lj;
import com.google.android.libraries.navigation.internal.abb.nk;
import com.google.android.libraries.navigation.internal.abb.nl;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.am;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.ed;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yv.cl;
import com.google.android.libraries.navigation.internal.yv.cn;
import com.google.android.libraries.navigation.internal.yv.cs;
import com.google.android.libraries.navigation.internal.yv.cv;
import com.google.android.libraries.navigation.internal.yv.cw;
import com.google.android.libraries.navigation.internal.yv.cx;
import com.google.android.libraries.navigation.internal.yv.cy;
import com.google.android.libraries.navigation.internal.yv.cz;
import com.google.android.libraries.navigation.internal.yv.da;
import com.google.android.libraries.navigation.internal.yv.db;
import com.google.android.libraries.navigation.internal.yv.dc;
import com.google.android.libraries.navigation.internal.yv.de;
import com.google.android.libraries.navigation.internal.yv.dh;
import com.google.android.libraries.navigation.internal.yv.eo;
import com.google.android.libraries.navigation.internal.yv.eq;
import com.google.android.libraries.navigation.internal.yv.er;
import com.google.android.libraries.navigation.internal.yv.ew;
import com.google.android.libraries.navigation.internal.yv.ex;
import com.google.android.libraries.navigation.internal.yv.fd;
import com.google.android.libraries.navigation.internal.yv.fe;
import com.google.android.libraries.navigation.internal.yv.ff;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.mapbox.search.result.SearchAddress;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f35818d = TimeUnit.HOURS.toMillis(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f35819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35820b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f35822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bl f35823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final aa f35824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f35825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final h f35826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f35827j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i f35833p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ab f35834q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f35838u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f35839v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicInteger f35841x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f35842y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f35821c = Long.MAX_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f35828k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f35829l = Long.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f35830m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f35832o = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Map f35840w = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f35835r = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f35837t = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35831n = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f35836s = new ArrayList();

    public z(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar, bl blVar, aa aaVar, ac acVar, ac acVar2, e eVar2, h hVar, AtomicInteger atomicInteger) {
        this.f35822e = dVar;
        this.f35819a = bVar;
        this.f35823f = blVar;
        this.f35824g = aaVar;
        this.f35825h = eVar2;
        this.f35826i = hVar;
        this.f35841x = atomicInteger;
        this.f35820b = aaVar.f35697i;
        this.f35827j = aaVar.f35698j;
        this.f35833p = new i(eVar, aaVar, acVar, acVar2, eVar2);
        this.f35834q = new ab(aaVar, eVar2, acVar);
    }

    private final long h() {
        long j7 = this.f35830m;
        if (j7 == Long.MIN_VALUE) {
            return 0L;
        }
        return j7 - this.f35827j;
    }

    private final void i(cv cvVar, long j7, boolean z6, bd bdVar, bn bnVar) {
        int iO;
        int iB = cw.b(((cx) cvVar.f15117b).f41664c);
        String strA = cw.a(iB);
        if (iB == 0) {
            throw null;
        }
        if (z6) {
            if (!cvVar.f15117b.G()) {
                cvVar.x();
            }
            cx cxVar = (cx) cvVar.f15117b;
            cxVar.f41663b |= 1;
            cxVar.f41666e = true;
        }
        fd fdVarA = this.f35834q.a(bdVar, bnVar);
        if (fdVarA != null) {
            if (!cvVar.f15117b.G()) {
                cvVar.x();
            }
            cx cxVar2 = (cx) cvVar.f15117b;
            cxVar2.f41668g = fdVarA;
            cxVar2.f41663b |= 4;
        }
        ed edVarB = com.google.android.libraries.navigation.internal.adj.d.b(a(j7));
        if (!cvVar.f15117b.G()) {
            cvVar.x();
        }
        cx cxVar3 = (cx) cvVar.f15117b;
        edVarB.getClass();
        cxVar3.f41667f = edVarB;
        cxVar3.f41663b |= 2;
        cx cxVar4 = (cx) cvVar.v();
        this.f35835r.add(cxVar4);
        if (cxVar4.G()) {
            iO = cxVar4.o(null);
            if (iO < 0) {
                throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
            }
        } else {
            int iO2 = cxVar4.am & Integer.MAX_VALUE;
            if (iO2 == Integer.MAX_VALUE) {
                iO2 = cxVar4.o(null);
                if (iO2 < 0) {
                    throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO2, "serialized size must be non-negative, was "));
                }
                cxVar4.am = (cxVar4.am & Integer.MIN_VALUE) | iO2;
            }
            iO = iO2;
        }
        this.f35830m = Math.max(this.f35830m, j7);
        this.f35839v++;
        this.f35838u += iO;
        l(strA, iO);
    }

    private final void j(long j7, boolean z6) {
        cv cvVar = (cv) cx.f41661a.q();
        if (!cvVar.f15117b.G()) {
            cvVar.x();
        }
        aa aaVar = this.f35824g;
        cx cxVar = (cx) cvVar.f15117b;
        ex exVar = aaVar.f35689a;
        exVar.getClass();
        cxVar.f41665d = exVar;
        cxVar.f41664c = 22;
        i(cvVar, j7, z6, null, null);
    }

    private static void k(StringBuilder sb, long j7, String str, int i7, int i8) {
        sb.append(SearchAddress.SEPARATOR);
        sb.append(str);
        sb.append(" bytes: ");
        sb.append(i7);
        sb.append(" (");
        long j8 = f35818d;
        sb.append((((long) i7) * j8) / j7);
        sb.append(" per hour), ");
        sb.append(str);
        sb.append(" events: ");
        sb.append(i8);
        sb.append(" (");
        sb.append((((long) i8) * j8) / j7);
        sb.append(" per hour)");
    }

    private final void l(String str, int i7) {
        y yVar = (y) this.f35840w.get(str);
        if (yVar == null) {
            yVar = y.f35817a;
        }
        this.f35840w.put(str, new a(yVar.a() + i7, yVar.b() + 1));
    }

    private final boolean m() {
        if (this.f35821c == Long.MAX_VALUE) {
            int i7 = this.f35824g.f35689a.f41821f;
            this.f35821c = this.f35819a.g().toEpochMilli() + TimeUnit.SECONDS.toMillis(this.f35824g.f35689a.f41823h);
            this.f35828k = this.f35824g.f35689a.f41822g * i7;
        }
        if (this.f35831n) {
            return false;
        }
        this.f35831n = true;
        return true;
    }

    private final boolean n(com.google.android.libraries.navigation.internal.di.o oVar) {
        return this.f35824g.f35689a.f41836u > 0 && !this.f35825h.e(oVar);
    }

    public final long a(long j7) {
        ar.k(this.f35820b != Long.MAX_VALUE);
        return this.f35820b + (j7 - this.f35827j);
    }

    /* JADX WARN: Code duplicated, block: B:158:0x03e6  */
    public final void b(final Runnable runnable, long j7) {
        int iO;
        boolean z6;
        boolean z7;
        if (runnable != null && !this.f35832o && this.f35831n && this.f35830m != Long.MIN_VALUE) {
            fe feVar = (fe) ff.f41870a.q();
            am amVarA = com.google.android.libraries.navigation.internal.adj.a.a(h());
            if (!feVar.f15117b.G()) {
                feVar.x();
            }
            ff ffVar = (ff) feVar.f15117b;
            amVarA.getClass();
            ffVar.f41873c = amVarA;
            ffVar.f41872b |= 1;
            int i7 = this.f35838u + this.f35833p.f35766f;
            if (!feVar.f15117b.G()) {
                feVar.x();
            }
            bi biVar = feVar.f15117b;
            ff ffVar2 = (ff) biVar;
            ffVar2.f41872b |= 2;
            ffVar2.f41874d = i7;
            int i8 = this.f35839v;
            if (!biVar.G()) {
                feVar.x();
            }
            bi biVar2 = feVar.f15117b;
            ff ffVar3 = (ff) biVar2;
            ffVar3.f41872b |= 4;
            ffVar3.f41875e = i8;
            int i9 = this.f35833p.f35765e;
            if (!biVar2.G()) {
                feVar.x();
            }
            ff ffVar4 = (ff) feVar.f15117b;
            ffVar4.f41872b |= 8;
            ffVar4.f41876f = i9;
            ff ffVar5 = (ff) feVar.v();
            cv cvVar = (cv) cx.f41661a.q();
            if (!cvVar.f15117b.G()) {
                cvVar.x();
            }
            cx cxVar = (cx) cvVar.f15117b;
            ffVar5.getClass();
            cxVar.f41665d = ffVar5;
            cxVar.f41664c = 23;
            i(cvVar, this.f35819a.c(), this.f35825h.d(), null, null);
            this.f35832o = true;
        }
        cs csVar = (cs) dh.f41692a.q();
        aa aaVar = this.f35824g;
        boolean z8 = aaVar.f35699k;
        eo eoVar = (eo) er.f41795a.q();
        String str = aaVar.f35695g;
        if (!eoVar.f15117b.G()) {
            eoVar.x();
        }
        er erVar = (er) eoVar.f15117b;
        str.getClass();
        erVar.f41797b |= 512;
        erVar.f41800e = str;
        boolean z9 = aaVar.f35700l;
        if (!eoVar.f15117b.G()) {
            eoVar.x();
        }
        er erVar2 = (er) eoVar.f15117b;
        erVar2.f41797b |= 4096;
        erVar2.f41802g = z9;
        int i10 = aaVar.f35702n;
        if (i10 != 0) {
            eq eqVarB = eq.b(i10 - 1);
            ar.q(eqVarB);
            if (!eoVar.f15117b.G()) {
                eoVar.x();
            }
            er erVar3 = (er) eoVar.f15117b;
            erVar3.f41803h = eqVarB.f41794e;
            erVar3.f41797b |= 8192;
        }
        if (z8) {
            long j8 = aaVar.f35690b;
            if (!eoVar.f15117b.G()) {
                eoVar.x();
            }
            er erVar4 = (er) eoVar.f15117b;
            erVar4.f41797b |= 1;
            erVar4.f41798c = j8;
        }
        String str2 = aaVar.f35692d;
        if (str2 != null && z8) {
            if (!eoVar.f15117b.G()) {
                eoVar.x();
            }
            er erVar5 = (er) eoVar.f15117b;
            erVar5.f41797b |= 2;
            erVar5.f41799d = str2;
        }
        synchronized (aaVar) {
            try {
                com.google.android.libraries.navigation.internal.yc.er erVar6 = aaVar.f35701m;
                if (erVar6 != null && !erVar6.isEmpty()) {
                    com.google.android.libraries.navigation.internal.yc.er erVar7 = aaVar.f35701m;
                    if (!eoVar.f15117b.G()) {
                        eoVar.x();
                    }
                    er erVar8 = (er) eoVar.f15117b;
                    bz bzVar = erVar8.f41801f;
                    if (!bzVar.c()) {
                        erVar8.f41801f = bi.y(bzVar);
                    }
                    com.google.android.libraries.navigation.internal.adh.b.n(erVar7, erVar8.f41801f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        er erVar9 = (er) eoVar.v();
        if (!csVar.f15117b.G()) {
            csVar.x();
        }
        dh dhVar = (dh) csVar.f15117b;
        erVar9.getClass();
        dhVar.f41695c = erVar9;
        dhVar.f41694b |= 1;
        nl nlVar = null;
        if (this.f35833p.f35764d.size() == 0) {
            z6 = false;
        } else {
            cy cyVar = (cy) da.f41676a.q();
            db dbVar = (db) dc.f41681a.q();
            i iVar = this.f35833p;
            List list = iVar.f35764d;
            iVar.f35764d = new ArrayList();
            iVar.f35762b.clear();
            iVar.f35763c.clear();
            if (!dbVar.f15117b.G()) {
                dbVar.x();
            }
            dc dcVar = (dc) dbVar.f15117b;
            bz bzVar2 = dcVar.f41683b;
            if (!bzVar2.c()) {
                dcVar.f41683b = bi.y(bzVar2);
            }
            com.google.android.libraries.navigation.internal.adh.b.n(list, dcVar.f41683b);
            if (!cyVar.f15117b.G()) {
                cyVar.x();
            }
            da daVar = (da) cyVar.f15117b;
            dc dcVar2 = (dc) dbVar.v();
            dcVar2.getClass();
            daVar.f41679c = dcVar2;
            daVar.f41678b = 1;
            da daVar2 = (da) cyVar.v();
            csVar.b(daVar2);
            int i11 = cz.f41669a;
            String strA = cz.a(i11);
            if (i11 == 0) {
                throw null;
            }
            if (daVar2.G()) {
                iO = daVar2.o(null);
                if (iO < 0) {
                    throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO, "serialized size must be non-negative, was "));
                }
            } else {
                int iO2 = daVar2.am & Integer.MAX_VALUE;
                if (iO2 == Integer.MAX_VALUE) {
                    iO2 = daVar2.o(null);
                    if (iO2 < 0) {
                        throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.b(iO2, "serialized size must be non-negative, was "));
                    }
                    daVar2.am = (daVar2.am & Integer.MIN_VALUE) | iO2;
                }
                iO = iO2;
            }
            l(strA, iO);
            z6 = true;
        }
        if (this.f35835r.size() != 0) {
            for (cx cxVar2 : this.f35835r) {
                cy cyVar2 = (cy) da.f41676a.q();
                if (!cyVar2.f15117b.G()) {
                    cyVar2.x();
                }
                da daVar3 = (da) cyVar2.f15117b;
                cxVar2.getClass();
                daVar3.f41679c = cxVar2;
                daVar3.f41678b = 2;
                csVar.a(cyVar2);
            }
            this.f35835r.clear();
            this.f35834q.f35706a = null;
        }
        for (cv cvVar2 : c.f35716a.a()) {
            ed edVar = ((cx) cvVar2.f15117b).f41667f;
            if (edVar == null) {
                edVar = ed.f15260a;
            }
            ed edVarB = com.google.android.libraries.navigation.internal.adj.d.b(a(com.google.android.libraries.navigation.internal.adj.d.a(edVar)));
            if (!cvVar2.f15117b.G()) {
                cvVar2.x();
            }
            cx cxVar3 = (cx) cvVar2.f15117b;
            edVarB.getClass();
            cxVar3.f41667f = edVarB;
            cxVar3.f41663b |= 2;
            cy cyVar3 = (cy) da.f41676a.q();
            if (!cyVar3.f15117b.G()) {
                cyVar3.x();
            }
            da daVar4 = (da) cyVar3.f15117b;
            cx cxVar4 = (cx) cvVar2.v();
            cxVar4.getClass();
            daVar4.f41679c = cxVar4;
            daVar4.f41678b = 2;
            csVar.a(cyVar3);
        }
        if (this.f35837t.size() != 0) {
            for (de deVar : this.f35837t) {
                cy cyVar4 = (cy) da.f41676a.q();
                if (!cyVar4.f15117b.G()) {
                    cyVar4.x();
                }
                da daVar5 = (da) cyVar4.f15117b;
                deVar.getClass();
                daVar5.f41679c = deVar;
                daVar5.f41678b = 4;
                csVar.a(cyVar4);
            }
            this.f35837t.clear();
        }
        if (((dh) csVar.f15117b).f41696d.size() != 0) {
            com.google.android.libraries.navigation.internal.abk.a aVar = (com.google.android.libraries.navigation.internal.abk.a) com.google.android.libraries.navigation.internal.abk.d.f10670a.q();
            if (this.f35836s.size() != 0) {
                for (com.google.android.libraries.navigation.internal.abk.c cVar : this.f35836s) {
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    com.google.android.libraries.navigation.internal.abk.d dVar = (com.google.android.libraries.navigation.internal.abk.d) aVar.f15117b;
                    cVar.getClass();
                    bz bzVar3 = dVar.f10672b;
                    if (!bzVar3.c()) {
                        dVar.f10672b = bi.y(bzVar3);
                    }
                    dVar.f10672b.add(cVar);
                }
                this.f35836s.clear();
            }
            ex exVar = this.f35824g.f35689a;
            boolean z10 = exVar.f41820e;
            if (exVar.f41819d) {
                int iA = ew.a(exVar.f41841z);
                if (iA == 0) {
                    iA = ew.f41811a;
                }
                if (iA == ew.f41812b && z6) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            } else {
                z7 = false;
            }
            int andIncrement = this.f35841x.getAndIncrement();
            if (!csVar.f15117b.G()) {
                csVar.x();
            }
            dh dhVar2 = (dh) csVar.f15117b;
            dhVar2.f41694b |= 2;
            dhVar2.f41697e = andIncrement;
            lh lhVar = (lh) li.f9310a.q();
            if (!lhVar.f15117b.G()) {
                lhVar.x();
            }
            bi biVar3 = lhVar.f15117b;
            li liVar = (li) biVar3;
            liVar.f9312b |= 1;
            liVar.f9315e = z10;
            aa aaVar2 = this.f35824g;
            if (!biVar3.G()) {
                lhVar.x();
            }
            boolean z11 = aaVar2.f35696h;
            bi biVar4 = lhVar.f15117b;
            li liVar2 = (li) biVar4;
            liVar2.f9312b = 4 | liVar2.f9312b;
            liVar2.f9316f = z11;
            long j9 = this.f35820b;
            if (!biVar4.G()) {
                lhVar.x();
            }
            bi biVar5 = lhVar.f15117b;
            li liVar3 = (li) biVar5;
            liVar3.f9312b |= 8;
            liVar3.f9317g = j9;
            int i12 = this.f35824g.f35689a.f41830o;
            if (!biVar5.G()) {
                lhVar.x();
            }
            bi biVar6 = lhVar.f15117b;
            li liVar4 = (li) biVar6;
            liVar4.f9312b |= 16;
            liVar4.f9318h = i12;
            boolean z12 = this.f35824g.f35689a.f41832q;
            if (!biVar6.G()) {
                lhVar.x();
            }
            bi biVar7 = lhVar.f15117b;
            li liVar5 = (li) biVar7;
            liVar5.f9312b |= 32;
            liVar5.f9319i = z12;
            boolean z13 = this.f35824g.f35689a.f41833r;
            if (!biVar7.G()) {
                lhVar.x();
            }
            li liVar6 = (li) lhVar.f15117b;
            liVar6.f9312b |= 64;
            liVar6.f9320j = z13;
            al alVarB = al.b(this.f35824g.f35689a.A);
            if (alVarB == null) {
                alVarB = al.DRIVE;
            }
            if (alVarB == al.TRANSIT) {
                if (!lhVar.f15117b.G()) {
                    lhVar.x();
                }
                li liVar7 = (li) lhVar.f15117b;
                liVar7.f9313c = 12;
                liVar7.f9314d = Boolean.TRUE;
            }
            nk nkVar = (nk) nl.f9481a.q();
            lc lcVar = (lc) lj.f9324a.q();
            ld ldVar = (ld) lg.f9302a.q();
            if (!ldVar.f15117b.G()) {
                ldVar.x();
            }
            bi biVar8 = ldVar.f15117b;
            lg lgVar = (lg) biVar8;
            lgVar.f9304b |= 1;
            lgVar.f9305c = z7;
            boolean z14 = this.f35824g.f35689a.f41834s;
            if (!biVar8.G()) {
                ldVar.x();
            }
            lg lgVar2 = (lg) ldVar.f15117b;
            lgVar2.f9304b |= 2;
            lgVar2.f9306d = z14;
            if (!lcVar.f15117b.G()) {
                lcVar.x();
            }
            lj ljVar = (lj) lcVar.f15117b;
            lg lgVar3 = (lg) ldVar.v();
            lgVar3.getClass();
            ljVar.f9328d = lgVar3;
            ljVar.f9326b |= 2;
            if (!lcVar.f15117b.G()) {
                lcVar.x();
            }
            lj ljVar2 = (lj) lcVar.f15117b;
            li liVar8 = (li) lhVar.v();
            liVar8.getClass();
            ljVar2.f9327c = liVar8;
            ljVar2.f9326b |= 1;
            if (!nkVar.f15117b.G()) {
                nkVar.x();
            }
            nl nlVar2 = (nl) nkVar.f15117b;
            lj ljVar3 = (lj) lcVar.v();
            ljVar3.getClass();
            nlVar2.f9484c = ljVar3;
            nlVar2.f9483b |= 1;
            if (!nkVar.f15117b.G()) {
                nkVar.x();
            }
            nl nlVar3 = (nl) nkVar.f15117b;
            dh dhVar3 = (dh) csVar.v();
            dhVar3.getClass();
            nlVar3.f9485d = dhVar3;
            nlVar3.f9483b = 2 | nlVar3.f9483b;
            nlVar = (nl) nkVar.v();
        }
        if (nlVar != null) {
            this.f35826i.e(nlVar);
            this.f35826i.i(j7, true);
        } else {
            this.f35826i.i(j7, false);
        }
        if (runnable != null) {
            com.google.android.libraries.navigation.internal.io.n.a(this.f35823f.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sm.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35815a.g(runnable);
                }
            }, this.f35824g.f35689a.D, TimeUnit.MILLISECONDS), this.f35823f);
        }
    }

    final void c(cv cvVar) {
        d(cvVar, null, false, null, null);
    }

    final void d(cv cvVar, Long l6, boolean z6, bd bdVar, bn bnVar) {
        if (!this.f35824g.f35689a.f41820e) {
            int i7 = ((cx) cvVar.f15117b).f41664c;
            return;
        }
        boolean z7 = true;
        if (!this.f35825h.d() && !z6) {
            z7 = false;
        }
        boolean z8 = z7;
        long jC = l6 == null ? this.f35819a.c() : l6.longValue();
        if (m()) {
            j(jC, z8);
        }
        i(cvVar, jC, z8, bdVar, bnVar);
        ex exVar = this.f35824g.f35689a;
        int i8 = exVar.f41821f;
        int i9 = exVar.f41831p * i8;
        if (i9 <= 0) {
            return;
        }
        long j7 = this.f35829l;
        if (j7 != Long.MIN_VALUE) {
            long j8 = jC - j7;
            long j9 = i9;
            if (j8 > j9) {
                int i10 = this.f35828k;
                if ((j7 + ((long) i10)) - jC > j9) {
                    long j10 = i8;
                    int i11 = ((int) (((j8 + j10) - 1) / j10)) * i8;
                    if (i11 < i10) {
                        this.f35828k = i11;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    final void e(com.google.android.libraries.navigation.internal.di.o oVar, boolean z6) {
        cl clVarA;
        ex exVar = this.f35824g.f35689a;
        if (exVar.f41820e || exVar.f41819d) {
            long jK = oVar.k();
            boolean zD = this.f35825h.d();
            if (m()) {
                j(jK, zD);
            }
            if (n(oVar)) {
                ex exVar2 = this.f35824g.f35689a;
                int i7 = exVar2.f41836u * exVar2.f41821f;
                if (i7 < this.f35828k) {
                    this.f35828k = i7;
                }
            }
            if ((!z6 || jK < this.f35829l) && jK < this.f35829l + ((long) this.f35828k)) {
                return;
            }
            int i8 = cz.f41669a;
            cz.a(i8);
            cl clVarA2 = null;
            if (i8 == 0) {
                throw null;
            }
            oVar.C();
            i iVar = this.f35833p;
            long jA = a(jK);
            com.google.android.libraries.navigation.internal.di.o oVar2 = oVar.f22712j;
            if (oVar.C() && oVar2 != null) {
                clVarA2 = iVar.a(cn.CLIENT_SNAPPED, zD, jA, oVar);
                clVarA = iVar.a(cn.RAW, zD, jA, oVar2);
            } else if (oVar.C()) {
                clVarA2 = iVar.a(cn.CLIENT_SNAPPED_ONLY, zD, jA, oVar);
                clVarA = null;
            } else {
                clVarA = iVar.a(cn.RAW_ONLY, zD, jA, oVar2 == null ? oVar : oVar2);
            }
            if (clVarA2 == null && clVarA != null) {
                iVar.b(clVarA);
            } else if (clVarA != null || clVarA2 == null) {
                ex exVar3 = iVar.f35761a.f35689a;
                if (exVar3.f41834s) {
                    if (!exVar3.f41832q && clVarA2 != null) {
                        iVar.b(clVarA2);
                    } else if (clVarA != null) {
                        iVar.b(clVarA);
                        iVar.b(clVarA2);
                    }
                } else if (!exVar3.f41833r && clVarA != null) {
                    iVar.b(clVarA);
                } else if (clVarA != null) {
                    iVar.b(clVarA);
                    iVar.b(clVarA2);
                }
            } else {
                iVar.b(clVarA2);
            }
            int i9 = this.f35824g.f35689a.f41821f;
            this.f35829l = jK - (jK % ((long) i9));
            this.f35828k = (n(oVar) ? this.f35824g.f35689a.f41836u : this.f35824g.f35689a.f41822g) * i9;
            this.f35830m = Math.max(this.f35830m, jK);
        }
    }

    final void f(boolean z6) {
        if (this.f35821c == Long.MAX_VALUE || this.f35822e.x(com.google.android.libraries.navigation.internal.hi.y.D, false)) {
            return;
        }
        long jA = a(this.f35819a.c());
        if (jA < this.f35821c && !z6) {
            this.f35826i.i(jA, false);
            return;
        }
        b(null, jA);
        this.f35821c = jA + TimeUnit.SECONDS.toMillis(this.f35824g.f35689a.f41823h);
    }

    public final synchronized void g(Runnable runnable) {
        try {
            ar.k(!this.f35842y);
            this.f35826i.h();
            StringBuilder sb = new StringBuilder();
            long jH = h();
            sb.append("session length: ");
            sb.append(TimeUnit.MILLISECONDS.toSeconds(jH));
            sb.append(bc.aH);
            this.f35826i.d(sb, jH);
            if (jH > 0) {
                i iVar = this.f35833p;
                k(sb, jH, "Location sample", iVar.f35766f, iVar.f35765e);
                k(sb, jH, "Client event", this.f35838u, this.f35839v);
                k(sb, jH, "Sensor observation event", 0, 0);
                for (Map.Entry entry : this.f35840w.entrySet()) {
                    k(sb, jH, (String) entry.getKey(), ((y) entry.getValue()).a(), ((y) entry.getValue()).b());
                }
            }
            runnable.run();
            this.f35842y = true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
