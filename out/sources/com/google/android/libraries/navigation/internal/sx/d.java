package com.google.android.libraries.navigation.internal.sx;

import com.google.android.libraries.navigation.internal.acn.ai;
import com.google.android.libraries.navigation.internal.acn.aj;
import com.google.android.libraries.navigation.internal.aco.ag;
import com.google.android.libraries.navigation.internal.aco.ah;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.es;
import com.google.android.libraries.navigation.internal.aco.ex;
import com.google.android.libraries.navigation.internal.aco.ez;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.fr;
import com.google.android.libraries.navigation.internal.aco.n;
import com.google.android.libraries.navigation.internal.acv.k;
import com.google.android.libraries.navigation.internal.acv.u;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.kn;
import com.google.android.libraries.navigation.internal.aef.ko;
import com.google.android.libraries.navigation.internal.bu.s;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.g;
import com.google.android.libraries.navigation.internal.za.p;
import com.google.android.libraries.navigation.internal.zp.r;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d implements Serializable {
    public static c E() {
        a aVar = new a();
        aVar.q(false);
        aVar.r(true);
        aVar.s(-1.0f);
        return aVar;
    }

    public static d F(ko koVar) {
        c cVarE = E();
        cVarE.o(koVar.f17434c);
        cVarE.n(koVar.f17445n);
        a aVar = (a) cVarE;
        aVar.f36190a = koVar.f17445n;
        aVar.f36191b = koVar.f17440i;
        aVar.f36192c = koVar.f17441j;
        aVar.f36193d = koVar.f17446o;
        aVar.f36194e = koVar.f17444m;
        cVarE.p((koVar.f17433b & 16) != 0);
        cVarE.r(true);
        fr frVar = koVar.f17447p;
        if (frVar == null) {
            frVar = fr.f13888a;
        }
        c cVarW = cVarE.w(frVar);
        com.google.android.libraries.navigation.internal.zp.d dVar = koVar.f17452u;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        c cVarV = cVarW.v(dVar);
        com.google.android.libraries.navigation.internal.zp.d dVar2 = koVar.f17453v;
        if (dVar2 == null) {
            dVar2 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        c cVarX = cVarV.x(dVar2);
        com.google.android.libraries.navigation.internal.zp.d dVar3 = koVar.f17454w;
        if (dVar3 == null) {
            dVar3 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        if (dVar3 != null) {
            cVarX = cVarX.j(new com.google.android.libraries.navigation.internal.ht.b(dVar3));
        }
        c cVarD = cVarX.d(koVar.f17442k);
        int i7 = koVar.f17433b;
        if ((2097152 & i7) != 0 || (i7 & 4194304) != 0) {
            cVarD.q(true);
            a aVar2 = (a) cVarD;
            aVar2.f36199j = Long.valueOf(koVar.f17456y);
            aVar2.f36198i = Long.valueOf(koVar.f17455x);
        }
        if ((koVar.f17433b & 16384) != 0) {
            ai aiVar = (ai) aj.f13168a.q();
            com.google.android.libraries.navigation.internal.zt.b bVar = koVar.f17448q;
            if (bVar == null) {
                bVar = com.google.android.libraries.navigation.internal.zt.b.f42703a;
            }
            String str = bVar.f42706c;
            if (!aiVar.f15117b.G()) {
                aiVar.x();
            }
            aj ajVar = (aj) aiVar.f15117b;
            str.getClass();
            ajVar.f13170b |= 2;
            ajVar.f13172d = str;
            com.google.android.libraries.navigation.internal.zt.b bVar2 = koVar.f17448q;
            if (bVar2 == null) {
                bVar2 = com.google.android.libraries.navigation.internal.zt.b.f42703a;
            }
            String str2 = bVar2.f42705b;
            if (!aiVar.f15117b.G()) {
                aiVar.x();
            }
            aj ajVar2 = (aj) aiVar.f15117b;
            str2.getClass();
            ajVar2.f13170b = 1 | ajVar2.f13170b;
            ajVar2.f13171c = str2;
            cVarD.y((aj) aiVar.v());
        }
        g gVar = e.f36244c.f39918b;
        kn knVarB = kn.b(koVar.f17435d);
        if (knVarB == null) {
            knVarB = kn.INCIDENT_OTHER;
        }
        dm dmVar = (dm) gVar.get(knVarB);
        if (dmVar != null) {
            ((a) cVarD).f36195f = dmVar;
        }
        float f7 = koVar.f17451t;
        if (f7 > 0.0f) {
            cVarD.s(f7);
        }
        return cVarD.m();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0069 A[EDGE_INSN: B:21:0x0069->B:47:0x00c4 BREAK  A[LOOP:0: B:26:0x0077->B:161:0x0077]] */
    public static d G(ej ejVar) {
        String strConcat;
        c cVarE = E();
        long jB = 1;
        if ((ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13832j.size() > 0) {
            try {
                jB = p.b((String) (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13832j.get(0));
            } catch (NumberFormatException unused) {
            }
        }
        cVarE.o(jB);
        cVarE.n(s.b(ejVar.f13742n));
        a aVar = (a) cVarE;
        aVar.f36190a = s.b(ejVar.f13743o);
        aVar.f36191b = s.b(ejVar.f13744p);
        aj ajVar = null;
        if ((ejVar.f13730b & 131072) != 0) {
            ah ahVar = ejVar.f13751w;
            if (ahVar == null) {
                ahVar = ah.f13348a;
            }
            if (ahVar.f13353e.size() == 0) {
                strConcat = null;
                break;
            }
            ah ahVar2 = ejVar.f13751w;
            if (ahVar2 == null) {
                ahVar2 = ah.f13348a;
            }
            Iterator it = ahVar2.f13353e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strConcat = null;
                    break;
                }
                ag agVar = (ag) it.next();
                com.google.android.libraries.navigation.internal.acv.s sVar = com.google.android.libraries.navigation.internal.acv.s.SVG;
                com.google.android.libraries.navigation.internal.acv.s sVarB = com.google.android.libraries.navigation.internal.acv.s.b(agVar.f13346d);
                if (sVarB == null) {
                    sVarB = com.google.android.libraries.navigation.internal.acv.s.PNG;
                }
                if (sVar.equals(sVarB)) {
                    int iA = u.a(agVar.f13347e);
                    if (iA == 0) {
                        iA = u.f14858a;
                    }
                    if (iA == u.f14858a && (agVar.f13344b & 1) != 0) {
                        strConcat = agVar.f13345c;
                        if (!strConcat.isEmpty()) {
                            if (!strConcat.startsWith("http:") && !strConcat.startsWith("https:")) {
                                strConcat = "https:".concat(strConcat);
                                break;
                            }
                            break;
                            break;
                        }
                    }
                }
            }
        } else {
            strConcat = null;
            break;
        }
        aVar.f36194e = strConcat;
        dm dmVarB = dm.b(ejVar.f13749u);
        if (dmVarB == null) {
            dmVarB = dm.INCIDENT_OTHER;
        }
        aVar.f36195f = dmVarB;
        cVarE.p(true);
        bm bmVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13827e;
        if (bmVar == null) {
            bmVar = bm.f13465a;
        }
        if (bmVar != null) {
            cVarE = cVarE.h(new com.google.android.libraries.navigation.internal.ht.b(bmVar));
        }
        fr frVar = ejVar.f13753y;
        if (frVar == null) {
            frVar = fr.f13888a;
        }
        c cVarW = cVarE.w(frVar);
        com.google.android.libraries.navigation.internal.zp.d dVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13828f;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        c cVarV = cVarW.v(dVar);
        com.google.android.libraries.navigation.internal.zp.d dVar2 = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13830h;
        if (dVar2 == null) {
            dVar2 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        c cVarX = cVarV.x(dVar2);
        com.google.android.libraries.navigation.internal.zp.d dVar3 = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13826d;
        if (dVar3 == null) {
            dVar3 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        if (dVar3 != null) {
            cVarX = cVarX.g(new com.google.android.libraries.navigation.internal.ht.b(dVar3));
        }
        ex exVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13836n;
        if (exVar == null) {
            exVar = ex.f13797a;
        }
        c cVarC = cVarX.c(exVar.f13799b);
        if ((ejVar.f13730b & 128) != 0 && (ajVar = ejVar.f13739k) == null) {
            ajVar = aj.f13168a;
        }
        c cVarB = cVarC.y(ajVar).b((ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13825c);
        ((a) cVarB).f36196g = ejVar.f13733e;
        dm dmVar = dm.INCIDENT_SPEED_LIMIT;
        dm dmVarB2 = dm.b(ejVar.f13749u);
        if (dmVarB2 == null) {
            dmVarB2 = dm.INCIDENT_OTHER;
        }
        cVarB.r(!dmVar.equals(dmVarB2));
        ff ffVar = ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a;
        if ((ffVar.f13824b & 2048) != 0) {
            ez ezVar = ffVar.f13835m;
            if (ezVar == null) {
                ezVar = ez.f13801a;
            }
            if ((ezVar.f13803b & 16) != 0) {
                ((a) cVarB).f36197h = ezVar.f13808g;
            }
            cVarB.q(true);
            r rVar = ezVar.f13805d;
            if (rVar == null) {
                rVar = r.f42611a;
            }
            ((a) (rVar == null ? cVarB : cVarB.i(new com.google.android.libraries.navigation.internal.ht.b(rVar))).a(Long.valueOf(ezVar.f13804c))).f36199j = Long.valueOf(ezVar.f13806e);
        }
        if ((ffVar.f13824b & 8192) != 0) {
            n nVar = ffVar.f13837o;
            if (nVar == null) {
                nVar = n.f14512a;
            }
            if (nVar != null) {
                cVarB.t(new com.google.android.libraries.navigation.internal.ht.b(nVar));
            }
        }
        if ((ffVar.f13824b & 16384) != 0) {
            int iB = es.b(ffVar.f13838p);
            if (iB == 0) {
                iB = es.f13787a;
            }
            ((a) cVarB).f36200k = iB;
        }
        if (ffVar.f13839q.size() > 0) {
            cVarB.u((er) com.google.android.libraries.navigation.internal.ht.b.c(er.o(ffVar.f13839q), new em()));
        }
        int i7 = ejVar.f13731c;
        if ((i7 == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13829g > 0.0f) {
            cVarB.s((i7 == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13829g);
        }
        return cVarB.m();
    }

    public abstract boolean A();

    public abstract boolean B();

    public abstract boolean C();

    public abstract int D();

    public final com.google.android.libraries.navigation.internal.zp.d H() {
        com.google.android.libraries.navigation.internal.ht.b bVarJ = j();
        if (bVarJ == null) {
            return com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        com.google.android.libraries.navigation.internal.zp.d dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        return (com.google.android.libraries.navigation.internal.zp.d) bVarJ.d((dg) dVar.H(7), dVar);
    }

    public final bm I() {
        com.google.android.libraries.navigation.internal.ht.b bVarG = g();
        bm bmVar = bm.f13465a;
        return (bm) com.google.android.libraries.navigation.internal.ht.b.e(bVarG, (dg) bmVar.H(7), bmVar);
    }

    public final fr J() {
        com.google.android.libraries.navigation.internal.ht.b bVarD = d();
        fr frVar = fr.f13888a;
        return (fr) com.google.android.libraries.navigation.internal.ht.b.e(bVarD, (dg) frVar.H(7), frVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.libraries.navigation.internal.yc.eg, java.util.List] */
    public final List K() {
        er erVarL = l();
        em emVar = new em();
        k kVar = k.f14836a;
        return com.google.android.libraries.navigation.internal.ht.b.b(erVarL, emVar, (dg) kVar.H(7), kVar);
    }

    public abstract float a();

    public abstract long b();

    public abstract com.google.android.libraries.navigation.internal.ht.b c();

    public abstract com.google.android.libraries.navigation.internal.ht.b d();

    public abstract com.google.android.libraries.navigation.internal.ht.b e();

    public abstract com.google.android.libraries.navigation.internal.ht.b f();

    public abstract com.google.android.libraries.navigation.internal.ht.b g();

    public abstract com.google.android.libraries.navigation.internal.ht.b h();

    public abstract com.google.android.libraries.navigation.internal.ht.b i();

    public abstract com.google.android.libraries.navigation.internal.ht.b j();

    public abstract com.google.android.libraries.navigation.internal.ht.b k();

    public abstract er l();

    public abstract dm m();

    public abstract Long n();

    public abstract Long o();

    public abstract String p();

    public abstract String q();

    public abstract String r();

    public abstract String s();

    public abstract String t();

    public abstract String u();

    public abstract String v();

    public abstract String w();

    public abstract String x();

    public abstract String y();

    public abstract String z();
}
