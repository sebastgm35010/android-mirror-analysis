package com.google.android.libraries.navigation.internal.aaf;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.libraries.navigation.internal.aef.kg;
import com.google.android.libraries.navigation.internal.aef.mf;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class eg implements com.google.android.libraries.navigation.internal.nv.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public mf f6567a = mf.f17574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acg.af f6568b = com.google.android.libraries.navigation.internal.acg.af.f12558a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nv.t f6569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ eh f6570d;

    public eg(eh ehVar) {
        this.f6570d = ehVar;
        com.google.android.libraries.navigation.internal.nv.r rVar = new com.google.android.libraries.navigation.internal.nv.r();
        com.google.android.libraries.navigation.internal.aeo.j jVar = com.google.android.libraries.navigation.internal.aeo.j.f18266a;
        if (jVar.a().a()) {
            rVar.f29653a = com.google.android.libraries.navigation.internal.yc.fu.p(com.google.android.libraries.navigation.internal.acg.bo.ROADMAP, com.google.android.libraries.navigation.internal.acg.bo.ROADMAP_DARK);
        }
        if (jVar.a().b()) {
            rVar.f29654b = com.google.android.libraries.navigation.internal.yc.fu.p(com.google.android.libraries.navigation.internal.acg.bo.ROADMAP, com.google.android.libraries.navigation.internal.acg.bo.ROADMAP_DARK);
        }
        this.f6569c = new com.google.android.libraries.navigation.internal.nv.t(rVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.p
    public final com.google.android.libraries.navigation.internal.nv.j a() {
        com.google.android.libraries.navigation.internal.nv.a aVar = new com.google.android.libraries.navigation.internal.nv.a();
        aVar.c(65.0f);
        aVar.b(true);
        return aVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nv.p
    public final com.google.android.libraries.navigation.internal.nv.l b() {
        com.google.android.libraries.navigation.internal.nv.c cVar = new com.google.android.libraries.navigation.internal.nv.c();
        cVar.G(true);
        cVar.F(true);
        cVar.m(false);
        cVar.n(true);
        cVar.i(false);
        cVar.s(false);
        cVar.z(false);
        cVar.p(false);
        cVar.k(false);
        cVar.r(false);
        cVar.w(false);
        cVar.g(false);
        cVar.l(false);
        cVar.x(false);
        cVar.u(false);
        cVar.j(false);
        cVar.J(com.google.android.libraries.navigation.internal.abd.bf.f9990c);
        cVar.B(false);
        cVar.C(false);
        cVar.D(false);
        cVar.q(false);
        cVar.o(false);
        com.google.android.libraries.navigation.internal.aeo.m.f18270a.a().c();
        cVar.e(false);
        cVar.E(PlaybackStateCompat.ACTION_PREPARE_FROM_URI);
        cVar.b(false);
        cVar.f(false);
        cVar.H();
        cVar.v();
        cVar.f29529a = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        cVar.t(false);
        cVar.h(false);
        cVar.I(-1L);
        cVar.y(false);
        cVar.d(false);
        cVar.A(false);
        cVar.c(false);
        return cVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nv.p
    public final synchronized com.google.android.libraries.navigation.internal.nv.n c() {
        com.google.android.libraries.navigation.internal.nv.e eVar;
        eVar = new com.google.android.libraries.navigation.internal.nv.e();
        eVar.k(this.f6567a.f17581h);
        eVar.l(false);
        eVar.d(false);
        eVar.c(com.google.android.libraries.navigation.internal.afa.fc.f19260a);
        eVar.r(false);
        eVar.q(30);
        eVar.f(false);
        eVar.b(false);
        eVar.v(0);
        eVar.u(false);
        eVar.n(false);
        eVar.m(false);
        eVar.s(false);
        eVar.j(false);
        eVar.o(false);
        eVar.t(false);
        eVar.h(false);
        eVar.p(0);
        eVar.g(false);
        eVar.i(false);
        eVar.e(false);
        return eVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nv.p
    public final synchronized com.google.android.libraries.navigation.internal.nv.t d() {
        return this.f6569c;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.p
    public final synchronized com.google.android.libraries.navigation.internal.nv.v e() {
        com.google.android.libraries.navigation.internal.nv.g gVar;
        gVar = new com.google.android.libraries.navigation.internal.nv.g();
        gVar.d(true);
        gVar.b(false);
        gVar.h(1.5f);
        gVar.i(0.0f);
        gVar.n(300);
        gVar.j(false);
        gVar.c(false);
        gVar.m(kg.f17386b);
        gVar.k(10080);
        gVar.l(43200);
        gVar.o(false);
        gVar.e(com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().k());
        gVar.f(false);
        gVar.g(false);
        return gVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nv.p
    public final synchronized com.google.android.libraries.navigation.internal.acg.af f() {
        return this.f6568b;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    public final void g(com.google.android.libraries.navigation.internal.abd.cg cgVar) {
        boolean z6;
        boolean z7;
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.nv.t tVar = this.f6569c;
                z6 = false;
                if (cgVar != null) {
                    if ((cgVar.f10083b & 1) == 0) {
                        z7 = false;
                    } else {
                        com.google.android.libraries.navigation.internal.abd.by byVar = cgVar.f10084c;
                        if (byVar == null) {
                            byVar = com.google.android.libraries.navigation.internal.abd.by.f10066a;
                        }
                        if (byVar.f10068b.isEmpty()) {
                            z7 = false;
                        } else {
                            com.google.android.libraries.navigation.internal.abd.by byVar2 = cgVar.f10084c;
                            if (byVar2 == null) {
                                byVar2 = com.google.android.libraries.navigation.internal.abd.by.f10066a;
                            }
                            z7 = false;
                            for (com.google.android.libraries.navigation.internal.abd.ca caVar : byVar2.f10068b) {
                                String str = caVar.f10074d;
                                if (!tVar.f29659b.containsKey(str)) {
                                    tVar.f29659b.put(str, new HashSet());
                                }
                                Set set = (Set) tVar.f29659b.get(str);
                                com.google.android.libraries.navigation.internal.acg.al alVar = caVar.f10073c;
                                if (alVar == null) {
                                    alVar = com.google.android.libraries.navigation.internal.acg.al.f12593a;
                                }
                                set.add(alVar);
                                for (String str2 : caVar.f10072b) {
                                    if (!tVar.f29658a.containsKey(str2)) {
                                        tVar.f29658a.put(str2, new com.google.android.libraries.navigation.internal.nv.s());
                                    }
                                    com.google.android.libraries.navigation.internal.acg.al alVar2 = caVar.f10073c;
                                    if (alVar2 == null) {
                                        alVar2 = com.google.android.libraries.navigation.internal.acg.al.f12593a;
                                    }
                                    com.google.android.libraries.navigation.internal.acg.an anVarB = com.google.android.libraries.navigation.internal.acg.an.b(alVar2.f12596c);
                                    if (anVarB == null) {
                                        anVarB = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                                    }
                                    Map mapD = tVar.d(str2);
                                    if (!str.equals(mapD.get(anVarB))) {
                                        mapD.put(anVarB, str);
                                        ((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str2)).f29655a = mapD;
                                        z7 = true;
                                    }
                                }
                            }
                        }
                    }
                    for (Map.Entry entry : Collections.unmodifiableMap(cgVar.f10085d).entrySet()) {
                        String str3 = (String) entry.getKey();
                        com.google.android.libraries.navigation.internal.adh.bz<com.google.android.libraries.navigation.internal.acg.bp> bzVar = ((com.google.android.libraries.navigation.internal.abd.bu) entry.getValue()).f10059c;
                        if (!tVar.f29658a.containsKey(str3)) {
                            tVar.f29658a.put(str3, new com.google.android.libraries.navigation.internal.nv.s());
                        }
                        for (com.google.android.libraries.navigation.internal.acg.bp bpVar : bzVar) {
                            int i7 = bpVar.f12747b;
                            if ((i7 & 1) != 0 && (i7 & 2) != 0) {
                                com.google.android.libraries.navigation.internal.acg.bo boVarB = com.google.android.libraries.navigation.internal.acg.bo.b(bpVar.f12748c);
                                if (boVarB == null) {
                                    boVarB = com.google.android.libraries.navigation.internal.acg.bo.UNKNOWN;
                                }
                                if (tVar.f(boVarB)) {
                                    Map map = ((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str3)).f29656b;
                                    com.google.android.libraries.navigation.internal.acg.bo boVarB2 = com.google.android.libraries.navigation.internal.acg.bo.b(bpVar.f12748c);
                                    if (boVarB2 == null) {
                                        boVarB2 = com.google.android.libraries.navigation.internal.acg.bo.UNKNOWN;
                                    }
                                    if (!Objects.equals((String) map.get(boVarB2), bpVar.f12749d)) {
                                        Map map2 = ((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str3)).f29656b;
                                        com.google.android.libraries.navigation.internal.acg.bo boVarB3 = com.google.android.libraries.navigation.internal.acg.bo.b(bpVar.f12748c);
                                        if (boVarB3 == null) {
                                            boVarB3 = com.google.android.libraries.navigation.internal.acg.bo.UNKNOWN;
                                        }
                                        map2.put(boVarB3, bpVar.f12749d);
                                        z6 = true;
                                    }
                                }
                            }
                        }
                        com.google.android.libraries.navigation.internal.abd.bn bnVar = ((com.google.android.libraries.navigation.internal.abd.bu) entry.getValue()).f10061e;
                        if (bnVar == null) {
                            bnVar = com.google.android.libraries.navigation.internal.abd.bn.f10021a;
                        }
                        Integer numValueOf = Integer.valueOf(bnVar.f10024c);
                        com.google.android.libraries.navigation.internal.abd.bn bnVar2 = ((com.google.android.libraries.navigation.internal.abd.bu) entry.getValue()).f10061e;
                        if (bnVar2 == null) {
                            bnVar2 = com.google.android.libraries.navigation.internal.abd.bn.f10021a;
                        }
                        if ((bnVar2.f10023b & 1) != 0 && !numValueOf.equals(((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str3)).f29657c)) {
                            ((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str3)).f29657c = numValueOf;
                            z6 = true;
                        }
                        com.google.android.libraries.navigation.internal.abd.br brVar = ((com.google.android.libraries.navigation.internal.abd.bu) entry.getValue()).f10060d;
                        if (brVar == null) {
                            brVar = com.google.android.libraries.navigation.internal.abd.br.f10047a;
                        }
                        boolean z8 = brVar.f10049b;
                        if (((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str3)).a() && bzVar.isEmpty()) {
                            ((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str3)).f29656b.clear();
                            ((com.google.android.libraries.navigation.internal.nv.s) tVar.f29658a.get(str3)).f29657c = null;
                            z6 = true;
                        }
                    }
                    z6 |= z7;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            for (Runnable runnable : this.f6570d.f6573b.values()) {
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }
}
