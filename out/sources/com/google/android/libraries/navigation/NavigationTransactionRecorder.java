package com.google.android.libraries.navigation;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.ed;
import com.google.android.libraries.navigation.internal.wf.be;
import com.google.android.libraries.navigation.internal.wf.bf;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.maps.api.android.lib6.common.apiexception.ApiExpectedException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationTransactionRecorder {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f5602d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.NavigationTransactionRecorder");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.k f5603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.wi.b f5604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f5605c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f5606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f5607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.we.a f5608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f5609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f5610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aca.f f5611j;

    public static class TransactionException extends Exception implements ApiExpectedException {
        public TransactionException(String str) {
            super("ERROR: Unable to record transaction. ".concat(String.valueOf(str)));
        }
    }

    public NavigationTransactionRecorder(com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.aca.f fVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.we.a aVar, com.google.android.libraries.navigation.internal.wi.d dVar2, Executor executor) {
        this.f5606e = dVar;
        this.f5611j = fVar;
        this.f5607f = eVar;
        this.f5609h = bVar;
        this.f5608g = aVar;
        com.google.android.libraries.navigation.internal.wi.b bVarA = dVar2.a();
        this.f5604b = bVarA;
        this.f5610i = executor;
        if (bVarA == null) {
            dVar2.b(new j(this));
        }
    }

    private final void a(com.google.android.libraries.navigation.internal.ys.p pVar, List list) throws TransactionException {
        com.google.android.libraries.navigation.internal.wf.ao.a(list, false);
        this.f5608g.c(pVar, list);
    }

    private final void b(com.google.android.libraries.navigation.internal.aca.d dVar) {
        this.f5611j.a(dVar, new k(dVar), this.f5610i);
    }

    private final com.google.android.libraries.navigation.internal.aca.d c(int i7, Iterable iterable) {
        com.google.android.libraries.navigation.internal.aca.a aVar = (com.google.android.libraries.navigation.internal.aca.a) com.google.android.libraries.navigation.internal.aca.d.f11203a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        ((com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b).f11207d = com.google.android.libraries.navigation.internal.aca.c.a(i7);
        ed edVarB = com.google.android.libraries.navigation.internal.adj.d.b(this.f5609h.g().toEpochMilli());
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.aca.d dVar = (com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b;
        edVarB.getClass();
        dVar.f11214k = edVarB;
        dVar.f11205b |= 1;
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.aca.d dVar2 = (com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b;
        bz bzVar = dVar2.f11208e;
        if (!bzVar.c()) {
            dVar2.f11208e = bi.y(bzVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(iterable, dVar2.f11208e);
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        ((com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b).f11209f = "6.0.2";
        com.google.android.libraries.navigation.internal.ir.e eVar = this.f5607f;
        fv fvVar = new fv();
        fvVar.b(com.google.android.libraries.navigation.internal.di.l.class, new l(com.google.android.libraries.navigation.internal.di.l.class, this, com.google.android.libraries.navigation.internal.io.ap.DANGEROUS_PUBLISHER_THREAD));
        eVar.c(this, fvVar.a());
        com.google.android.libraries.navigation.internal.di.k kVar = this.f5603a;
        if (kVar != null) {
            long j7 = com.google.android.libraries.navigation.internal.yn.d.g(com.google.android.libraries.navigation.internal.yn.e.d(kVar.b(), kVar.c())).h(12).f40511b;
            if (!aVar.f15117b.G()) {
                aVar.x();
            }
            ((com.google.android.libraries.navigation.internal.aca.d) aVar.f15117b).f11212i = j7;
        }
        this.f5607f.e(this);
        return (com.google.android.libraries.navigation.internal.aca.d) aVar.v();
    }

    public static String generateTransactionId() {
        return UUID.randomUUID().toString();
    }

    public void dropoff(Waypoint waypoint, List<String> list) throws TransactionException {
        try {
            com.google.android.libraries.navigation.internal.wi.b bVar = this.f5604b;
            if (bVar == null) {
                this.f5605c.add(new be(this, waypoint, list));
                return;
            }
            if (((com.google.android.libraries.navigation.internal.wi.a) bVar).f38681a) {
                com.google.android.libraries.navigation.internal.wf.ao.a(list, false);
                a(com.google.android.libraries.navigation.internal.ys.p.aT, list);
                com.google.android.libraries.navigation.internal.sm.c.f35716a.b(this.f5609h.c(), list);
                if (this.f5606e.H().f16704b) {
                    b(c(com.google.android.libraries.navigation.internal.aca.c.f11200e, list));
                }
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public void pickup(Waypoint waypoint, List<String> list) throws TransactionException {
        try {
            com.google.android.libraries.navigation.internal.wi.b bVar = this.f5604b;
            if (bVar == null) {
                this.f5605c.add(new bf(this, waypoint, list));
                return;
            }
            if (((com.google.android.libraries.navigation.internal.wi.a) bVar).f38681a) {
                com.google.android.libraries.navigation.internal.wf.ao.a(list, false);
                a(com.google.android.libraries.navigation.internal.ys.p.aU, list);
                com.google.android.libraries.navigation.internal.sm.c.f35716a.c(this.f5609h.c(), list);
                if (this.f5606e.H().f16704b) {
                    b(c(com.google.android.libraries.navigation.internal.aca.c.f11199d, list));
                }
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }
}
