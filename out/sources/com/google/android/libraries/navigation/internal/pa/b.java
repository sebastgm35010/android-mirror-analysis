package com.google.android.libraries.navigation.internal.pa;

import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.yc.lx;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f30956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f30957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f30958c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f30959d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile com.google.android.libraries.geo.mapcore.renderer.x f30962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pb.b f30963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private fu f30964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ez f30965j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f30966k;

    public b(h hVar) {
        com.google.android.libraries.navigation.internal.pb.b bVar = com.google.android.libraries.navigation.internal.pb.b.f31039a;
        this.f30965j = lw.f40155b;
        this.f30961f = true;
        this.f30966k = false;
        this.f30956a = hVar;
    }

    public static boolean d(com.google.android.libraries.geo.mapcore.renderer.x xVar, int i7) {
        return xVar.f5175a.f30062k >= ((float) i7);
    }

    private final synchronized ez e() {
        try {
            if (this.f30961f) {
                HashMap map = new HashMap();
                Iterator it = this.f30958c.values().iterator();
                while (it.hasNext()) {
                    for (com.google.android.libraries.navigation.internal.pb.b bVar : (Collection) it.next()) {
                        com.google.android.libraries.navigation.internal.pb.a aVar = bVar.f31040b;
                        if (aVar != null) {
                            com.google.android.libraries.geo.mapcore.api.model.i iVar = aVar.f31033a;
                            if (!map.containsKey(iVar)) {
                                map.put(iVar, bVar);
                            }
                        }
                    }
                }
                this.f30965j = new ev().b(map).d();
                this.f30961f = false;
                this.f30966k = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f30965j;
    }

    private final synchronized fu f(com.google.android.libraries.geo.mapcore.renderer.x xVar, ez ezVar) {
        try {
            if (xVar == null) {
                return lx.f40159a;
            }
            if (!d(xVar, 17)) {
                return lx.f40159a;
            }
            fu fuVar = this.f30964i;
            if (!this.f30966k && fuVar != null) {
                return fuVar;
            }
            fu fuVarN = fu.n(ezVar.values());
            this.f30966k = false;
            return fuVarN;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void g(Collection collection) {
        try {
            this.f30959d.clear();
            this.f30959d.addAll(collection);
            HashSet hashSet = new HashSet();
            for (bx bxVar : this.f30958c.keySet()) {
                if (!collection.contains(bxVar)) {
                    hashSet.add(bxVar);
                }
            }
            this.f30958c.keySet().removeAll(hashSet);
            if (!hashSet.isEmpty()) {
                this.f30961f = true;
            }
            this.f30956a.f30972a.s(collection);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void h() {
        com.google.android.libraries.navigation.internal.pb.b bVar = com.google.android.libraries.navigation.internal.pb.b.f31039a;
    }

    public final synchronized Collection a() {
        HashSet hashSet;
        hashSet = new HashSet();
        for (bx bxVar : this.f30959d) {
            if (!this.f30958c.containsKey(bxVar)) {
                hashSet.add(bxVar);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(com.google.android.libraries.geo.mapcore.renderer.x xVar) {
        boolean z6;
        p pVar;
        com.google.android.libraries.navigation.internal.pb.b bVar;
        boolean z7;
        com.google.android.libraries.navigation.internal.pb.c cVarA;
        com.google.android.libraries.navigation.internal.ir.e eVar;
        com.google.android.libraries.navigation.internal.oj.t tVar;
        com.google.android.libraries.geo.mapcore.api.model.q qVar;
        ez ezVarE = e();
        fu fuVarF = f(xVar, ezVarE);
        synchronized (this) {
            try {
                if (!Objects.equals(fuVarF, this.f30964i)) {
                    this.f30964i = fuVarF;
                    h hVar = this.f30956a;
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    Iterator<E> it = fuVarF.iterator();
                    while (it.hasNext()) {
                        com.google.android.libraries.navigation.internal.pb.a aVar = ((com.google.android.libraries.navigation.internal.pb.b) it.next()).f31040b;
                        if (aVar != null) {
                            hashSet.add(aVar.f31033a);
                            int i7 = 0;
                            while (true) {
                                er erVar = aVar.f31034b;
                                if (i7 < ((lr) erVar).f40144c) {
                                    hashSet2.add(((com.google.android.libraries.navigation.internal.pb.c) erVar.get(i7)).a());
                                    i7++;
                                }
                            }
                        }
                    }
                    hVar.f30973b.f31005a.s((Collection) hashSet);
                    hVar.f30974c.f31005a.s((Collection) hashSet2);
                    y yVar = this.f30957b;
                    if (yVar != null) {
                        synchronized (yVar) {
                            try {
                                com.google.android.libraries.navigation.internal.ir.e eVar2 = yVar.f31020c;
                                if (eVar2 != null) {
                                    eVar2.a(new com.google.android.libraries.navigation.internal.oz.a(fuVarF));
                                }
                                k kVar = yVar.f31018a;
                                z6 = !am.a(kVar.f30984c, fuVarF);
                                if (z6) {
                                    kVar.f30984c.clear();
                                    kVar.f30984c.addAll(fuVarF);
                                }
                                if (z6 && (pVar = yVar.f31022e) != null) {
                                    pVar.b(yVar.f31018a);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z6) {
                            nj njVarListIterator = yVar.l().listIterator();
                            while (njVarListIterator.hasNext()) {
                                ((com.google.android.libraries.navigation.internal.oy.a) njVarListIterator.next()).i();
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        h();
        if (xVar == null || !d(xVar, 18)) {
            bVar = com.google.android.libraries.navigation.internal.pb.b.f31039a;
        } else {
            com.google.android.libraries.navigation.internal.ol.d dVar = xVar.f5175a;
            double d7 = dVar.f30062k;
            double dPow = d7 > 19.0d ? 8.0d / Math.pow(2.0d, d7 - 19.0d) : 8.0d;
            com.google.android.libraries.geo.mapcore.api.model.z zVar = dVar.f30061j;
            ap apVarH = ap.h(zVar, (int) (zVar.e() * dPow));
            bVar = com.google.android.libraries.navigation.internal.pb.b.f31039a;
            nj njVarListIterator2 = ezVarE.values().listIterator();
            float f7 = 0.0f;
            while (njVarListIterator2.hasNext()) {
                com.google.android.libraries.navigation.internal.pb.b bVar2 = (com.google.android.libraries.navigation.internal.pb.b) njVarListIterator2.next();
                if (bVar2.f31041c.b(apVarH)) {
                    if (bVar2.f31042d == null) {
                        com.google.android.libraries.navigation.internal.pb.a aVar2 = bVar2.f31040b;
                        com.google.android.libraries.geo.mapcore.api.model.q qVar2 = null;
                        if (aVar2 != null && (qVar = aVar2.f31037e) != null) {
                            qVar2 = qVar;
                        }
                        if (qVar2 != null) {
                            bVar2.f31042d = qVar2.a();
                        } else {
                            ap apVarA = bVar2.f31041c.a();
                            com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
                            apVarA.q(zVar2);
                            bVar2.f31042d = zVar2;
                        }
                    }
                    float fI = bVar2.f31042d.i(xVar.f5175a.f30061j);
                    if (bVar == com.google.android.libraries.navigation.internal.pb.b.f31039a || fI < f7) {
                        bVar = bVar2;
                        f7 = fI;
                    }
                }
            }
        }
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.pb.b bVar3 = this.f30963h;
                if (bVar3 != null) {
                    if (Objects.equals(bVar.f31040b, bVar3.f31040b)) {
                        return;
                    }
                }
                this.f30963h = bVar;
                y yVar2 = this.f30957b;
                if (yVar2 != null) {
                    com.google.android.libraries.navigation.internal.pb.a aVar3 = bVar.f31040b;
                    if (yVar2.j()) {
                        synchronized (yVar2) {
                            k kVar2 = yVar2.f31018a;
                            z7 = !am.a(kVar2.f30982a, aVar3);
                            kVar2.f30982a = aVar3;
                            cVarA = yVar2.f31018a.a(aVar3);
                        }
                        if (z7) {
                            synchronized (yVar2) {
                                try {
                                    p pVar2 = yVar2.f31022e;
                                    if (pVar2 != null) {
                                        pVar2.b(yVar2.f31018a);
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                            yVar2.q(cVarA);
                            nj njVarListIterator3 = yVar2.l().listIterator();
                            while (njVarListIterator3.hasNext()) {
                                ((com.google.android.libraries.navigation.internal.oy.a) njVarListIterator3.next()).f();
                            }
                            if (aVar3 != null) {
                                yVar2.m(cVarA, aVar3, yVar2.f31019b.a());
                            }
                        }
                        synchronized (yVar2) {
                            if (aVar3 != null) {
                                try {
                                    if (!aVar3.f31035c && (eVar = yVar2.f31020c) != null && (tVar = yVar2.f31023f) != null) {
                                        tVar.m();
                                        eVar.a(new com.google.android.libraries.navigation.internal.oq.d());
                                    }
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public final void c(Collection collection, com.google.android.libraries.navigation.internal.oj.t tVar) {
        g(collection);
        b(tVar != null ? tVar.v() : null);
    }
}
