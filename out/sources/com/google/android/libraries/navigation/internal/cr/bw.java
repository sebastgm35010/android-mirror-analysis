package com.google.android.libraries.navigation.internal.cr;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.cq;
import com.google.android.libraries.navigation.internal.ace.cr;
import com.google.android.libraries.navigation.internal.ace.cw;
import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.da;
import com.google.android.libraries.navigation.internal.ace.db;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aef.kn;
import com.google.android.libraries.navigation.internal.aef.ko;
import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.au f21721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f21722b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f21723c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f21724d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final er f21725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final er f21726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f21727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.ag f21728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nt.l f21729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f21730j;

    public bw(er erVar, er erVar2, com.google.android.libraries.navigation.internal.ya.an anVar, com.google.android.libraries.navigation.internal.nu.ag agVar, com.google.android.libraries.navigation.internal.nu.au auVar, boolean z6) {
        this.f21725e = erVar;
        this.f21726f = erVar2;
        this.f21727g = anVar;
        this.f21728h = agVar;
        this.f21721a = auVar;
        this.f21729i = new com.google.android.libraries.navigation.internal.nt.j(auVar);
        this.f21730j = z6;
    }

    static fy a(ko koVar) {
        fv fvVar = (fv) fy.f12099a.q();
        da daVar = (da) db.f11764a.q();
        eh ehVar = (eh) em.f11905a.q();
        cq cqVar = (cq) cr.f11706a.q();
        String str = koVar.f17443l;
        if (!cqVar.f15117b.G()) {
            cqVar.x();
        }
        cr crVar = (cr) cqVar.f15117b;
        str.getClass();
        crVar.f11708b |= 1;
        crVar.f11709c = str;
        if (!cqVar.f15117b.G()) {
            cqVar.x();
        }
        cr crVar2 = (cr) cqVar.f15117b;
        crVar2.f11708b |= 8;
        crVar2.f11712f = 4;
        ehVar.c(cqVar);
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        db dbVar = (db) daVar.f15117b;
        em emVar = (em) ehVar.v();
        emVar.getClass();
        dbVar.f11769e = emVar;
        dbVar.f11766b |= 4;
        fvVar.c(daVar);
        return (fy) fvVar.v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void d(com.google.android.libraries.navigation.internal.nt.h hVar, com.google.android.libraries.navigation.internal.nt.l lVar, p pVar) {
        int i7;
        int iA = pVar.a().a() != 0 ? pVar.a().a() : 168;
        int iB = pVar.a().b() != 0 ? pVar.a().b() : 166;
        dw dwVarB = hVar.b();
        com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.f fVarA = com.google.android.libraries.navigation.internal.nw.k.a(pVar.a().d());
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        fVarA.getClass();
        dVar.f11759c = fVarA;
        dVar.f11758b |= 1;
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar = (ed) dwVarB.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
        ed edVar2 = ed.f11866a;
        dVar2.getClass();
        edVar.f11871e = dVar2;
        edVar.f11868b |= 8;
        dq dqVar = (dq) dt.f11815a.q();
        dqVar.d(hVar.a(lVar.e(iA)));
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar3 = (ed) dwVarB.f15117b;
        dt dtVar = (dt) dqVar.v();
        dtVar.getClass();
        edVar3.f11869c = dtVar;
        edVar3.f11868b |= 1;
        String strE = pVar.a().e();
        List listA = com.google.android.libraries.navigation.internal.zm.a.a(strE);
        if (listA.size() <= 2) {
            i7 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = com.google.android.libraries.navigation.internal.ya.bp.f39507a.g(strE).iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            ArrayList arrayList2 = new ArrayList();
            for (String string : strArr) {
                if (string.length() > 20) {
                    StringBuilder sb = new StringBuilder();
                    int length = 0;
                    for (String str : com.google.android.libraries.navigation.internal.ya.bp.f39508b.g(string)) {
                        if (length == 0) {
                            length = str.length();
                        } else {
                            length = length + str.length() + 1;
                            if (length <= 20) {
                                sb.append(' ');
                            } else {
                                sb.append('\n');
                                length = str.length();
                            }
                        }
                        sb.append(str);
                    }
                    string = sb.toString();
                }
                arrayList2.add(string);
            }
            String[] strArrSplit = com.google.android.libraries.navigation.internal.ya.ah.e('\n').f(arrayList2).split("\n");
            StringBuilder sb2 = new StringBuilder();
            for (int i8 = 0; i8 < strArrSplit.length && i8 < 2; i8++) {
                sb2.append(strArrSplit[i8]);
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            listA = com.google.android.libraries.navigation.internal.zm.a.a(sb2.toString());
            if (listA.size() > 2) {
                listA = Arrays.asList(strArrSplit).subList(0, 2);
            }
            if (listA.isEmpty()) {
                i7 = 0;
            } else {
                int iMin = Math.min(2, listA.size()) - 1;
                String strSubstring = (String) listA.get(iMin);
                StringBuilder sb3 = new StringBuilder();
                if (strSubstring.length() <= 1 || strSubstring.length() != 20) {
                    i7 = 0;
                } else {
                    i7 = 0;
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                sb3.append(strSubstring);
                sb3.append((char) 8230);
                listA.set(iMin, sb3.toString());
            }
        }
        Object objE = lVar.e(iB);
        dq dqVar2 = (dq) dt.f11815a.q();
        int i9 = i7;
        while (i9 < listA.size()) {
            Cdo cdoA = hVar.a(objE);
            String str2 = (String) listA.get(i9);
            if (!cdoA.f15117b.G()) {
                cdoA.x();
            }
            dp dpVar = (dp) cdoA.f15117b;
            dp dpVar2 = dp.f11800a;
            str2.getClass();
            dpVar.f11802b |= 1;
            dpVar.f11803c = str2;
            boolean z6 = i9 > 0 ? 1 : i7;
            if (!cdoA.f15117b.G()) {
                cdoA.x();
            }
            dp dpVar3 = (dp) cdoA.f15117b;
            dpVar3.f11802b |= 32;
            dpVar3.f11808h = z6;
            dqVar2.d(cdoA);
            i9++;
        }
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar4 = (ed) dwVarB.f15117b;
        dt dtVar2 = (dt) dqVar2.v();
        dtVar2.getClass();
        edVar4.f11870d = dtVar2;
        edVar4.f11868b |= 2;
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.V;
        cw cwVar = (cw) cx.f11733a.q();
        String strE2 = pVar.a().e();
        if (!cwVar.f15117b.G()) {
            cwVar.x();
        }
        cx cxVar = (cx) cwVar.f15117b;
        strE2.getClass();
        cxVar.f11735b |= 512;
        cxVar.f11742i = strE2;
        long j7 = pVar.a().c().f3755b;
        if (!cwVar.f15117b.G()) {
            cwVar.x();
        }
        cx cxVar2 = (cx) cwVar.f15117b;
        cxVar2.f11735b |= 16;
        cxVar2.f11739f = j7;
        long j8 = pVar.a().c().f3756c;
        if (!cwVar.f15117b.G()) {
            cwVar.x();
        }
        cx cxVar3 = (cx) cwVar.f15117b;
        cxVar3.f11735b |= 32;
        cxVar3.f11740g = j8;
        dwVarB.E(bhVar, (cx) cwVar.v());
        com.google.android.libraries.navigation.internal.acj.v vVarB = com.google.android.libraries.navigation.internal.qv.c.b(dwVarB);
        if (!vVarB.f15117b.G()) {
            vVarB.x();
        }
        com.google.android.libraries.navigation.internal.acj.x xVar = (com.google.android.libraries.navigation.internal.acj.x) vVarB.f15117b;
        com.google.android.libraries.navigation.internal.acj.x xVar2 = com.google.android.libraries.navigation.internal.acj.x.f13031a;
        xVar.f13033b |= 256;
        xVar.f13042k = true;
        dwVarB.E(com.google.android.libraries.navigation.internal.acj.k.f12999a, (com.google.android.libraries.navigation.internal.acj.x) vVarB.v());
        dwVarB.E(com.google.android.libraries.navigation.internal.acj.k.f13001c, com.google.android.libraries.navigation.internal.qv.c.f33897a);
        if (pVar.b() == com.google.android.libraries.navigation.internal.zp.l.TURN) {
            if (!dwVarB.f15117b.G()) {
                dwVarB.x();
            }
            ed edVar5 = (ed) dwVarB.f15117b;
            edVar5.f11868b |= 512;
            edVar5.f11876j = 88;
        } else {
            if (!dwVarB.f15117b.G()) {
                dwVarB.x();
            }
            ed edVar6 = (ed) dwVarB.f15117b;
            edVar6.f11868b |= 512;
            edVar6.f11876j = 112;
        }
        if (pVar.c()) {
            if (!dwVarB.f15117b.G()) {
                dwVarB.x();
            }
            ed edVar7 = (ed) dwVarB.f15117b;
            edVar7.f11868b |= 128;
            edVar7.f11874h = 17;
        }
    }

    private static void e(com.google.android.libraries.navigation.internal.nt.h hVar, ko koVar, Object obj) {
        com.google.android.libraries.navigation.internal.aeg.z zVar = koVar.f17437f;
        if (zVar == null) {
            zVar = com.google.android.libraries.navigation.internal.aeg.z.f18100a;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVarW = com.google.android.libraries.geo.mapcore.api.model.z.w(zVar.f18103c, zVar.f18104d);
        com.google.android.libraries.navigation.internal.yc.g gVar = com.google.android.libraries.navigation.internal.sx.e.f36244c.f39918b;
        kn knVarB = kn.b(koVar.f17435d);
        if (knVarB == null) {
            knVarB = kn.INCIDENT_OTHER;
        }
        dm dmVar = (dm) gVar.get(knVarB);
        com.google.android.libraries.navigation.internal.ya.ar.q(dmVar);
        dw dwVarB = hVar.b();
        com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.f fVarA = com.google.android.libraries.navigation.internal.nw.k.a(zVarW);
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        fVarA.getClass();
        dVar.f11759c = fVarA;
        dVar.f11758b |= 1;
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar = (ed) dwVarB.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
        ed edVar2 = ed.f11866a;
        dVar2.getClass();
        edVar.f11871e = dVar2;
        edVar.f11868b |= 8;
        dq dqVar = (dq) dt.f11815a.q();
        dqVar.d(hVar.a(obj));
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar3 = (ed) dwVarB.f15117b;
        dt dtVar = (dt) dqVar.v();
        dtVar.getClass();
        edVar3.f11869c = dtVar;
        edVar3.f11868b |= 1;
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar4 = (ed) dwVarB.f15117b;
        edVar4.f11868b |= 128;
        edVar4.f11874h = 1;
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.V;
        cw cwVar = (cw) cx.f11733a.q();
        String str = koVar.f17445n;
        if (!cwVar.f15117b.G()) {
            cwVar.x();
        }
        cx cxVar = (cx) cwVar.f15117b;
        str.getClass();
        cxVar.f11735b |= 512;
        cxVar.f11742i = str;
        dwVarB.E(bhVar, (cx) cwVar.v());
        com.google.android.libraries.navigation.internal.adh.bh bhVar2 = com.google.android.libraries.navigation.internal.ace.bh.N;
        com.google.android.libraries.navigation.internal.acd.m mVar = (com.google.android.libraries.navigation.internal.acd.m) com.google.android.libraries.navigation.internal.acd.n.f11450a.q();
        com.google.android.libraries.navigation.internal.ys.cf cfVar = (com.google.android.libraries.navigation.internal.ys.cf) com.google.android.libraries.navigation.internal.sx.e.f36243b.get(dmVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(cfVar);
        int iA = cfVar.a();
        if (!mVar.f15117b.G()) {
            mVar.x();
        }
        com.google.android.libraries.navigation.internal.acd.n nVar = (com.google.android.libraries.navigation.internal.acd.n) mVar.f15117b;
        nVar.f11452b |= 8;
        nVar.f11454d = iA;
        dwVarB.E(bhVar2, (com.google.android.libraries.navigation.internal.acd.n) mVar.v());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void b() {
        com.google.android.libraries.navigation.internal.oc.k iVar;
        com.google.android.libraries.navigation.internal.oc.k iVar2;
        int i7 = 0;
        while (true) {
            try {
                er erVar = this.f21725e;
                if (i7 >= ((lr) erVar).f40144c) {
                    break;
                }
                ko koVar = (ko) erVar.get(i7);
                List list = this.f21723c;
                boolean z6 = this.f21730j;
                jn jnVar = jn.WORLD_ENCODING_LAT_LNG_E7;
                if (z6) {
                    com.google.android.libraries.navigation.internal.qm.c cVar = new com.google.android.libraries.navigation.internal.qm.c(a(koVar));
                    com.google.android.libraries.navigation.internal.oc.g gVar = (com.google.android.libraries.navigation.internal.oc.g) this.f21727g.c();
                    com.google.android.libraries.navigation.internal.oc.e eVarB = com.google.android.libraries.navigation.internal.oc.f.b();
                    eVarB.b(jnVar);
                    com.google.android.libraries.navigation.internal.nt.h hVarE = com.google.android.libraries.navigation.internal.nt.h.e(gVar, null, eVarB.a());
                    e(hVarE, koVar, cVar);
                    iVar2 = (com.google.android.libraries.navigation.internal.oc.k) hVarE.d();
                } else {
                    com.google.android.libraries.navigation.internal.nu.an anVarC = ((com.google.android.libraries.navigation.internal.nt.j) this.f21729i).c(a(koVar));
                    this.f21722b.add(anVarC);
                    com.google.android.libraries.navigation.internal.nt.h hVarF = com.google.android.libraries.navigation.internal.nt.h.f(null);
                    e(hVarF, koVar, anVarC);
                    com.google.android.libraries.navigation.internal.ow.ah ahVarN = ((di) this.f21728h).n(((com.google.android.libraries.navigation.internal.nt.e) hVarF).d(), jnVar);
                    ahVarN.p();
                    iVar2 = new com.google.android.libraries.navigation.internal.nt.i(ahVarN, this.f21728h);
                }
                list.add(iVar2);
                i7++;
            } catch (Throwable th) {
                throw th;
            }
        }
        er erVar2 = this.f21726f;
        for (int i8 = 0; i8 < ((lr) erVar2).f40144c; i8++) {
            p pVar = (p) erVar2.get(i8);
            if (pVar.c()) {
                List list2 = this.f21723c;
                boolean z7 = this.f21730j;
                jn jnVar2 = jn.WORLD_ENCODING_LAT_LNG_E7;
                if (z7) {
                    com.google.android.libraries.navigation.internal.oc.g gVar2 = (com.google.android.libraries.navigation.internal.oc.g) this.f21727g.c();
                    com.google.android.libraries.navigation.internal.qm.e eVarD = com.google.android.libraries.navigation.internal.qm.e.d(ev.LEGEND_STYLE_MICRO_LANDMARK_LABEL_LAYOUT);
                    com.google.android.libraries.navigation.internal.oc.e eVarB2 = com.google.android.libraries.navigation.internal.oc.f.b();
                    eVarB2.b(jnVar2);
                    com.google.android.libraries.navigation.internal.nt.h hVarE2 = com.google.android.libraries.navigation.internal.nt.h.e(gVar2, eVarD, eVarB2.a());
                    d(hVarE2, com.google.android.libraries.navigation.internal.nt.l.f29464a, pVar);
                    iVar = (com.google.android.libraries.navigation.internal.oc.k) hVarE2.d();
                } else {
                    com.google.android.libraries.navigation.internal.nt.h hVarF2 = com.google.android.libraries.navigation.internal.nt.h.f(this.f21721a.f(ev.LEGEND_STYLE_MICRO_LANDMARK_LABEL_LAYOUT));
                    d(hVarF2, this.f21729i, pVar);
                    com.google.android.libraries.navigation.internal.ow.ah ahVarN2 = ((di) this.f21728h).n(((com.google.android.libraries.navigation.internal.nt.e) hVarF2).d(), jnVar2);
                    ahVarN2.p();
                    iVar = new com.google.android.libraries.navigation.internal.nt.i(ahVarN2, this.f21728h);
                }
                list2.add(iVar);
            }
        }
    }

    public final void c() {
        er erVarO;
        synchronized (this) {
            erVarO = er.o(this.f21724d);
            this.f21724d.clear();
        }
        int size = erVarO.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((com.google.android.libraries.navigation.internal.oc.k) erVarO.get(i7)).a();
        }
        synchronized (this) {
            this.f21723c.addAll(erVarO);
        }
    }
}
