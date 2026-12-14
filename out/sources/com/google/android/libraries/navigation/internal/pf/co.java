package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.fs;
import com.google.android.libraries.navigation.internal.ace.ga;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class co {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f31640a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f31649j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gb.o f31641b = new cn();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f31642c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f31643d = ml.h();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.afa.be f31644e = new com.google.android.libraries.navigation.internal.afa.be();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f31645f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f31646g = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f31650k = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f31647h = new AtomicInteger();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pi.a f31648i = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    public co(boolean z6, com.google.android.libraries.navigation.internal.kc.b bVar) {
        this.f31649j = z6;
        this.f31640a = bVar;
    }

    public static com.google.android.libraries.navigation.internal.p.c a(com.google.android.libraries.navigation.internal.pi.a aVar) {
        return new com.google.android.libraries.navigation.internal.p.a((int) aVar.f31899a, (int) aVar.f31900b, (int) aVar.f31901c, (int) aVar.f31902d);
    }

    private final int i() {
        int i7 = this.f31650k;
        if (i7 == 0) {
            i7 = 1;
        }
        this.f31650k = i7 + 1;
        return i7;
    }

    final com.google.android.libraries.navigation.internal.ya.an b(ai aiVar) {
        com.google.android.libraries.navigation.internal.ace.ba baVar;
        com.google.android.libraries.navigation.internal.nu.c cVar;
        com.google.android.libraries.geo.mapcore.api.model.q qVar;
        int i7;
        com.google.android.libraries.navigation.internal.ya.an anVarI;
        com.google.android.libraries.navigation.internal.qj.c.f33754e.f();
        fq fqVar = aiVar.a().f11887u;
        if (fqVar == null) {
            fqVar = fq.f12061a;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(fs.f12084u);
        fqVar.h(bhVarS);
        Object objK = fqVar.A.k(bhVarS.f15126d);
        if (!((ga) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12109b) {
            aiVar.a();
            com.google.android.libraries.navigation.internal.ace.ed edVarA = aiVar.a();
            com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.ae;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            edVarA.h(bhVarS2);
            if (edVarA.A.n(bhVarS2.f15126d)) {
                com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                edVarA.h(bhVarS3);
                Object objK2 = edVarA.A.k(bhVarS3.f15126d);
                baVar = (com.google.android.libraries.navigation.internal.ace.ba) (objK2 == null ? bhVarS3.f15124b : bhVarS3.c(objK2));
            } else {
                baVar = null;
            }
            if (aiVar.r() || ((b) aiVar.A()).f31458k != null || baVar != null) {
                if (this.f31649j) {
                    com.google.android.libraries.navigation.internal.p.c cVarA = a(aiVar.f().f31912i);
                    com.google.android.libraries.navigation.internal.pi.b bVarG = aiVar.g();
                    com.google.android.libraries.navigation.internal.pi.b bVarH = aiVar.h();
                    cVar = new com.google.android.libraries.navigation.internal.nu.c(cVarA, com.google.android.libraries.navigation.internal.ya.an.h((bVarG == null || aiVar.H()) ? null : a(bVarG.f31912i)), com.google.android.libraries.navigation.internal.ya.an.h((bVarH == null || aiVar.I()) ? null : a(bVarH.f31912i)));
                } else {
                    cVar = null;
                }
                synchronized (this.f31642c) {
                    try {
                        int i8 = i();
                        ej ejVarA = aiVar.A();
                        ch chVar = ((b) ejVarA).f31453f;
                        if (chVar.h()) {
                            com.google.android.libraries.navigation.internal.ps.c cVar2 = ((m) chVar).f31816a;
                            com.google.android.libraries.navigation.internal.ya.ar.q(cVar2);
                            qVar = new com.google.android.libraries.geo.mapcore.api.model.q(cVar2.f32601a);
                        } else {
                            qVar = null;
                        }
                        List list = this.f31642c;
                        cm cmVar = (cm) this.f31641b.c();
                        int iZ = aiVar.z();
                        if (aiVar.I() && aiVar.H()) {
                            i7 = ck.f31628d;
                        } else if (aiVar.H()) {
                            i7 = ck.f31626b;
                        } else {
                            i7 = aiVar.I() ? ck.f31627c : ck.f31625a;
                        }
                        cmVar.f31633a = iZ;
                        cmVar.f31634b = ejVarA;
                        if (i7 == 0) {
                            throw null;
                        }
                        cmVar.f31639g = i7;
                        cmVar.f31635c = i8;
                        cmVar.f31637e = qVar;
                        cmVar.f31636d = baVar;
                        cmVar.f31638f = cVar;
                        list.add(cmVar);
                        anVarI = com.google.android.libraries.navigation.internal.ya.an.i(new p(i8));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return anVarI;
            }
        }
        return com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    final void c() {
        synchronized (this.f31642c) {
            try {
                for (cm cmVar : this.f31642c) {
                    cmVar.b();
                    this.f31641b.g(cmVar);
                }
                this.f31642c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            this.f31644e.clear();
            this.f31645f.clear();
            this.f31646g.clear();
        }
    }

    final void d(cm cmVar) {
        if (this.f31646g.containsKey(Integer.valueOf(cmVar.f31633a))) {
            return;
        }
        Map map = this.f31646g;
        Integer numValueOf = Integer.valueOf(cmVar.f31633a);
        com.google.android.libraries.navigation.internal.ace.ba baVar = cmVar.f31636d;
        com.google.android.libraries.navigation.internal.ya.ar.q(baVar);
        map.put(numValueOf, baVar);
    }

    final void e(int i7) {
        synchronized (this.f31642c) {
            List list = this.f31642c;
            cm cmVar = (cm) this.f31641b.c();
            cmVar.f31633a = i7;
            cmVar.f31635c = -559038737;
            cmVar.f31634b = null;
            cmVar.f31639g = 7;
            cmVar.f31637e = null;
            cmVar.f31636d = null;
            cmVar.f31638f = null;
            list.add(cmVar);
        }
    }

    final synchronized void f() {
        this.f31645f.clear();
    }

    final synchronized boolean g(int i7) {
        return this.f31644e.c(i7) || this.f31646g.containsKey(Integer.valueOf(i7));
    }

    final void h(ej ejVar, int i7) {
        fq fqVar = ejVar.n().f11887u;
        if (fqVar == null) {
            fqVar = fq.f12061a;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(fs.f12084u);
        fqVar.h(bhVarS);
        Object objK = fqVar.A.k(bhVarS.f15126d);
        if (((ga) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12109b || ejVar.r() == null) {
            return;
        }
        synchronized (this.f31642c) {
            try {
                int i8 = i();
                List list = this.f31642c;
                cm cmVar = (cm) this.f31641b.c();
                cmVar.f31633a = -559038737;
                cmVar.f31634b = ejVar;
                if (i7 == 0) {
                    throw null;
                }
                cmVar.f31639g = i7;
                cmVar.f31635c = i8;
                cmVar.f31637e = null;
                cmVar.f31636d = null;
                cmVar.f31638f = null;
                list.add(cmVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
