package com.google.android.libraries.navigation.internal.pa;

import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.geo.mapcore.renderer.az;
import com.google.android.libraries.navigation.internal.ow.er;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lx;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements com.google.android.libraries.navigation.internal.oy.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31018a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ir.e f31020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f31021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f31022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.oj.t f31023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f31024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ax f31025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f31026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private x f31027j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private gn f31030m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private er f31031n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qw.j f31019b = new com.google.android.libraries.navigation.internal.qw.j();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private fu f31028k = lx.f40159a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f31029l = new HashSet();

    public y(k kVar) {
        this.f31018a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final int a(com.google.android.libraries.geo.mapcore.api.model.i iVar) {
        int i7;
        synchronized (this) {
            j jVar = (j) this.f31018a.f30983b.f(iVar);
            i7 = jVar == null ? -1 : jVar.f30981b;
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final com.google.android.libraries.navigation.internal.pb.a b() {
        com.google.android.libraries.navigation.internal.pb.a aVar;
        synchronized (this) {
            aVar = this.f31018a.f30982a;
        }
        return aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final Map c() {
        HashMap map;
        synchronized (this) {
            try {
                k kVar = this.f31018a;
                map = new HashMap();
                for (j jVar : kVar.f30983b.i()) {
                    map.put(jVar.f30980a.f(), Integer.valueOf(jVar.f30981b));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final synchronized void d(com.google.android.libraries.navigation.internal.oy.a aVar) {
        this.f31029l.add(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final void e(com.google.android.libraries.geo.mapcore.api.model.i iVar) {
        if (j()) {
            final long jA = this.f31019b.a();
            synchronized (this) {
                try {
                    h hVar = this.f31021d;
                    if (hVar == null) {
                        return;
                    }
                    hVar.c(iVar, new e() { // from class: com.google.android.libraries.navigation.internal.pa.v
                        @Override // com.google.android.libraries.navigation.internal.pa.r
                        public final void a(Object obj) {
                            this.f31012a.m(null, (com.google.android.libraries.navigation.internal.pb.a) obj, jA);
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final synchronized void f(com.google.android.libraries.navigation.internal.oy.a aVar) {
        this.f31029l.remove(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final void g(Map map) {
        synchronized (this) {
            try {
                k kVar = this.f31018a;
                for (String str : map.keySet()) {
                    com.google.android.libraries.geo.mapcore.api.model.i iVarA = com.google.android.libraries.geo.mapcore.api.model.i.a(str);
                    if (iVarA != null) {
                        kVar.f30983b.m(iVarA, new j(iVarA, ((Integer) map.get(str)).intValue()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final synchronized void h(com.google.android.libraries.geo.mapcore.api.model.i iVar) {
        h hVar;
        if (j() && (hVar = this.f31021d) != null) {
            hVar.f30974c.a(iVar, new r() { // from class: com.google.android.libraries.navigation.internal.pa.w
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.libraries.navigation.internal.pa.r
                public final void a(Object obj) {
                    h hVar2;
                    final y yVar = this.f31014a;
                    final com.google.android.libraries.navigation.internal.pb.c cVar = (com.google.android.libraries.navigation.internal.pb.c) obj;
                    synchronized (yVar) {
                        hVar2 = yVar.f31021d;
                    }
                    if (hVar2 == null) {
                        return;
                    }
                    com.google.android.libraries.navigation.internal.qw.j jVar = yVar.f31019b;
                    com.google.android.libraries.navigation.internal.yc.er erVar = cVar.f31044b;
                    int i7 = ((lr) erVar).f40144c;
                    final long jA = jVar.a();
                    for (int i8 = 0; i8 < i7; i8++) {
                        hVar2.c((com.google.android.libraries.geo.mapcore.api.model.i) erVar.get(i8), new e() { // from class: com.google.android.libraries.navigation.internal.pa.t
                            @Override // com.google.android.libraries.navigation.internal.pa.r
                            public final void a(Object obj2) {
                                yVar.m(cVar, (com.google.android.libraries.navigation.internal.pb.a) obj2, jA);
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final void i(Set set) {
        if (!j() || set.equals(this.f31028k)) {
            return;
        }
        this.f31028k = fu.n(set);
    }

    @Override // com.google.android.libraries.navigation.internal.oy.b
    public final synchronized boolean j() {
        return this.f31024g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.libraries.navigation.internal.pb.c k(com.google.android.libraries.navigation.internal.pb.c cVar, com.google.android.libraries.navigation.internal.pb.a aVar) {
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.pb.c cVarA = this.f31018a.a(aVar);
                int i7 = -1;
                if (cVar != null) {
                    com.google.android.libraries.geo.mapcore.api.model.i iVarA = cVar.a();
                    int i8 = 0;
                    while (true) {
                        com.google.android.libraries.navigation.internal.yc.er erVar = aVar.f31034b;
                        if (i8 < ((lr) erVar).f40144c) {
                            if (iVarA.equals(((com.google.android.libraries.navigation.internal.pb.c) erVar.get(i8)).a())) {
                                i7 = i8;
                                break;
                            }
                            i8++;
                        } else {
                            break;
                        }
                    }
                }
                k kVar = this.f31018a;
                com.google.android.libraries.geo.mapcore.api.model.i iVar = aVar.f31033a;
                j jVar = (j) kVar.f30983b.e(iVar);
                if (jVar != null && jVar.f30981b == i7) {
                    return null;
                }
                kVar.f30983b.m(iVar, new j(iVar, i7));
                boolean zEquals = aVar.equals(this.f31018a.f30982a);
                nj njVarListIterator = l().listIterator();
                while (njVarListIterator.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.oy.a) njVarListIterator.next()).g(aVar);
                }
                synchronized (this) {
                    try {
                        p pVar = this.f31022e;
                        if (pVar != null) {
                            pVar.b(this.f31018a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                er erVar2 = this.f31031n;
                if (erVar2 != null) {
                    erVar2.f30705a.r();
                }
                if (zEquals) {
                    q(cVar);
                }
                return cVarA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized fu l() {
        return fu.n(this.f31029l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void m(com.google.android.libraries.navigation.internal.pb.c cVar, com.google.android.libraries.navigation.internal.pb.a aVar, long j7) {
        com.google.android.libraries.navigation.internal.qw.j jVar = this.f31019b;
        Map map = jVar.f33921a;
        com.google.android.libraries.geo.mapcore.api.model.i iVar = aVar.f31033a;
        synchronized (map) {
            if (!jVar.f33921a.containsKey(iVar) || ((Long) jVar.f33921a.get(iVar)).longValue() <= j7) {
                jVar.f33921a.put(iVar, Long.valueOf(j7));
                final com.google.android.libraries.navigation.internal.pb.c cVarK = k(cVar, aVar);
                if (cVarK != null) {
                    synchronized (this) {
                        h hVar = this.f31021d;
                        if (hVar != null) {
                            int i7 = 0;
                            while (true) {
                                com.google.android.libraries.navigation.internal.yc.er erVar = cVarK.f31044b;
                                if (i7 >= ((lr) erVar).f40144c) {
                                    break;
                                }
                                com.google.android.libraries.geo.mapcore.api.model.i iVar2 = (com.google.android.libraries.geo.mapcore.api.model.i) erVar.get(i7);
                                if (!iVar2.equals(aVar.f31033a)) {
                                    hVar.c(iVar2, new e() { // from class: com.google.android.libraries.navigation.internal.pa.u
                                        @Override // com.google.android.libraries.navigation.internal.pa.r
                                        public final void a(Object obj) {
                                            com.google.android.libraries.navigation.internal.pb.c cVarA;
                                            y yVar = this.f31010a;
                                            com.google.android.libraries.navigation.internal.pb.a aVar2 = (com.google.android.libraries.navigation.internal.pb.a) obj;
                                            synchronized (yVar) {
                                                cVarA = yVar.f31018a.a(aVar2);
                                            }
                                            if (cVarA != null) {
                                                if (cVarA.a().equals(cVarK.a())) {
                                                    yVar.k(null, aVar2);
                                                }
                                            }
                                        }
                                    });
                                }
                                i7++;
                            }
                        }
                    }
                }
            }
        }
    }

    public final synchronized void n(com.google.android.libraries.navigation.internal.ir.e eVar, h hVar, b bVar) {
        this.f31020c = eVar;
        this.f31021d = hVar;
        this.f31026i = bVar;
    }

    final synchronized void o(com.google.android.libraries.navigation.internal.oj.t tVar) {
        b bVar;
        try {
            if (j() && (tVar.f30014a & 4) == 0 && (bVar = this.f31026i) != null && this.f31022e != null) {
                synchronized (bVar) {
                    if (!bVar.f30960e) {
                        return;
                    }
                    bVar.f30962g = tVar.v();
                    if (!b.d(bVar.f30962g, 17)) {
                        bVar.c(lx.f40159a, null);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    bx.j(tVar.t().f3724c, 14, arrayList, null);
                    bVar.c(arrayList, tVar);
                    com.google.android.libraries.geo.mapcore.renderer.x xVar = bVar.f30962g;
                    final h hVar = bVar.f30956a;
                    Collection collectionA = bVar.a();
                    a aVar = new a(bVar, xVar);
                    HashSet<bx> hashSet = new HashSet();
                    Iterator it = collectionA.iterator();
                    while (it.hasNext()) {
                        hashSet.add(((bx) it.next()).h(14));
                    }
                    for (final bx bxVar : hashSet) {
                        boolean z6 = false;
                        if (bxVar.f32585a < 14) {
                            int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
                            aVar.a(bxVar, 0, lr.f40142a);
                            return;
                        }
                        synchronized (hVar) {
                            try {
                                List arrayList2 = (List) hVar.f30976e.get(bxVar);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    hVar.f30976e.put(bxVar, arrayList2);
                                    z6 = true;
                                }
                                arrayList2.add(aVar);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z6) {
                            hVar.f30975d.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pa.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    hVar.b(bxVar);
                                }
                            });
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void p() {
        gn gnVar;
        try {
            com.google.android.libraries.navigation.internal.qj.c.f33751b.f();
            if (this.f31024g) {
                b bVar = this.f31026i;
                if (bVar != null) {
                    bVar.c(lx.f40159a, null);
                    this.f31026i.f30957b = null;
                }
                x xVar = this.f31027j;
                if (xVar != null && (gnVar = this.f31030m) != null) {
                    gnVar.e(xVar);
                }
                this.f31027j = null;
                h hVar = this.f31021d;
                if (hVar != null) {
                    hVar.f30972a.k();
                    hVar.f30973b.f31005a.k();
                    hVar.f30974c.f31005a.k();
                }
                this.f31024g = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public final void q(com.google.android.libraries.navigation.internal.pb.c cVar) {
        ax axVar = this.f31025h;
        if (axVar != null) {
            if (cVar != null && cVar.f31047e.f31052c < 0) {
                axVar.f4568x.b(axVar.f4569y.a(), 500L);
                axVar.o();
                return;
            }
            com.google.android.libraries.navigation.internal.my.a aVar = axVar.f4569y;
            az azVar = axVar.f4568x;
            long jA = aVar.a();
            long j7 = azVar.f4579a;
            if (j7 >= 0) {
                long j8 = azVar.f4580b;
                if (j8 < 0 || j7 < j8) {
                    long jMax = jA - Math.max(azVar.f4580b - jA, 0L);
                    azVar.f4580b = jMax;
                    azVar.f4579a = jMax + 500;
                }
            } else {
                long jMax2 = jA - Math.max(azVar.f4580b - jA, 0L);
                azVar.f4580b = jMax2;
                azVar.f4579a = jMax2 + 500;
            }
            axVar.o();
        }
    }

    public final synchronized void r(p pVar, ax axVar, gn gnVar, com.google.android.libraries.navigation.internal.oj.t tVar, er erVar) {
        try {
            com.google.android.libraries.navigation.internal.qj.c.f33751b.f();
            if (!this.f31024g) {
                this.f31022e = pVar;
                this.f31030m = gnVar;
                this.f31023f = tVar;
                this.f31031n = erVar;
                this.f31025h = axVar;
                b bVar = this.f31026i;
                if (bVar != null) {
                    bVar.f30957b = this;
                }
                if (this.f31027j == null) {
                    x xVar = new x(this, tVar, gnVar);
                    this.f31027j = xVar;
                    xVar.f31017c.a(xVar);
                    xVar.f31017c.d(xVar);
                }
                this.f31024g = true;
                o(new com.google.android.libraries.navigation.internal.oj.t(this.f31027j.f31015a));
                nj njVarListIterator = l().listIterator();
                while (njVarListIterator.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.oy.a) njVarListIterator.next()).h();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
