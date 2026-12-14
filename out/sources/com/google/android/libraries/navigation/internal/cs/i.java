package com.google.android.libraries.navigation.internal.cs;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.ds;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fp;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.fs;
import com.google.android.libraries.navigation.internal.aco.cf;
import com.google.android.libraries.navigation.internal.aco.cg;
import com.google.android.libraries.navigation.internal.aco.ci;
import com.google.android.libraries.navigation.internal.aco.cj;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i implements ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final h f22035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final bf f22036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bm.b f22037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f22038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hw.c f22039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bn f22040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ny.h f22041g;

    protected i(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.bm.b bVar, Context context, com.google.android.libraries.navigation.internal.p003if.h hVar, com.google.android.libraries.navigation.internal.hw.c cVar, com.google.android.libraries.navigation.internal.ny.h hVar2) {
        this.f22041g = hVar2;
        h hVar3 = new h(aVar, context);
        this.f22035a = hVar3;
        this.f22037c = bVar;
        this.f22038d = hVar;
        this.f22039e = cVar;
        bg bgVar = new bg(hVar3);
        this.f22036b = bgVar;
        this.f22040f = new bn(bgVar, hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static boolean g(er erVar, int i7) {
        int size = erVar.size();
        for (int i8 = 0; i8 < size; i8++) {
            cj cjVar = (cj) erVar.get(i8);
            if ((cjVar.f13562b & 1) != 0) {
                int iA = ci.a(cjVar.f13563c);
                if (iA == 0) {
                    iA = ci.f13553a;
                }
                boolean z6 = iA == i7;
                if (iA == 0) {
                    throw null;
                }
                if (z6) {
                    return true;
                }
            }
        }
        return false;
    }

    private final e h(boolean z6, boolean z7, boolean z8, boolean z9) {
        j jVar = new j();
        if (z6) {
            com.google.android.libraries.navigation.internal.nx.d dVarC = this.f22035a.a().c(z7, z9);
            this.f22035a.a();
            com.google.android.libraries.navigation.internal.nt.l lVar = com.google.android.libraries.navigation.internal.nt.l.f29464a;
            com.google.android.libraries.navigation.internal.nx.d dVar = (com.google.android.libraries.navigation.internal.nx.d) bm.g(lVar, z7, z9);
            com.google.android.libraries.navigation.internal.nx.d dVarB = z9 ? (com.google.android.libraries.navigation.internal.nx.d) bm.e(lVar, z7) : this.f22035a.a().a(z8, z7).b();
            jVar.f22044c = dVarC;
            jVar.f22046e = dVar;
            jVar.f22048g = dVarB;
        } else {
            com.google.android.libraries.navigation.internal.nu.an anVar = (com.google.android.libraries.navigation.internal.nu.an) bm.f(this.f22035a.a().f22004c, z7, z9);
            com.google.android.libraries.navigation.internal.nu.an anVar2 = (com.google.android.libraries.navigation.internal.nu.an) bm.g(this.f22035a.a().f22004c, z7, z9);
            bm bmVarA = this.f22035a.a();
            com.google.android.libraries.navigation.internal.nu.an anVarA = z9 ? (com.google.android.libraries.navigation.internal.nu.an) bm.e(bmVarA.f22004c, z7) : bmVarA.a(z8, z7).a();
            jVar.f22043b = anVar;
            jVar.f22045d = anVar2;
            jVar.f22047f = anVarA;
        }
        boolean z10 = true;
        if (!z8 && !z7) {
            z10 = false;
        }
        jVar.f22049h = z10;
        jVar.f22050i = (short) (jVar.f22050i | NTLMConstants.TARGET_INFORMATION_SUBBLOCK_DOMAIN_TYPE);
        return jVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x0121  */
    /* JADX WARN: Code duplicated, block: B:44:0x012c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0154  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0186  */
    private static er i(f fVar, Context context, boolean z6, com.google.android.libraries.navigation.internal.hw.c cVar) {
        boolean z7;
        boolean zV;
        int iE;
        String string;
        String string2;
        String[] strArr;
        String str;
        String str2;
        String string3;
        List listI;
        k kVar = (k) fVar;
        int iOrdinal = kVar.f22063a.ordinal();
        if (iOrdinal == 4) {
            return er.q(kVar.f22066d ? context.getString(com.google.android.libraries.navigation.internal.qa.e.f33231s) : context.getString(com.google.android.libraries.navigation.internal.qa.e.f33227o));
        }
        if (iOrdinal == 5) {
            return er.q(kVar.f22066d ? context.getString(com.google.android.libraries.navigation.internal.qa.e.f33228p) : context.getString(com.google.android.libraries.navigation.internal.qa.e.f33230r));
        }
        if (iOrdinal == 6) {
            return er.q(kVar.f22066d ? context.getString(com.google.android.libraries.navigation.internal.qa.e.f33228p) : context.getString(com.google.android.libraries.navigation.internal.qa.e.f33227o));
        }
        ba baVar = kVar.f22064b;
        bc bcVar = kVar.f22065c;
        int i7 = kVar.f22067e;
        int i8 = kVar.f22068f;
        boolean z8 = kVar.f22069g;
        boolean z9 = kVar.f22070h;
        int iOrdinal2 = bcVar.ordinal();
        List listD = null;
        strA = null;
        String strA = null;
        if (iOrdinal2 == 0) {
            ArrayList arrayList = new ArrayList();
            com.google.android.libraries.navigation.internal.bs.bd bdVar = baVar.f21973d;
            if (!bdVar.V() || z9) {
                z7 = !z9;
                zV = baVar.f21973d.V();
                if (z8) {
                    iE = com.google.android.libraries.navigation.internal.hw.t.e(i7, z7) - 1;
                    if (iE != 0) {
                        string = context.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24303w, com.google.android.libraries.navigation.internal.hw.t.c(context.getResources(), Math.abs(i7), 2));
                    } else if (iE != 1) {
                        string = context.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24304x, com.google.android.libraries.navigation.internal.hw.t.c(context.getResources(), Math.abs(i7), 2));
                    } else {
                        string = context.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24302v);
                    }
                    com.google.android.libraries.navigation.internal.ya.ar.q(string);
                    String[] strArrSplit = string.split("\\n");
                    String str3 = strArrSplit[0];
                    strA = strArrSplit.length > 1 ? com.google.android.libraries.navigation.internal.ya.aq.a(strArrSplit[1]) : null;
                    string2 = str3;
                } else {
                    string2 = com.google.android.libraries.navigation.internal.hw.t.c(context.getResources(), i7, 2).toString();
                    if (zV) {
                        string2 = context.getString(com.google.android.libraries.navigation.internal.hx.a.f26124c, string2);
                    }
                }
                strArr = new String[]{string2, strA};
                if (z6 || (str2 = strArr[1]) == null) {
                    String str4 = strArr[0];
                    com.google.android.libraries.navigation.internal.ya.ar.q(str4);
                    arrayList.add(str4);
                    str = strArr[1];
                    if (str != null) {
                        arrayList.add(str);
                    }
                    listD = arrayList;
                } else {
                    listD = ht.d(String.format("%s %s", strArr[0], str2));
                }
            } else {
                String str5 = bdVar.K;
                if (com.google.android.libraries.navigation.internal.ya.aq.c(str5)) {
                    z7 = !z9;
                    zV = baVar.f21973d.V();
                    if (z8) {
                        string2 = com.google.android.libraries.navigation.internal.hw.t.c(context.getResources(), i7, 2).toString();
                        if (zV) {
                            string2 = context.getString(com.google.android.libraries.navigation.internal.hx.a.f26124c, string2);
                        }
                    } else {
                        iE = com.google.android.libraries.navigation.internal.hw.t.e(i7, z7) - 1;
                        if (iE != 0) {
                            string = context.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24303w, com.google.android.libraries.navigation.internal.hw.t.c(context.getResources(), Math.abs(i7), 2));
                        } else if (iE != 1) {
                            string = context.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24304x, com.google.android.libraries.navigation.internal.hw.t.c(context.getResources(), Math.abs(i7), 2));
                        } else {
                            string = context.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24302v);
                        }
                        com.google.android.libraries.navigation.internal.ya.ar.q(string);
                        String[] strArrSplit2 = string.split("\\n");
                        String str6 = strArrSplit2[0];
                        if (strArrSplit2.length > 1) {
                        }
                        string2 = str6;
                    }
                    strArr = new String[]{string2, strA};
                    if (z6) {
                        String str7 = strArr[0];
                        com.google.android.libraries.navigation.internal.ya.ar.q(str7);
                        arrayList.add(str7);
                        str = strArr[1];
                        if (str != null) {
                            arrayList.add(str);
                        }
                        listD = arrayList;
                    } else {
                        String str8 = strArr[0];
                        com.google.android.libraries.navigation.internal.ya.ar.q(str8);
                        arrayList.add(str8);
                        str = strArr[1];
                        if (str != null) {
                            arrayList.add(str);
                        }
                        listD = arrayList;
                    }
                } else {
                    listD = ht.d(context.getString(com.google.android.libraries.navigation.internal.hx.a.f26124c, str5));
                }
            }
        } else if (iOrdinal2 == 1) {
            com.google.android.libraries.navigation.internal.bs.bd bdVar2 = baVar.f21973d;
            String str9 = true != z6 ? "\n" : MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
            new ArrayList();
            com.google.android.libraries.navigation.internal.aco.bm.a aVar = bdVar2.M;
            if (z8) {
                int iF = com.google.android.libraries.navigation.internal.hw.c.f(i8) - 1;
                if (iF != 0) {
                    string3 = iF != 1 ? cVar.f26076a.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24298r, cVar.d(Math.abs(i8), aVar, true, true), str9) : cVar.f26076a.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24297q, str9);
                } else {
                    string3 = cVar.f26076a.getResources().getString(com.google.android.libraries.navigation.internal.f.h.f24299s, cVar.d(Math.abs(i8), aVar, true, true), str9);
                }
                com.google.android.libraries.navigation.internal.ya.ar.q(string3);
                listI = com.google.android.libraries.navigation.internal.ya.bj.b('\n').i(string3);
            } else {
                listI = ht.d(cVar.d(i8, aVar, true, true));
            }
            listD = listI;
            com.google.android.libraries.navigation.internal.ya.ar.k(!listD.isEmpty());
        }
        com.google.android.libraries.navigation.internal.ya.ar.q(listD);
        return er.o(er.o(listD));
    }

    private final void j(f fVar, dw dwVar, boolean z6) {
        com.google.android.libraries.navigation.internal.acl.i iVar = (com.google.android.libraries.navigation.internal.acl.i) com.google.android.libraries.navigation.internal.acl.j.f13067a.q();
        com.google.android.libraries.navigation.internal.acn.ae aeVar = (com.google.android.libraries.navigation.internal.acn.ae) com.google.android.libraries.navigation.internal.acn.ah.f13160a.q();
        aeVar.e(com.google.android.libraries.navigation.internal.acn.ad.f13130s);
        com.google.android.libraries.navigation.internal.acn.ah ahVar = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.v();
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.acl.j jVar = (com.google.android.libraries.navigation.internal.acl.j) iVar.f15117b;
        ahVar.getClass();
        jVar.f13070c = ahVar;
        jVar.f13069b |= 1;
        com.google.android.libraries.navigation.internal.qv.c.g(dwVar, (com.google.android.libraries.navigation.internal.acl.j) iVar.v());
        fq fqVar = ((ed) dwVar.f15117b).f11887u;
        if (fqVar == null) {
            fqVar = fq.f12061a;
        }
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) fqVar.H(5);
        bbVar.z(fqVar);
        fp fpVar = (fp) bbVar;
        fpVar.E(fs.f12086w, cx.f11733a);
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ba baVar = ((k) fVar).f22064b;
        ed edVar = (ed) dwVar.f15117b;
        fq fqVar2 = (fq) fpVar.v();
        fqVar2.getClass();
        edVar.f11887u = fqVar2;
        edVar.f11868b |= 131072;
        c(fVar, dwVar, z6, baVar.f21973d);
    }

    public final be a(Resources resources, String str, cf cfVar, boolean z6, boolean z7) {
        m mVar = new m();
        mVar.b(cfVar);
        if (z7) {
            mVar.f22086b = this.f22035a.a().d(resources, str, z6);
            return mVar.c();
        }
        mVar.f22085a = this.f22035a.a().b(resources, str, z6);
        return mVar.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.libraries.navigation.internal.aco.cj] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    protected final er b(ba baVar, boolean z6, String str) {
        com.google.android.libraries.navigation.internal.ya.an anVarI;
        if (!z6) {
            return ((com.google.android.libraries.navigation.internal.bs.m) baVar.f21973d.f20994v).f21125a;
        }
        if (!((com.google.android.libraries.navigation.internal.aef.al) this.f22038d.b()).f16369f) {
            return ((com.google.android.libraries.navigation.internal.bs.m) baVar.f21973d.f20994v).f21126b;
        }
        com.google.android.libraries.navigation.internal.bs.bi biVar = baVar.f21973d.f20994v;
        if (com.google.android.libraries.navigation.internal.ya.aq.c(str) || !biVar.c().containsKey(str)) {
            return biVar.a();
        }
        ez ezVarC = biVar.c();
        int i7 = er.f39868d;
        er erVar = (er) ezVarC.getOrDefault(str, lr.f40142a);
        em emVar = new em();
        er erVarA = biVar.a();
        int size = erVarA.size();
        for (int i8 = 0; i8 < size; i8++) {
            Object objC = (cj) erVarA.get(i8);
            int iA = ci.a(objC.f13563c);
            if (iA == 0) {
                iA = ci.f13553a;
            }
            int size2 = erVar.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size2) {
                    anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                    break;
                }
                cj cjVar = (cj) erVar.get(i9);
                int iA2 = ci.a(cjVar.f13563c);
                if (iA2 == 0) {
                    iA2 = ci.f13553a;
                }
                boolean z7 = iA2 == iA;
                if (iA2 == 0) {
                    throw null;
                }
                i9++;
                if (z7) {
                    anVarI = com.google.android.libraries.navigation.internal.ya.an.i(cjVar);
                    break;
                }
            }
            if (anVarI.g()) {
                objC = anVarI.c();
            }
            emVar.h(objC);
        }
        return emVar.g();
    }

    protected abstract void c(f fVar, dw dwVar, boolean z6, com.google.android.libraries.navigation.internal.bs.bd bdVar);

    @Override // com.google.android.libraries.navigation.internal.cs.ay
    public final void d() {
        h hVar = this.f22035a;
        if (hVar.f22033a) {
            bm bmVarA = hVar.a();
            bmVarA.f22005d.d();
            bmVarA.f22008g.d();
            bmVarA.f22009h.d();
            bmVarA.f22010i.d();
            bmVarA.f22011j.d();
            synchronized (bmVarA) {
                try {
                    Iterator it = bmVarA.f22020s.values().iterator();
                    while (it.hasNext()) {
                        ((bl) it.next()).d();
                    }
                    bmVarA.f22020s.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            bmVarA.f22007f.d();
            bmVarA.f22006e.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.cs.ay
    public final com.google.android.libraries.navigation.internal.ny.e e(final Context context, bb bbVar, ba baVar, bc bcVar, boolean z6, boolean z7, int i7, int i8, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str) {
        dq dqVar;
        er erVarG;
        er erVarQ;
        er erVarA;
        final i iVar;
        dq dqVar2;
        boolean z13;
        com.google.android.libraries.navigation.internal.nx.d dVar;
        String str2;
        com.google.android.libraries.navigation.internal.nx.d dVar2;
        String str3;
        i iVar2 = this;
        com.google.android.libraries.navigation.internal.ya.ar.q(iVar2.f22041g);
        boolean z14 = (z11 && z7) ? false : z8;
        com.google.android.libraries.navigation.internal.nt.c cVarF = com.google.android.libraries.navigation.internal.nt.c.f(iVar2.f22041g, iVar2.f22035a.a().c(z6, z11), new com.google.android.libraries.navigation.internal.ny.b());
        e eVarH = iVar2.h(true, z6, z14, z11);
        eVarH.e(bbVar);
        eVarH.c(baVar);
        eVarH.d(bcVar);
        eVarH.l(z6);
        eVarH.k(z7);
        eVarH.m(i7);
        eVarH.f(i8);
        eVarH.i(z14);
        eVarH.n(z9);
        eVarH.h(z10);
        eVarH.g(z11);
        eVarH.j(z12);
        ((j) eVarH).f22042a = str;
        final f fVarB = eVarH.b();
        k kVar = (k) fVarB;
        com.google.android.libraries.navigation.internal.nx.d dVar3 = kVar.f22075m;
        com.google.android.libraries.navigation.internal.ya.ar.q(dVar3);
        dq dqVarB = cVarF.b(dVar3);
        int i9 = com.google.android.libraries.navigation.internal.hp.s.a(context) ? ds.f11813c : ds.f11812b;
        if (!dqVarB.f15117b.G()) {
            dqVarB.x();
        }
        dt dtVar = (dt) dqVarB.f15117b;
        dt dtVar2 = dt.f11815a;
        if (i9 == 0) {
            throw null;
        }
        dtVar.f11821f = i9;
        dtVar.f11817b |= 4;
        er erVarB = iVar2.b(kVar.f22064b, kVar.f22070h, kVar.f22073k);
        em emVar = new em();
        com.google.android.libraries.navigation.internal.nx.d dVar4 = kVar.f22071i ? kVar.f22079q : kVar.f22077o;
        if (dVar4 == null) {
            erVarG = emVar.g();
            dqVar = dqVarB;
        } else {
            int size = erVarB.size();
            int i10 = 0;
            while (i10 < size) {
                cj cjVar = (cj) erVarB.get(i10);
                bn bnVar = iVar2.f22040f;
                Resources resources = context.getResources();
                er erVar = erVarB;
                h hVar = iVar2.f22035a;
                int i11 = size;
                boolean z15 = kVar.f22080r;
                dq dqVar3 = dqVarB;
                boolean z16 = kVar.f22071i;
                bm bmVarA = hVar.a();
                int iA = ci.a(cjVar.f13563c);
                if (iA == 0) {
                    iA = ci.f13553a;
                }
                if (bnVar.b(iA)) {
                    er erVar2 = lr.f40142a;
                    if ((cjVar.f13562b & 4) != 0) {
                        cg cgVar = cjVar.f13565e;
                        if (cgVar == null) {
                            cgVar = cg.f13545a;
                        }
                        com.google.android.libraries.navigation.internal.nx.d dVarD = bmVarA.d(resources, bn.a(cgVar, z15, z16), z16);
                        m mVar = new m();
                        mVar.f22086b = dVarD;
                        cg cgVar2 = cjVar.f13565e;
                        if (cgVar2 == null) {
                            cgVar2 = cg.f13545a;
                        }
                        cf cfVarB = cf.b(cgVar2.f13549d);
                        if (cfVarB == null) {
                            cfVarB = cf.POSITION_UNKNOWN;
                        }
                        mVar.b(cfVarB);
                        erVarQ = er.q(mVar.c());
                    } else {
                        erVarQ = erVar2;
                    }
                    erVarA = bnVar.f22021a.a(cVarF, resources.getConfiguration(), dVar4, er.q(cjVar.f13564d), erVarQ, false, false, z16);
                } else {
                    erVarA = lr.f40142a;
                }
                emVar.j(erVarA);
                i10++;
                iVar2 = this;
                erVarB = erVar;
                size = i11;
                dqVarB = dqVar3;
            }
            dqVar = dqVarB;
            erVarG = emVar.g();
        }
        boolean z17 = !erVarG.isEmpty();
        if (bbVar == bb.SHOW_ALTERNATES_WITH_ALL_SEMANTIC_LABELS && z6) {
            iVar = this;
            dqVar2 = dqVar;
        } else {
            ArrayList arrayList = new ArrayList();
            iVar = this;
            arrayList.addAll(ht.h(kVar.f22064b.e(kVar.f22080r), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.cs.c

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f22026d = true;

                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj) {
                    f fVar = fVarB;
                    Resources resources2 = context.getResources();
                    cf cfVar = cf.POSITION_START;
                    boolean z18 = ((k) fVar).f22071i;
                    return this.f22023a.a(resources2, (String) obj, cfVar, z18, true);
                }
            }));
            arrayList.addAll(ht.h(kVar.f22064b.d(kVar.f22080r), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.cs.d

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f22030d = true;

                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj) {
                    f fVar = fVarB;
                    Resources resources2 = context.getResources();
                    cf cfVar = cf.POSITION_END;
                    boolean z18 = ((k) fVar).f22071i;
                    return this.f22027a.a(resources2, (String) obj, cfVar, z18, true);
                }
            }));
            if (kVar.f22072j) {
                h hVar2 = iVar.f22035a;
                boolean z18 = kVar.f22080r;
                bm bmVarA2 = hVar2.a();
                com.google.android.libraries.navigation.internal.nx.d dVarB = (z18 ? bmVarA2.f22006e : bmVarA2.f22007f).b();
                m mVar2 = new m();
                mVar2.f22086b = dVarB;
                mVar2.b(cf.POSITION_START);
                arrayList.add(mVar2.c());
            }
            if (!((com.google.android.libraries.navigation.internal.aef.al) iVar.f22038d.b()).f16368e) {
                er erVarB2 = iVar.b(kVar.f22064b, kVar.f22070h, kVar.f22073k);
                int size2 = erVarB2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    cj cjVar2 = (cj) erVarB2.get(i12);
                    int iA2 = ci.a(cjVar2.f13563c);
                    if (iA2 == 0) {
                        iA2 = ci.f13553a;
                    }
                    if (iA2 == ci.f13554b && (cjVar2.f13562b & 4) != 0) {
                        Resources resources2 = context.getResources();
                        cg cgVar3 = cjVar2.f13565e;
                        if (cgVar3 == null) {
                            cgVar3 = cg.f13545a;
                        }
                        boolean z19 = kVar.f22080r;
                        boolean z20 = kVar.f22071i;
                        arrayList.add(a(resources2, bn.a(cgVar3, z19, z20), cf.POSITION_END, z20, true));
                    }
                }
            }
            er erVarI = i(fVarB, context, z17, iVar.f22039e);
            bf bfVar = iVar.f22036b;
            Configuration configuration = context.getResources().getConfiguration();
            com.google.android.libraries.navigation.internal.nx.d dVar5 = kVar.f22077o;
            com.google.android.libraries.navigation.internal.ya.ar.q(dVar5);
            er erVarA2 = bfVar.a(cVarF, configuration, dVar5, erVarI, er.o(arrayList), true, true, kVar.f22071i);
            dqVar2 = dqVar;
            dqVar2.c(erVarA2);
        }
        dqVar2.c(erVarG);
        com.google.android.libraries.navigation.internal.bm.b bVar = iVar.f22037c;
        if (kVar.f22070h) {
            bVar.c();
        }
        if (!kVar.f22071i && (dVar2 = kVar.f22077o) != null && (str3 = (String) kVar.f22064b.c(context.getResources(), bVar).f()) != null) {
            dqVar2.c(iVar.f22036b.a(cVarF, context.getResources().getConfiguration(), dVar2, er.q(str3), lr.f40142a, Collections.unmodifiableList(((dt) dqVar2.f15117b).f11818c).isEmpty(), false, kVar.f22071i));
        }
        if (kVar.f22070h || kVar.f22071i || (dVar = kVar.f22079q) == null || (str2 = (String) kVar.f22064b.b(context).f()) == null) {
            z13 = false;
        } else {
            dqVar2.c(iVar.f22036b.a(cVarF, context.getResources().getConfiguration(), dVar, er.q(str2), lr.f40142a, Collections.unmodifiableList(((dt) dqVar2.f15117b).f11818c).isEmpty(), false, kVar.f22071i));
            z13 = true;
        }
        dw dwVarC = cVarF.c();
        com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.b bVar2 = (com.google.android.libraries.navigation.internal.ace.b) bm.f22002a.get(2);
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar6 = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        dVar6.f11760d = bVar2.f11546j;
        dVar6.f11758b |= 2;
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar = (ed) dwVarC.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar7 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
        ed edVar2 = ed.f11866a;
        dVar7.getClass();
        edVar.f11871e = dVar7;
        edVar.f11868b |= 8;
        if (((dt) dqVar2.f15117b).f11818c.size() > 0) {
            if (!dwVarC.f15117b.G()) {
                dwVarC.x();
            }
            ed edVar3 = (ed) dwVarC.f15117b;
            dt dtVar3 = (dt) dqVar2.v();
            dtVar3.getClass();
            edVar3.f11869c = dtVar3;
            edVar3.f11868b |= 1;
        }
        iVar.j(fVarB, dwVarC, z13);
        return ((com.google.android.libraries.navigation.internal.nt.b) cVarF).d();
    }

    /* JADX WARN: Code duplicated, block: B:96:0x02c5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.cs.ay
    public final ed f(final Context context, bb bbVar, ba baVar, bc bcVar, boolean z6, boolean z7, int i7, int i8, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str) {
        dq dqVar;
        er erVarG;
        er erVarQ;
        er erVarB;
        dq dqVar2;
        boolean z13;
        com.google.android.libraries.navigation.internal.nu.an anVar;
        com.google.android.libraries.navigation.internal.nu.an anVar2;
        boolean z14 = (z11 && z7) ? false : z8;
        e eVarH = h(false, z6, z14, z11);
        eVarH.e(bbVar);
        eVarH.c(baVar);
        eVarH.d(bcVar);
        eVarH.l(z6);
        eVarH.k(z7);
        eVarH.m(i7);
        eVarH.f(i8);
        eVarH.i(z14);
        eVarH.n(z9);
        eVarH.h(z10);
        eVarH.g(z11);
        eVarH.j(z12);
        ((j) eVarH).f22042a = str;
        final f fVarB = eVarH.b();
        k kVar = (k) fVarB;
        com.google.android.libraries.navigation.internal.nu.an anVar3 = kVar.f22074l;
        if (anVar3 == null || kVar.f22076n == null) {
            return ed.f11866a;
        }
        com.google.android.libraries.navigation.internal.ya.ar.q(anVar3);
        dq dqVarC = anVar3.c();
        int i9 = com.google.android.libraries.navigation.internal.hp.s.a(context) ? ds.f11813c : ds.f11812b;
        if (!dqVarC.f15117b.G()) {
            dqVarC.x();
        }
        dt dtVar = (dt) dqVarC.f15117b;
        dt dtVar2 = dt.f11815a;
        if (i9 == 0) {
            throw null;
        }
        dtVar.f11821f = i9;
        dtVar.f11817b |= 4;
        er erVarB2 = b(kVar.f22064b, kVar.f22070h, kVar.f22073k);
        em emVar = new em();
        com.google.android.libraries.navigation.internal.nu.an anVar4 = kVar.f22071i ? kVar.f22078p : kVar.f22076n;
        if (anVar4 == null) {
            erVarG = emVar.g();
            dqVar = dqVarC;
        } else {
            int size = erVarB2.size();
            int i10 = 0;
            while (i10 < size) {
                cj cjVar = (cj) erVarB2.get(i10);
                bn bnVar = this.f22040f;
                Resources resources = context.getResources();
                h hVar = this.f22035a;
                er erVar = erVarB2;
                boolean z15 = kVar.f22080r;
                int i11 = size;
                boolean z16 = kVar.f22071i;
                bm bmVarA = hVar.a();
                dq dqVar3 = dqVarC;
                int iA = ci.a(cjVar.f13563c);
                if (iA == 0) {
                    iA = ci.f13553a;
                }
                if (bnVar.b(iA)) {
                    er erVar2 = lr.f40142a;
                    if ((cjVar.f13562b & 4) != 0) {
                        cg cgVar = cjVar.f13565e;
                        if (cgVar == null) {
                            cgVar = cg.f13545a;
                        }
                        com.google.android.libraries.navigation.internal.nu.an anVarB = bmVarA.b(resources, bn.a(cgVar, z15, z16), z16);
                        m mVar = new m();
                        mVar.f22085a = anVarB;
                        cg cgVar2 = cjVar.f13565e;
                        if (cgVar2 == null) {
                            cgVar2 = cg.f13545a;
                        }
                        cf cfVarB = cf.b(cgVar2.f13549d);
                        if (cfVarB == null) {
                            cfVarB = cf.POSITION_UNKNOWN;
                        }
                        mVar.b(cfVarB);
                        erVarQ = er.q(mVar.c());
                    } else {
                        erVarQ = erVar2;
                    }
                    erVarB = bnVar.f22021a.b(resources.getConfiguration(), anVar4, er.q(cjVar.f13564d), erVarQ, false, false, z16);
                } else {
                    erVarB = lr.f40142a;
                }
                emVar.j(erVarB);
                i10++;
                erVarB2 = erVar;
                size = i11;
                dqVarC = dqVar3;
            }
            dqVar = dqVarC;
            erVarG = emVar.g();
        }
        boolean z17 = !erVarG.isEmpty();
        if (bbVar == bb.SHOW_ALTERNATES_WITH_ALL_SEMANTIC_LABELS && z6) {
            dqVar2 = dqVar;
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(ht.h(kVar.f22064b.e(kVar.f22080r), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.cs.a
                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj) {
                    f fVar = fVarB;
                    Resources resources2 = context.getResources();
                    cf cfVar = cf.POSITION_START;
                    boolean z18 = ((k) fVar).f22071i;
                    return this.f21881a.a(resources2, (String) obj, cfVar, z18, false);
                }
            }));
            arrayList.addAll(ht.h(kVar.f22064b.d(kVar.f22080r), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.cs.b
                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj) {
                    f fVar = fVarB;
                    Resources resources2 = context.getResources();
                    cf cfVar = cf.POSITION_END;
                    boolean z18 = ((k) fVar).f22071i;
                    return this.f21970a.a(resources2, (String) obj, cfVar, z18, false);
                }
            }));
            if (kVar.f22072j) {
                h hVar2 = this.f22035a;
                boolean z18 = kVar.f22080r;
                bm bmVarA2 = hVar2.a();
                com.google.android.libraries.navigation.internal.nu.an anVarA = (z18 ? bmVarA2.f22006e : bmVarA2.f22007f).a();
                m mVar2 = new m();
                mVar2.f22085a = anVarA;
                mVar2.b(cf.POSITION_START);
                arrayList.add(mVar2.c());
            }
            if (!((com.google.android.libraries.navigation.internal.aef.al) this.f22038d.b()).f16368e) {
                er erVarB3 = b(kVar.f22064b, kVar.f22070h, kVar.f22073k);
                int size2 = erVarB3.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    cj cjVar2 = (cj) erVarB3.get(i12);
                    int iA2 = ci.a(cjVar2.f13563c);
                    if (iA2 == 0) {
                        iA2 = ci.f13553a;
                    }
                    if (iA2 == ci.f13554b && (cjVar2.f13562b & 4) != 0) {
                        Resources resources2 = context.getResources();
                        cg cgVar3 = cjVar2.f13565e;
                        if (cgVar3 == null) {
                            cgVar3 = cg.f13545a;
                        }
                        boolean z19 = kVar.f22080r;
                        boolean z20 = kVar.f22071i;
                        arrayList.add(a(resources2, bn.a(cgVar3, z19, z20), cf.POSITION_END, z20, false));
                    }
                }
            }
            er erVarI = i(fVarB, context, z17, this.f22039e);
            bf bfVar = this.f22036b;
            Configuration configuration = context.getResources().getConfiguration();
            com.google.android.libraries.navigation.internal.nu.an anVar5 = kVar.f22076n;
            com.google.android.libraries.navigation.internal.ya.ar.q(anVar5);
            er erVarB4 = bfVar.b(configuration, anVar5, erVarI, er.o(arrayList), true, true, kVar.f22071i);
            dqVar2 = dqVar;
            dqVar2.c(erVarB4);
        }
        dqVar2.c(erVarG);
        com.google.android.libraries.navigation.internal.bm.b bVar = this.f22037c;
        if (kVar.f22070h) {
            bVar.c();
        }
        if (!kVar.f22071i && (anVar2 = kVar.f22076n) != null) {
            com.google.android.libraries.navigation.internal.ya.an anVarC = kVar.f22064b.c(context.getResources(), bVar);
            if (anVarC.g()) {
                dqVar2.c(this.f22036b.b(context.getResources().getConfiguration(), anVar2, er.q(anVarC.c()), lr.f40142a, Collections.unmodifiableList(((dt) dqVar2.f15117b).f11818c).isEmpty(), false, kVar.f22071i));
            }
        }
        if (kVar.f22070h || kVar.f22071i || (anVar = kVar.f22078p) == null) {
            z13 = false;
        } else {
            com.google.android.libraries.navigation.internal.ya.an anVarB2 = kVar.f22064b.b(context);
            if (anVarB2.g()) {
                dqVar2.c(this.f22036b.b(context.getResources().getConfiguration(), anVar, er.q((String) anVarB2.c()), lr.f40142a, Collections.unmodifiableList(((dt) dqVar2.f15117b).f11818c).isEmpty(), false, kVar.f22071i));
                z13 = true;
            } else {
                z13 = false;
            }
        }
        dw dwVar = (dw) ed.f11866a.q();
        com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.b bVar2 = (com.google.android.libraries.navigation.internal.ace.b) bm.f22002a.get(2);
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        dVar.f11760d = bVar2.f11546j;
        dVar.f11758b |= 2;
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
        dVar2.getClass();
        edVar.f11871e = dVar2;
        edVar.f11868b |= 8;
        if (((dt) dqVar2.f15117b).f11818c.size() > 0) {
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            ed edVar2 = (ed) dwVar.f15117b;
            dt dtVar3 = (dt) dqVar2.v();
            dtVar3.getClass();
            edVar2.f11869c = dtVar3;
            edVar2.f11868b |= 1;
        }
        j(fVarB, dwVar, z13);
        return (ed) dwVar.v();
    }
}
