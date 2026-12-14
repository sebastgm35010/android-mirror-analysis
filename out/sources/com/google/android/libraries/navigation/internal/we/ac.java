package com.google.android.libraries.navigation.internal.we;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.ed;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ac implements aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f38204a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.we.ac");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f38205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wi.d f38206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f38207d;

    public ac(f fVar, x xVar, com.google.android.libraries.navigation.internal.wi.d dVar) {
        this.f38207d = fVar;
        this.f38205b = xVar;
        this.f38206c = dVar;
    }

    private final void d(com.google.android.libraries.navigation.internal.adr.a aVar) {
        com.google.android.libraries.navigation.internal.adr.g gVar = (com.google.android.libraries.navigation.internal.adr.g) com.google.android.libraries.navigation.internal.adr.h.f15535a.q();
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        com.google.android.libraries.navigation.internal.adr.h hVar = (com.google.android.libraries.navigation.internal.adr.h) gVar.f15117b;
        com.google.android.libraries.navigation.internal.adr.d dVar = (com.google.android.libraries.navigation.internal.adr.d) aVar.v();
        dVar.getClass();
        hVar.f15539d = dVar;
        hVar.f15538c = 5;
        this.f38206c.b(new ab(this, gVar));
    }

    @Override // com.google.android.libraries.navigation.internal.we.aa
    public final void a(com.google.android.libraries.navigation.internal.ys.p pVar) {
        com.google.android.libraries.navigation.internal.adr.a aVar = (com.google.android.libraries.navigation.internal.adr.a) com.google.android.libraries.navigation.internal.adr.d.f15528a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        ((com.google.android.libraries.navigation.internal.adr.d) aVar.f15117b).f15532d = pVar.f40853a;
        d(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.we.aa
    public final void b(com.google.android.libraries.navigation.internal.ys.p pVar, List list) {
        com.google.android.libraries.navigation.internal.adr.a aVar = (com.google.android.libraries.navigation.internal.adr.a) com.google.android.libraries.navigation.internal.adr.d.f15528a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        ((com.google.android.libraries.navigation.internal.adr.d) aVar.f15117b).f15532d = pVar.f40853a;
        com.google.android.libraries.navigation.internal.adr.b bVar = (com.google.android.libraries.navigation.internal.adr.b) com.google.android.libraries.navigation.internal.adr.c.f15525a.q();
        if (!bVar.f15117b.G()) {
            bVar.x();
        }
        com.google.android.libraries.navigation.internal.adr.c cVar = (com.google.android.libraries.navigation.internal.adr.c) bVar.f15117b;
        bz bzVar = cVar.f15527b;
        if (!bzVar.c()) {
            cVar.f15527b = bi.y(bzVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(list, cVar.f15527b);
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        com.google.android.libraries.navigation.internal.adr.d dVar = (com.google.android.libraries.navigation.internal.adr.d) aVar.f15117b;
        com.google.android.libraries.navigation.internal.adr.c cVar2 = (com.google.android.libraries.navigation.internal.adr.c) bVar.v();
        cVar2.getClass();
        dVar.f15531c = cVar2;
        dVar.f15530b = 4;
        d(aVar);
    }

    public final void c(com.google.android.libraries.navigation.internal.adr.g gVar, Long l6) {
        ed edVarB;
        if (l6 != null) {
            long jLongValue = l6.longValue();
            if (!gVar.f15117b.G()) {
                gVar.x();
            }
            com.google.android.libraries.navigation.internal.adr.h hVar = (com.google.android.libraries.navigation.internal.adr.h) gVar.f15117b;
            com.google.android.libraries.navigation.internal.adr.h hVar2 = com.google.android.libraries.navigation.internal.adr.h.f15535a;
            hVar.f15537b |= 4;
            hVar.f15542g = jLongValue;
        }
        String strA = this.f38205b.a();
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        com.google.android.libraries.navigation.internal.adr.h hVar3 = (com.google.android.libraries.navigation.internal.adr.h) gVar.f15117b;
        com.google.android.libraries.navigation.internal.adr.h hVar4 = com.google.android.libraries.navigation.internal.adr.h.f15535a;
        strA.getClass();
        hVar3.f15537b |= 2;
        hVar3.f15541f = strA;
        Method method = com.google.android.libraries.navigation.internal.adj.d.f15363a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, new Object[0]);
                edVarB = com.google.android.libraries.navigation.internal.adj.d.c(((Long) com.google.android.libraries.navigation.internal.adj.d.f15364b.invoke(objInvoke, new Object[0])).longValue(), ((Integer) com.google.android.libraries.navigation.internal.adj.d.f15365c.invoke(objInvoke, new Object[0])).intValue());
            } catch (Throwable th) {
                throw new AssertionError(th);
            }
        } else {
            edVarB = com.google.android.libraries.navigation.internal.adj.d.b(System.currentTimeMillis());
        }
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        com.google.android.libraries.navigation.internal.adr.h hVar5 = (com.google.android.libraries.navigation.internal.adr.h) gVar.f15117b;
        edVarB.getClass();
        hVar5.f15540e = edVarB;
        hVar5.f15537b |= 1;
        this.f38207d.b((com.google.android.libraries.navigation.internal.adr.h) gVar.v());
    }
}
