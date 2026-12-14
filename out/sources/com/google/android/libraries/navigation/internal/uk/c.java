package com.google.android.libraries.navigation.internal.uk;

import android.content.Context;
import android.util.LongSparseArray;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.abb.se;
import com.google.android.libraries.navigation.internal.abb.sf;
import com.google.android.libraries.navigation.internal.abd.ev;
import com.google.android.libraries.navigation.internal.abd.fa;
import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.acn.v;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.acr.aa;
import com.google.android.libraries.navigation.internal.acr.ac;
import com.google.android.libraries.navigation.internal.acr.ae;
import com.google.android.libraries.navigation.internal.acr.af;
import com.google.android.libraries.navigation.internal.acr.ag;
import com.google.android.libraries.navigation.internal.acr.ai;
import com.google.android.libraries.navigation.internal.acr.aj;
import com.google.android.libraries.navigation.internal.acr.u;
import com.google.android.libraries.navigation.internal.acr.w;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ys.p;
import com.google.android.libraries.navigation.internal.yv.cc;
import com.google.android.libraries.navigation.internal.yv.cd;
import com.google.android.libraries.navigation.internal.yv.cv;
import com.google.android.libraries.navigation.internal.yv.cx;
import j$.time.Instant;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.rt.a, com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f37548b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f37549c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.uk.c");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final al f37550d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f37551a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dq.c f37552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f37553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f37554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f37555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f37556i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.eg.h f37558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f37559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final br f37560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.eg.k f37561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Context f37562o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.he.f f37564q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f37565r;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Set f37563p = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LongSparseArray f37557j = new LongSparseArray();

    static {
        ak akVar = (ak) al.f13174a.q();
        int i7 = v.f13298e;
        if (!akVar.f15117b.G()) {
            akVar.x();
        }
        bi biVar = akVar.f15117b;
        al alVar = (al) biVar;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        alVar.f13182h = i8;
        alVar.f13176b |= 65536;
        int i9 = p.f40874w.f40853a;
        if (!biVar.G()) {
            akVar.x();
        }
        bi biVar2 = akVar.f15117b;
        al alVar2 = (al) biVar2;
        alVar2.f13176b |= 64;
        alVar2.f13179e = i9;
        if (!biVar2.G()) {
            akVar.x();
        }
        al alVar3 = (al) akVar.f15117b;
        alVar3.f13176b |= 512;
        alVar3.f13180f = true;
        f37550d = (al) akVar.v();
    }

    public c(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.dq.c cVar, Executor executor, com.google.android.libraries.navigation.internal.he.f fVar, com.google.android.libraries.navigation.internal.eg.h hVar, n nVar, int i7, com.google.android.libraries.navigation.internal.hi.d dVar2, br brVar, com.google.android.libraries.navigation.internal.eg.k kVar, Context context) {
        this.f37555h = executor;
        this.f37552e = cVar;
        this.f37553f = dVar;
        this.f37554g = bVar;
        this.f37556i = eVar;
        this.f37564q = fVar;
        this.f37558k = hVar;
        this.f37551a = nVar;
        this.f37565r = i7;
        this.f37559l = dVar2;
        this.f37560m = brVar;
        this.f37561n = kVar;
        this.f37562o = context;
    }

    private final sf i(se seVar) {
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f37559l;
        if (dVar != null) {
            int i7 = this.f37565r;
            boolean z6 = i7 == u.f14693h;
            if (i7 == 0) {
                throw null;
            }
            if (z6) {
                long jB = dVar.b(y.bf, 0L);
                if (jB != 0) {
                    com.google.android.libraries.navigation.internal.acu.a aVar = (com.google.android.libraries.navigation.internal.acu.a) com.google.android.libraries.navigation.internal.acu.b.f14739a.q();
                    String strValueOf = String.valueOf(jB);
                    if (!aVar.f15117b.G()) {
                        aVar.x();
                    }
                    com.google.android.libraries.navigation.internal.acu.b bVar = (com.google.android.libraries.navigation.internal.acu.b) aVar.f15117b;
                    strValueOf.getClass();
                    bVar.f14741b = 1 | bVar.f14741b;
                    bVar.f14742c = strValueOf;
                    if (!seVar.f15117b.G()) {
                        seVar.x();
                    }
                    sf sfVar = (sf) seVar.f15117b;
                    com.google.android.libraries.navigation.internal.acu.b bVar2 = (com.google.android.libraries.navigation.internal.acu.b) aVar.v();
                    sf sfVar2 = sf.f9844a;
                    bVar2.getClass();
                    sfVar.f9855k = bVar2;
                    sfVar.f9846b |= 512;
                }
            }
        }
        return (sf) seVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        this.f37557j.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.rt.a
    public final void c(z zVar, com.google.android.libraries.navigation.internal.acr.y yVar) {
        fa faVarF = this.f37558k.f(this.f37553f.u().f(), yVar);
        if (faVarF == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.eg.h hVar = this.f37558k;
        int iA = ev.a(faVarF.f10335h);
        if (iA == 0) {
            iA = ev.f10285a;
        }
        Integer numM = hVar.m(iA);
        if (numM != null) {
            int i7 = faVarF.f10329b;
            if ((i7 & 4) == 0 || (i7 & 8) == 0) {
                return;
            }
            this.f37556i.a(new com.google.android.libraries.navigation.internal.ul.b(zVar, new com.google.android.libraries.navigation.internal.un.a(faVarF.f10331d, faVarF.f10332e), this.f37562o.getResources().getString(numM.intValue())));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rt.a
    public final void d(z zVar, com.google.android.libraries.navigation.internal.acr.y yVar, Float f7, String str, boolean z6) {
        if (this.f37558k.f(this.f37553f.u().f(), yVar) == null) {
            return;
        }
        if (com.google.android.libraries.navigation.internal.acr.y.INCIDENT_SUSPECTED_CLOSURE.equals(yVar)) {
            this.f37556i.a(new com.google.android.libraries.navigation.internal.rx.c());
            return;
        }
        com.google.android.libraries.navigation.internal.he.f fVar = this.f37564q;
        ag agVar = (ag) aj.f14578a.q();
        int i7 = ai.f14575b;
        if (!agVar.f15117b.G()) {
            agVar.x();
        }
        aj ajVar = (aj) agVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        ajVar.f14581c = i8;
        ajVar.f14580b |= 1;
        if (!Float.isNaN(f7.floatValue())) {
            float fFloatValue = f7.floatValue();
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            aj ajVar2 = (aj) agVar.f15117b;
            ajVar2.f14580b |= 2;
            ajVar2.f14582d = fFloatValue;
        }
        if (str != null) {
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            aj ajVar3 = (aj) agVar.f15117b;
            ajVar3.f14580b |= 4;
            ajVar3.f14583e = str;
        }
        com.google.android.libraries.navigation.internal.acr.z zVar2 = (com.google.android.libraries.navigation.internal.acr.z) com.google.android.libraries.navigation.internal.acr.ak.f14584a.q();
        com.google.android.libraries.navigation.internal.acr.i iVar = (com.google.android.libraries.navigation.internal.acr.i) com.google.android.libraries.navigation.internal.acr.j.f14615a.q();
        double dB = zVar.b();
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.acr.j jVar = (com.google.android.libraries.navigation.internal.acr.j) iVar.f15117b;
        jVar.f14617b |= 1;
        jVar.f14618c = dB;
        double d7 = zVar.d();
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.acr.j jVar2 = (com.google.android.libraries.navigation.internal.acr.j) iVar.f15117b;
        jVar2.f14617b |= 2;
        jVar2.f14619d = d7;
        if (!zVar2.f15117b.G()) {
            zVar2.x();
        }
        com.google.android.libraries.navigation.internal.acr.ak akVar = (com.google.android.libraries.navigation.internal.acr.ak) zVar2.f15117b;
        com.google.android.libraries.navigation.internal.acr.j jVar3 = (com.google.android.libraries.navigation.internal.acr.j) iVar.v();
        jVar3.getClass();
        bz bzVar = akVar.f14587c;
        if (!bzVar.c()) {
            akVar.f14587c = bi.y(bzVar);
        }
        akVar.f14587c.add(jVar3);
        if (!zVar2.f15117b.G()) {
            zVar2.x();
        }
        com.google.android.libraries.navigation.internal.acr.ak akVar2 = (com.google.android.libraries.navigation.internal.acr.ak) zVar2.f15117b;
        aj ajVar4 = (aj) agVar.v();
        ajVar4.getClass();
        akVar2.f14589e = ajVar4;
        akVar2.f14586b |= 32;
        switch (yVar.ordinal()) {
            case 2:
            case 3:
            case 6:
            case 9:
            case 10:
            case 11:
            case 12:
                break;
            case 4:
                aa aaVar = (aa) af.f14568a.q();
                int i9 = ac.f14561b;
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                bi biVar = aaVar.f15117b;
                af afVar = (af) biVar;
                int i10 = i9 - 1;
                if (i9 == 0) {
                    throw null;
                }
                afVar.f14571c = i10;
                afVar.f14570b |= 1;
                int i11 = ae.f14566c;
                if (!biVar.G()) {
                    aaVar.x();
                }
                af afVar2 = (af) aaVar.f15117b;
                int i12 = i11 - 1;
                if (i11 == 0) {
                    throw null;
                }
                afVar2.f14572d = i12;
                afVar2.f14570b |= 2;
                if (!zVar2.f15117b.G()) {
                    zVar2.x();
                }
                com.google.android.libraries.navigation.internal.acr.ak akVar3 = (com.google.android.libraries.navigation.internal.acr.ak) zVar2.f15117b;
                af afVar3 = (af) aaVar.v();
                afVar3.getClass();
                akVar3.f14588d = afVar3;
                akVar3.f14586b |= 16;
                break;
                break;
            case 5:
            case 13:
                aa aaVar2 = (aa) af.f14568a.q();
                int i13 = ac.f14561b;
                if (!aaVar2.f15117b.G()) {
                    aaVar2.x();
                }
                bi biVar2 = aaVar2.f15117b;
                af afVar4 = (af) biVar2;
                int i14 = i13 - 1;
                if (i13 == 0) {
                    throw null;
                }
                afVar4.f14571c = i14;
                afVar4.f14570b |= 1;
                int i15 = ae.f14565b;
                if (!biVar2.G()) {
                    aaVar2.x();
                }
                af afVar5 = (af) aaVar2.f15117b;
                int i16 = i15 - 1;
                if (i15 == 0) {
                    throw null;
                }
                afVar5.f14572d = i16;
                afVar5.f14570b |= 2;
                if (!zVar2.f15117b.G()) {
                    zVar2.x();
                }
                com.google.android.libraries.navigation.internal.acr.ak akVar4 = (com.google.android.libraries.navigation.internal.acr.ak) zVar2.f15117b;
                af afVar6 = (af) aaVar2.v();
                afVar6.getClass();
                akVar4.f14588d = afVar6;
                akVar4.f14586b |= 16;
                break;
                break;
            case 7:
            case 8:
            default:
                throw new IllegalArgumentException("UserIncidentType");
        }
        int i17 = z6 ? com.google.android.libraries.navigation.internal.acz.c.f14916b : com.google.android.libraries.navigation.internal.acz.c.f14917c;
        se seVar = (se) sf.f9844a.q();
        al alVar = f37550d;
        if (!seVar.f15117b.G()) {
            seVar.x();
        }
        sf sfVar = (sf) seVar.f15117b;
        alVar.getClass();
        sfVar.f9847c = alVar;
        sfVar.f9846b |= 1;
        Instant instantG = this.f37554g.g();
        int i18 = com.google.android.libraries.navigation.internal.zc.b.f42275a;
        long jB = instantG.getEpochSecond() < -9223372036854L ? com.google.android.libraries.navigation.internal.yy.g.b(com.google.android.libraries.navigation.internal.yy.g.c(instantG.getEpochSecond() + 1, 1000000L), (instantG.getNano() / 1000) - 1000000) : com.google.android.libraries.navigation.internal.yy.g.b(com.google.android.libraries.navigation.internal.yy.g.c(instantG.getEpochSecond(), 1000000L), instantG.getNano() / 1000);
        if (!seVar.f15117b.G()) {
            seVar.x();
        }
        bi biVar3 = seVar.f15117b;
        sf sfVar2 = (sf) biVar3;
        sfVar2.f9846b |= 32;
        sfVar2.f9852h = jB;
        int i19 = w.f14697b;
        if (!biVar3.G()) {
            seVar.x();
        }
        bi biVar4 = seVar.f15117b;
        sf sfVar3 = (sf) biVar4;
        int i20 = i19 - 1;
        if (i19 == 0) {
            throw null;
        }
        sfVar3.f9848d = i20;
        sfVar3.f9846b |= 2;
        int i21 = this.f37565r;
        if (!biVar4.G()) {
            seVar.x();
        }
        bi biVar5 = seVar.f15117b;
        sf sfVar4 = (sf) biVar5;
        int i22 = i21 - 1;
        if (i21 == 0) {
            throw null;
        }
        sfVar4.f9849e = i22;
        sfVar4.f9846b |= 4;
        if (!biVar5.G()) {
            seVar.x();
        }
        bi biVar6 = seVar.f15117b;
        sf sfVar5 = (sf) biVar6;
        sfVar5.f9850f = yVar.f14728x;
        sfVar5.f9846b |= 8;
        if (!biVar6.G()) {
            seVar.x();
        }
        sf sfVar6 = (sf) seVar.f15117b;
        com.google.android.libraries.navigation.internal.acr.ak akVar5 = (com.google.android.libraries.navigation.internal.acr.ak) zVar2.v();
        akVar5.getClass();
        sfVar6.f9853i = akVar5;
        sfVar6.f9846b |= 64;
        com.google.android.libraries.navigation.internal.acz.a aVar = (com.google.android.libraries.navigation.internal.acz.a) com.google.android.libraries.navigation.internal.acz.d.f14919a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.acz.d dVar = (com.google.android.libraries.navigation.internal.acz.d) aVar.f15117b;
        int i23 = i17 - 1;
        if (i17 == 0) {
            throw null;
        }
        dVar.f14922c = i23;
        dVar.f14921b |= 1;
        if (!seVar.f15117b.G()) {
            seVar.x();
        }
        sf sfVar7 = (sf) seVar.f15117b;
        com.google.android.libraries.navigation.internal.acz.d dVar2 = (com.google.android.libraries.navigation.internal.acz.d) aVar.v();
        dVar2.getClass();
        sfVar7.f9854j = dVar2;
        sfVar7.f9846b |= 256;
        fVar.a(i(seVar), new b(this, yVar), this.f37555h);
    }

    @Override // com.google.android.libraries.navigation.internal.rt.a
    public final boolean e(long j7) {
        return this.f37557j.get(j7) != null;
    }

    @Override // com.google.android.libraries.navigation.internal.rt.a
    public final boolean f(com.google.android.libraries.navigation.internal.sx.d dVar) {
        if (!dVar.B()) {
            return false;
        }
        boolean z6 = this.f37553f.u().i() || dm.INCIDENT_SPEED_LIMIT.equals(dVar.m());
        br brVar = this.f37560m;
        if (brVar != null) {
            return ((Boolean) brVar.a()).booleanValue() && z6;
        }
        com.google.android.libraries.navigation.internal.dq.c cVar = this.f37552e;
        cVar.c();
        cVar.a();
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.rt.a
    public final void g(long j7, com.google.android.libraries.navigation.internal.acr.y yVar, int i7, long j8, List list, boolean z6, an anVar) {
        int i8;
        if (i7 == w.f14701f && !list.isEmpty()) {
            this.f37556i.a(new com.google.android.libraries.navigation.internal.rx.a(er.o(list)));
        }
        if (i7 == w.f14696a) {
            throw new IllegalArgumentException("Unsupported UserIncidentReportType.");
        }
        this.f37557j.put(j7, Long.valueOf(j8));
        Iterator it = this.f37563p.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        if (anVar.g()) {
            i8 = ((Boolean) anVar.c()).booleanValue() ? com.google.android.libraries.navigation.internal.acz.c.f14916b : com.google.android.libraries.navigation.internal.acz.c.f14917c;
        } else {
            i8 = com.google.android.libraries.navigation.internal.acz.c.f14915a;
        }
        se seVar = (se) sf.f9844a.q();
        al alVar = f37550d;
        if (!seVar.f15117b.G()) {
            seVar.x();
        }
        sf sfVar = (sf) seVar.f15117b;
        alVar.getClass();
        sfVar.f9847c = alVar;
        sfVar.f9846b |= 1;
        if (!seVar.f15117b.G()) {
            seVar.x();
        }
        bi biVar = seVar.f15117b;
        sf sfVar2 = (sf) biVar;
        int i9 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        sfVar2.f9848d = i9;
        sfVar2.f9846b |= 2;
        int i10 = this.f37565r;
        if (!biVar.G()) {
            seVar.x();
        }
        bi biVar2 = seVar.f15117b;
        sf sfVar3 = (sf) biVar2;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        sfVar3.f9849e = i11;
        sfVar3.f9846b |= 4;
        if (!biVar2.G()) {
            seVar.x();
        }
        bi biVar3 = seVar.f15117b;
        sf sfVar4 = (sf) biVar3;
        sfVar4.f9850f = yVar.f14728x;
        sfVar4.f9846b |= 8;
        if (!biVar3.G()) {
            seVar.x();
        }
        sf sfVar5 = (sf) seVar.f15117b;
        sfVar5.f9846b |= 16;
        sfVar5.f9851g = j7;
        com.google.android.libraries.navigation.internal.acz.a aVar = (com.google.android.libraries.navigation.internal.acz.a) com.google.android.libraries.navigation.internal.acz.d.f14919a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.acz.d dVar = (com.google.android.libraries.navigation.internal.acz.d) aVar.f15117b;
        int i12 = i8 - 1;
        if (i8 == 0) {
            throw null;
        }
        dVar.f14922c = i12;
        dVar.f14921b |= 1;
        if (!seVar.f15117b.G()) {
            seVar.x();
        }
        sf sfVar6 = (sf) seVar.f15117b;
        com.google.android.libraries.navigation.internal.acz.d dVar2 = (com.google.android.libraries.navigation.internal.acz.d) aVar.v();
        dVar2.getClass();
        sfVar6.f9854j = dVar2;
        sfVar6.f9846b |= 256;
        this.f37564q.a(i(seVar), new a(this, z6, i7, yVar), this.f37555h);
    }

    public final void h(int i7, com.google.android.libraries.navigation.internal.acr.y yVar) {
        cv cvVar = (cv) cx.f41661a.q();
        cc ccVar = (cc) cd.f41585a.q();
        if (!ccVar.f15117b.G()) {
            ccVar.x();
        }
        bi biVar = ccVar.f15117b;
        cd cdVar = (cd) biVar;
        cdVar.f41588c = yVar.f14728x;
        cdVar.f41587b |= 1;
        if (!biVar.G()) {
            ccVar.x();
        }
        cd cdVar2 = (cd) ccVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        cdVar2.f41589d = i8;
        cdVar2.f41587b |= 2;
        if (!cvVar.f15117b.G()) {
            cvVar.x();
        }
        cx cxVar = (cx) cvVar.f15117b;
        cd cdVar3 = (cd) ccVar.v();
        cdVar3.getClass();
        cxVar.f41665d = cdVar3;
        cxVar.f41664c = 32;
        this.f37556i.a(new com.google.android.libraries.navigation.internal.sk.d((cx) cvVar.v()));
    }
}
