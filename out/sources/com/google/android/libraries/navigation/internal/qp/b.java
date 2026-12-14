package com.google.android.libraries.navigation.internal.qp;

import com.google.android.libraries.navigation.internal.ace.ao;
import com.google.android.libraries.navigation.internal.ace.aq;
import com.google.android.libraries.navigation.internal.ace.be;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.ee;
import com.google.android.libraries.navigation.internal.ace.ef;
import com.google.android.libraries.navigation.internal.ace.fb;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.ace.fg;
import com.google.android.libraries.navigation.internal.ace.fp;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.acj.t;
import com.google.android.libraries.navigation.internal.acj.u;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.nu.ai;
import com.google.android.libraries.navigation.internal.nu.as;
import com.google.android.libraries.navigation.internal.ow.ah;
import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.pf.n;
import com.google.android.libraries.navigation.internal.pf.o;
import com.google.android.libraries.navigation.internal.qs.l;
import com.google.android.libraries.navigation.internal.qs.p;
import com.google.android.libraries.navigation.internal.qs.s;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.oa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oa.c f33805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er f33806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final er f33807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final er f33808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.np.g f33809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f33810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33811g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f33812h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f33813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l f33814j;

    public b(be beVar, com.google.android.libraries.navigation.internal.np.g gVar, an anVar, s sVar, com.google.android.libraries.navigation.internal.oa.c cVar) {
        this.f33809e = gVar;
        this.f33805a = cVar;
        jn jnVarB = jn.b(beVar.f11557c);
        jnVarB = jnVarB == null ? jn.WORLD_ENCODING_UNKNOWN : jnVarB;
        p pVarC = sVar == null ? null : sVar.c();
        this.f33813i = pVarC;
        as asVarA = pVarC == null ? null : pVarC.a();
        fg fgVar = beVar.f11558d;
        fgVar = fgVar == null ? fg.f12033a : fgVar;
        ai aiVarU = gVar.U();
        bz<fe> bzVar = fgVar.f12035b;
        em emVar = new em();
        for (fe feVar : bzVar) {
            emVar.h(asVarA == null ? aiVarU.a(f(feVar, cVar), jnVarB) : aiVarU.b(f(feVar, cVar), jnVarB, asVarA));
        }
        this.f33806b = emVar.g();
        if (anVar.g()) {
            er erVar = lr.f40142a;
            this.f33807c = erVar;
            l lVarB = sVar == null ? null : sVar.b();
            this.f33814j = lVarB;
            ef efVar = beVar.f11560f;
            efVar = efVar == null ? ef.f11890a : efVar;
            com.google.android.libraries.navigation.internal.ou.e eVar = (com.google.android.libraries.navigation.internal.ou.e) anVar.c();
            erVar = lVarB != null ? lVarB.f33844a : erVar;
            ee eeVar = (ee) ef.f11890a.q();
            Iterator it = efVar.f11892b.iterator();
            while (it.hasNext()) {
                eeVar.d(d((ed) it.next(), cVar));
            }
            n nVar = new n();
            t tVar = (t) u.f13019a.q();
            if (!tVar.f15117b.G()) {
                tVar.x();
            }
            u uVar = (u) tVar.f15117b;
            uVar.f13027h = jnVarB.f12442f;
            uVar.f13021b |= 64;
            tVar.c(erVar);
            u uVar2 = (u) tVar.v();
            if (uVar2 == null) {
                throw new NullPointerException("Null labelCandidatesTileInfo");
            }
            nVar.f31818a = uVar2;
            x xVarK = ((ef) eeVar.v()).k();
            nVar.f31819b = xVarK;
            u uVar3 = nVar.f31818a;
            if (uVar3 == null || xVarK == null) {
                StringBuilder sb = new StringBuilder();
                if (nVar.f31818a == null) {
                    sb.append(" labelCandidatesTileInfo");
                }
                if (nVar.f31819b == null) {
                    sb.append(" labelGroupBytes");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            this.f33810f = new a(new o(uVar3, xVarK, null), eVar);
        } else {
            this.f33814j = null;
            this.f33810f = null;
            ef efVar2 = beVar.f11560f;
            efVar2 = efVar2 == null ? ef.f11890a : efVar2;
            ag agVarT = gVar.T();
            bz bzVar2 = efVar2.f11892b;
            em emVar2 = new em();
            Iterator it2 = bzVar2.iterator();
            while (it2.hasNext()) {
                ah ahVarO = ((di) agVarT).o(d((ed) it2.next(), cVar), jnVarB, asVarA, com.google.android.libraries.navigation.internal.of.b.FROM_MODERN);
                ahVarO.p();
                emVar2.h(ahVarO);
            }
            this.f33807c = emVar2.g();
        }
        aq aqVar = beVar.f11559e;
        aqVar = aqVar == null ? aq.f11499a : aqVar;
        com.google.android.libraries.navigation.internal.nu.a aVarR = gVar.R();
        bz<ao> bzVar3 = aqVar.f11501b;
        em emVar3 = new em();
        for (ao aoVar : bzVar3) {
            emVar3.h(asVarA == null ? aVarR.a(e(aoVar, cVar), jnVarB) : aVarR.b(e(aoVar, cVar), asVarA, jnVarB));
        }
        this.f33808d = emVar3.g();
    }

    public static ed d(ed edVar, com.google.android.libraries.navigation.internal.oa.c cVar) {
        bb bbVar = (bb) edVar.H(5);
        bbVar.z(edVar);
        dw dwVar = (dw) bbVar;
        fq fqVar = edVar.f11887u;
        if (fqVar == null) {
            fqVar = fq.f12061a;
        }
        fq fqVarG = g(fqVar, cVar);
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar2 = (ed) dwVar.f15117b;
        fqVarG.getClass();
        edVar2.f11887u = fqVarG;
        edVar2.f11868b |= 131072;
        return (ed) dwVar.v();
    }

    private static ao e(ao aoVar, com.google.android.libraries.navigation.internal.oa.c cVar) {
        bb bbVar = (bb) aoVar.H(5);
        bbVar.z(aoVar);
        com.google.android.libraries.navigation.internal.ace.an anVar = (com.google.android.libraries.navigation.internal.ace.an) bbVar;
        fq fqVar = aoVar.f11497m;
        if (fqVar == null) {
            fqVar = fq.f12061a;
        }
        fq fqVarG = g(fqVar, cVar);
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        ao aoVar2 = (ao) anVar.f15117b;
        fqVarG.getClass();
        aoVar2.f11497m = fqVarG;
        aoVar2.f11486b |= 4096;
        return (ao) anVar.v();
    }

    private static fe f(fe feVar, com.google.android.libraries.navigation.internal.oa.c cVar) {
        bb bbVar = (bb) feVar.H(5);
        bbVar.z(feVar);
        fb fbVar = (fb) bbVar;
        fq fqVar = feVar.f12031q;
        if (fqVar == null) {
            fqVar = fq.f12061a;
        }
        fq fqVarG = g(fqVar, cVar);
        if (!fbVar.f15117b.G()) {
            fbVar.x();
        }
        fe feVar2 = (fe) fbVar.f15117b;
        fqVarG.getClass();
        feVar2.f12031q = fqVarG;
        feVar2.f12016b |= 8192;
        return (fe) fbVar.v();
    }

    private static fq g(fq fqVar, com.google.android.libraries.navigation.internal.oa.c cVar) {
        bb bbVar = (bb) fqVar.H(5);
        bbVar.z(fqVar);
        fp fpVar = (fp) bbVar;
        bh bhVar = com.google.android.libraries.navigation.internal.aci.c.f12926a;
        bh bhVarS = bi.s(bhVar);
        fqVar.h(bhVarS);
        Object objK = fqVar.A.k(bhVarS.f15126d);
        com.google.android.libraries.navigation.internal.aci.b bVar = (com.google.android.libraries.navigation.internal.aci.b) (objK == null ? bhVarS.f15124b : bhVarS.c(objK));
        bb bbVar2 = (bb) bVar.H(5);
        bbVar2.z(bVar);
        long j7 = ((com.google.android.libraries.navigation.internal.oa.a) cVar).f29709a;
        com.google.android.libraries.navigation.internal.aci.a aVar = (com.google.android.libraries.navigation.internal.aci.a) bbVar2;
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.aci.b bVar2 = (com.google.android.libraries.navigation.internal.aci.b) aVar.f15117b;
        com.google.android.libraries.navigation.internal.aci.b bVar3 = com.google.android.libraries.navigation.internal.aci.b.f12922a;
        bVar2.f12924b |= 1;
        bVar2.f12925c = j7;
        fpVar.E(bhVar, (com.google.android.libraries.navigation.internal.aci.b) aVar.v());
        return (fq) fpVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.oa.b
    public final synchronized void a() {
        try {
            if (!this.f33812h && this.f33811g) {
                this.f33811g = false;
                er erVar = this.f33806b;
                for (int i7 = 0; i7 < ((lr) erVar).f40144c; i7++) {
                    this.f33809e.U().e((com.google.android.libraries.navigation.internal.nu.p) erVar.get(i7));
                }
                er erVar2 = this.f33807c;
                for (int i8 = 0; i8 < ((lr) erVar2).f40144c; i8++) {
                    this.f33809e.T().h((com.google.android.libraries.navigation.internal.nu.o) erVar2.get(i8));
                }
                er erVar3 = this.f33808d;
                for (int i9 = 0; i9 < ((lr) erVar3).f40144c; i9++) {
                    this.f33809e.R().d((com.google.android.libraries.navigation.internal.nu.g) erVar3.get(i9));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oa.b
    public final synchronized void b() {
        try {
            if (!this.f33812h) {
                this.f33812h = true;
                er erVar = this.f33806b;
                for (int i7 = 0; i7 < ((lr) erVar).f40144c; i7++) {
                    this.f33809e.U().c((com.google.android.libraries.navigation.internal.nu.p) erVar.get(i7));
                }
                er erVar2 = this.f33807c;
                for (int i8 = 0; i8 < ((lr) erVar2).f40144c; i8++) {
                    this.f33809e.T().f((com.google.android.libraries.navigation.internal.nu.o) erVar2.get(i8));
                }
                er erVar3 = this.f33808d;
                for (int i9 = 0; i9 < ((lr) erVar3).f40144c; i9++) {
                    this.f33809e.R().c((com.google.android.libraries.navigation.internal.nu.g) erVar3.get(i9));
                }
                p pVar = this.f33813i;
                if (pVar != null) {
                    pVar.close();
                }
                l lVar = this.f33814j;
                if (lVar != null) {
                    lVar.close();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oa.b
    public final synchronized void c() {
        try {
            if (!this.f33812h && !this.f33811g) {
                this.f33811g = true;
                er erVar = this.f33806b;
                for (int i7 = 0; i7 < ((lr) erVar).f40144c; i7++) {
                    this.f33809e.U().at((com.google.android.libraries.navigation.internal.nu.p) erVar.get(i7));
                }
                er erVar2 = this.f33807c;
                for (int i8 = 0; i8 < ((lr) erVar2).f40144c; i8++) {
                    this.f33809e.T().k((com.google.android.libraries.navigation.internal.nu.o) erVar2.get(i8));
                }
                er erVar3 = this.f33808d;
                for (int i9 = 0; i9 < ((lr) erVar3).f40144c; i9++) {
                    this.f33809e.R().e((com.google.android.libraries.navigation.internal.nu.g) erVar3.get(i9));
                }
                a aVar = this.f33810f;
                if (aVar != null) {
                    aVar.a();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
