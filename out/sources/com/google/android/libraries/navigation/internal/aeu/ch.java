package com.google.android.libraries.navigation.internal.aeu;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class ch implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aer.bw f18634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ci f18635b;

    public ch(ci ciVar, com.google.android.libraries.navigation.internal.aer.bw bwVar) {
        this.f18634a = bwVar;
        this.f18635b = ciVar;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x021e  */
    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.aer.cl clVarA;
        Object obj;
        ci ciVar = this.f18635b;
        co coVar = ciVar.f18638c;
        if (coVar.f18669n != ciVar.f18637b) {
            return;
        }
        com.google.android.libraries.navigation.internal.aer.bw bwVar = this.f18634a;
        com.google.android.libraries.navigation.internal.aer.g gVar = coVar.f18680y;
        List list = bwVar.f18393a;
        gVar.b(1, "Resolved address: {0}, config={1}", list, bwVar.f18394b);
        co coVar2 = this.f18635b.f18638c;
        if (coVar2.H != 2) {
            coVar2.f18680y.b(2, "Address resolved: {0}", list);
            this.f18635b.f18638c.H = 2;
        }
        com.google.android.libraries.navigation.internal.aer.bw bwVar2 = this.f18634a;
        ec ecVar = (ec) bwVar2.f18394b.a(ef.f18812b);
        com.google.android.libraries.navigation.internal.aer.ah ahVar = (com.google.android.libraries.navigation.internal.aer.ah) this.f18634a.f18394b.a(com.google.android.libraries.navigation.internal.aer.ah.f18331a);
        com.google.android.libraries.navigation.internal.aer.bs bsVar = bwVar2.f18395c;
        cz czVar = (bsVar == null || (obj = bsVar.f18389b) == null) ? null : (cz) obj;
        com.google.android.libraries.navigation.internal.aer.cl clVar = bsVar != null ? bsVar.f18388a : null;
        co coVar3 = this.f18635b.f18638c;
        if (coVar3.E) {
            if (czVar != null) {
                if (ahVar != null) {
                    coVar3.A.b(ahVar);
                    if (czVar.a() != null) {
                        this.f18635b.f18638c.f18680y.a(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
                    }
                } else {
                    coVar3.A.b(czVar.a());
                }
            } else if (clVar == null) {
                cj cjVar = coVar3.A;
                czVar = co.f18659d;
                cjVar.b(null);
            } else {
                if (!coVar3.D) {
                    coVar3.f18680y.a(2, "Fallback to error due to invalid first service config without default config");
                    this.f18635b.a(bsVar.f18388a);
                    if (ecVar != null) {
                        ecVar.a(bsVar.f18388a);
                        return;
                    }
                    return;
                }
                czVar = coVar3.B;
            }
            if (!czVar.equals(this.f18635b.f18638c.B)) {
                ci ciVar2 = this.f18635b;
                Object[] objArr = new Object[1];
                objArr[0] = czVar == co.f18659d ? " to empty" : "";
                ciVar2.f18638c.f18680y.b(2, "Service config changed{0}", objArr);
                co coVar4 = this.f18635b.f18638c;
                coVar4.B = czVar;
                coVar4.G.f18616a = czVar.f18731a;
            }
            try {
                this.f18635b.f18638c.D = true;
            } catch (RuntimeException e7) {
                ci ciVar3 = this.f18635b;
                co.f18656a.logp(Level.WARNING, "io.grpc.internal.ManagedChannelImpl$NameResolverListener$1NamesResolved", "run", "[" + String.valueOf(ciVar3.f18638c.f18661f) + "] Unexpected exception from parsing service config", (Throwable) e7);
            }
        } else {
            if (czVar != null) {
                coVar3.f18680y.a(2, "Service config from name resolver discarded by channel settings");
            }
            ci ciVar4 = this.f18635b;
            czVar = co.f18659d;
            if (ahVar != null) {
                ciVar4.f18638c.f18680y.a(2, "Config selector from name resolver discarded by channel settings");
            }
            this.f18635b.f18638c.A.b(czVar.a());
        }
        com.google.android.libraries.navigation.internal.aer.bw bwVar3 = this.f18634a;
        ci ciVar5 = this.f18635b;
        if (ciVar5.f18636a == ciVar5.f18638c.f18671p) {
            com.google.android.libraries.navigation.internal.aer.a aVar = new com.google.android.libraries.navigation.internal.aer.a(bwVar3.f18394b);
            com.google.android.libraries.navigation.internal.aer.b bVar = com.google.android.libraries.navigation.internal.aer.ah.f18331a;
            if (aVar.f18303a.f18398b.containsKey(bVar)) {
                IdentityHashMap identityHashMap = new IdentityHashMap(aVar.f18303a.f18398b);
                identityHashMap.remove(bVar);
                aVar.f18303a = new com.google.android.libraries.navigation.internal.aer.c(identityHashMap);
            }
            IdentityHashMap identityHashMap2 = aVar.f18304b;
            if (identityHashMap2 != null) {
                identityHashMap2.remove(bVar);
            }
            Map map = czVar.f18733c;
            if (map != null) {
                aVar.b(com.google.android.libraries.navigation.internal.aer.az.f18355a, map);
                aVar.a();
            }
            com.google.android.libraries.navigation.internal.aer.c cVarA = aVar.a();
            c cVar = this.f18635b.f18636a.f18630a;
            com.google.android.libraries.navigation.internal.aer.au auVar = new com.google.android.libraries.navigation.internal.aer.au();
            auVar.f18349a = list;
            auVar.f18350b = cVarA;
            auVar.f18351c = czVar.f18732b;
            com.google.android.libraries.navigation.internal.aer.av avVarA = auVar.a();
            ei eiVar = (ei) avVarA.f18354c;
            if (eiVar == null) {
                try {
                    h hVar = cVar.f18621d;
                    String str = hVar.f18839b;
                    com.google.android.libraries.navigation.internal.aer.ba baVarA = hVar.f18838a.a(str);
                    if (baVarA == null) {
                        throw new g("Trying to load '" + str + "' because using default policy, but it's unavailable");
                    }
                    eiVar = new ei(baVarA, null);
                } catch (g e8) {
                    cVar.f18618a.f(com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE, new e(com.google.android.libraries.navigation.internal.aer.cl.f18432e.b(e8.getMessage())));
                    cVar.f18619b.e();
                    cVar.f18620c = null;
                    cVar.f18619b = new f();
                    clVarA = com.google.android.libraries.navigation.internal.aer.cl.f18429b;
                }
            }
            com.google.android.libraries.navigation.internal.aer.ba baVar = cVar.f18620c;
            if (baVar != null) {
                if (!eiVar.f18821a.c().equals(baVar.c())) {
                    cVar.f18618a.f(com.google.android.libraries.navigation.internal.aer.r.CONNECTING, new d());
                    cVar.f18619b.e();
                    com.google.android.libraries.navigation.internal.aer.ba baVar2 = eiVar.f18821a;
                    cVar.f18620c = baVar2;
                    com.google.android.libraries.navigation.internal.aer.az azVar = cVar.f18619b;
                    cVar.f18619b = baVar2.a(cVar.f18618a);
                    cVar.f18618a.a().b(2, "Load balancer changed from {0} to {1}", azVar.getClass().getSimpleName(), cVar.f18619b.getClass().getSimpleName());
                }
            } else {
                cVar.f18618a.f(com.google.android.libraries.navigation.internal.aer.r.CONNECTING, new d());
                cVar.f18619b.e();
                com.google.android.libraries.navigation.internal.aer.ba baVar3 = eiVar.f18821a;
                cVar.f18620c = baVar3;
                com.google.android.libraries.navigation.internal.aer.az azVar2 = cVar.f18619b;
                cVar.f18619b = baVar3.a(cVar.f18618a);
                cVar.f18618a.a().b(2, "Load balancer changed from {0} to {1}", azVar2.getClass().getSimpleName(), cVar.f18619b.getClass().getSimpleName());
            }
            Object obj2 = eiVar.f18822b;
            if (obj2 != null) {
                cVar.f18618a.a().b(1, "Load-balancing config: {0}", eiVar.f18822b);
            }
            com.google.android.libraries.navigation.internal.aer.az azVar3 = cVar.f18619b;
            com.google.android.libraries.navigation.internal.aer.au auVar2 = new com.google.android.libraries.navigation.internal.aer.au();
            auVar2.f18349a = avVarA.f18352a;
            auVar2.f18350b = avVarA.f18353b;
            auVar2.f18351c = obj2;
            clVarA = azVar3.a(auVar2.a());
            if (ecVar != null) {
                ecVar.a(clVarA);
            }
        }
    }
}
