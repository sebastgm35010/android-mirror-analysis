package com.google.android.libraries.navigation.internal.ow;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ace.jn;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class dp implements com.google.android.libraries.navigation.internal.nu.ai, com.google.android.libraries.navigation.internal.pz.aj, com.google.android.libraries.navigation.internal.oq.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final he f30618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f30619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.renderer.ax f30620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f30621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oq.s f30622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f30623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gn f30624h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Set f30625j = new HashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Set f30626k = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f30617i = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.dp");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ox.c f30616a = new Cdo();

    public dp(com.google.android.libraries.geo.mapcore.renderer.ax axVar, he heVar, Map map, gn gnVar, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.oq.s sVar, Context context) {
        this.f30618b = heVar;
        this.f30619c = map;
        this.f30620d = axVar;
        this.f30624h = gnVar;
        this.f30621e = tVar;
        this.f30622f = sVar;
        this.f30623g = context;
    }

    private static com.google.android.libraries.navigation.internal.ox.b l(com.google.android.libraries.navigation.internal.nu.p pVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(pVar instanceof com.google.android.libraries.navigation.internal.ox.b);
        return (com.google.android.libraries.navigation.internal.ox.b) pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.google.android.libraries.navigation.internal.ox.c m(com.google.android.libraries.navigation.internal.nu.r rVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(true);
        return rVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ai
    public final com.google.android.libraries.navigation.internal.nu.p a(com.google.android.libraries.navigation.internal.ace.fe feVar, jn jnVar) {
        return b(feVar, jnVar, k(feVar));
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ai
    public final void at(com.google.android.libraries.navigation.internal.nu.p pVar) {
        Set set = this.f30625j;
        com.google.android.libraries.navigation.internal.ox.b bVarL = l(pVar);
        synchronized (set) {
            this.f30625j.add(bVarL);
        }
        bVarL.j();
    }

    @Override // com.google.android.libraries.navigation.internal.pz.aj
    public final void au() {
        synchronized (this.f30625j) {
            try {
                Iterator it = this.f30625j.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.ox.d) it.next()).g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f30626k) {
            try {
                Iterator it2 = this.f30626k.iterator();
                while (it2.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.ox.d) it2.next()).g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ai
    public final com.google.android.libraries.navigation.internal.nu.p b(com.google.android.libraries.navigation.internal.ace.fe feVar, jn jnVar, com.google.android.libraries.navigation.internal.nu.as asVar) {
        return h(feVar, jnVar, asVar, com.google.android.libraries.geo.mapcore.renderer.cc.CLIENT_INJECTED_DRAW_ORDER, com.google.android.libraries.navigation.internal.afa.fc.f19260a);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ai
    public final void c(com.google.android.libraries.navigation.internal.nu.p pVar) {
        Set set = this.f30625j;
        com.google.android.libraries.navigation.internal.ox.b bVarL = l(pVar);
        synchronized (set) {
            this.f30625j.remove(bVarL);
        }
        bVarL.h();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ai
    public final void d(com.google.android.libraries.navigation.internal.nu.r rVar) {
        Set set = this.f30626k;
        com.google.android.libraries.navigation.internal.ox.c cVarM = m(rVar);
        synchronized (set) {
            this.f30626k.remove(cVarM);
        }
        cVarM.h();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ai
    public final void e(com.google.android.libraries.navigation.internal.nu.p pVar) {
        Set set = this.f30625j;
        com.google.android.libraries.navigation.internal.ox.b bVarL = l(pVar);
        synchronized (set) {
            this.f30625j.remove(bVarL);
        }
        bVarL.aq();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ai
    public final void g(com.google.android.libraries.navigation.internal.nu.r rVar) {
        Set set = this.f30626k;
        com.google.android.libraries.navigation.internal.ox.c cVarM = m(rVar);
        synchronized (set) {
            this.f30626k.add(cVarM);
        }
        cVarM.j();
    }

    public final com.google.android.libraries.navigation.internal.nu.p h(com.google.android.libraries.navigation.internal.ace.fe feVar, jn jnVar, com.google.android.libraries.navigation.internal.nu.as asVar, com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.navigation.internal.afa.ey eyVar) {
        return j(feVar, jnVar, asVar, agVar, eyVar, false);
    }

    @Override // com.google.android.libraries.navigation.internal.oq.n
    public final void i(com.google.android.libraries.navigation.internal.oq.w wVar) {
        if (wVar instanceof com.google.android.libraries.navigation.internal.oq.b) {
            com.google.android.libraries.navigation.internal.nu.u uVar = (com.google.android.libraries.navigation.internal.nu.p) ((com.google.android.libraries.navigation.internal.oq.b) wVar).a(com.google.android.libraries.navigation.internal.nu.p.class);
            if (uVar instanceof b) {
                ((b) uVar).y(1);
                return;
            }
            return;
        }
        if (wVar instanceof com.google.android.libraries.navigation.internal.oq.c) {
            com.google.android.libraries.navigation.internal.nu.u uVar2 = (com.google.android.libraries.navigation.internal.nu.r) ((com.google.android.libraries.navigation.internal.oq.c) wVar).a(com.google.android.libraries.navigation.internal.nu.r.class);
            if (uVar2 instanceof b) {
                ((b) uVar2).y(1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.libraries.navigation.internal.nu.p j(final com.google.android.libraries.navigation.internal.ace.fe feVar, final jn jnVar, final com.google.android.libraries.navigation.internal.nu.as asVar, com.google.android.libraries.geo.mapcore.renderer.ag agVar, final com.google.android.libraries.navigation.internal.afa.ey eyVar, boolean z6) {
        if (jnVar == jn.WORLD_ENCODING_UNKNOWN) {
            throw new IllegalArgumentException("Attempting to create a client-inject polyline with an unknown vertex encoding");
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11945g);
        feVar.h(bhVarS);
        Object objK = feVar.A.k(bhVarS.f15126d);
        List list = (List) (objK == null ? bhVarS.f15124b : bhVarS.c(objK));
        com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11946h);
        feVar.h(bhVarS2);
        Object objK2 = feVar.A.k(bhVarS2.f15126d);
        List list2 = (List) (objK2 == null ? bhVarS2.f15124b : bhVarS2.c(objK2));
        ArrayList arrayList = new ArrayList();
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.er.f11944f;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        feVar.h(bhVarS3);
        if (feVar.A.n(bhVarS3.f15126d)) {
            if (!(asVar instanceof hd)) {
                ((com.google.android.libraries.navigation.internal.ye.h) f30617i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 832)).p("We are trying to access a global style from a non-global style namespace.");
            }
            com.google.android.libraries.navigation.internal.adh.bh bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            feVar.h(bhVarS4);
            Object objK3 = feVar.A.k(bhVarS4.f15126d);
            arrayList.add(asVar.c(((com.google.android.libraries.navigation.internal.ace.eq) (objK3 == null ? bhVarS4.f15124b : bhVarS4.c(objK3))).f11938c));
        } else if (list.isEmpty()) {
            int i7 = feVar.f12016b;
            if ((i7 & 512) != 0) {
                if (!(asVar instanceof hd)) {
                    ((com.google.android.libraries.navigation.internal.ye.h) f30617i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 830)).p("We are trying to access a global style from a non-global style namespace.");
                }
                arrayList.add(asVar.c(feVar.f12028n));
            } else if ((i7 & 256) != 0) {
                arrayList.add(asVar.c(feVar.f12027m));
            } else if (feVar.f12020f.size() != 0) {
                Iterator it = feVar.f12020f.iterator();
                while (it.hasNext()) {
                    arrayList.add(asVar.c(((Long) it.next()).longValue()));
                }
            }
        } else {
            if (!(asVar instanceof hd)) {
                ((com.google.android.libraries.navigation.internal.ye.h) f30617i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 831)).p("We are trying to access a global style from a non-global style namespace.");
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(asVar.c(((com.google.android.libraries.navigation.internal.ace.eq) it2.next()).f11938c));
            }
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList.add(asVar.c(((com.google.android.libraries.navigation.internal.ace.eq) it3.next()).f11938c));
            }
        }
        final ao aoVar = new ao(this, this.f30618b, this.f30620d, this.f30619c, this.f30624h, this.f30622f, this.f30623g, agVar, z6);
        if (!arrayList.isEmpty()) {
            final com.google.android.libraries.navigation.internal.io.d dVar = new com.google.android.libraries.navigation.internal.io.d(arrayList.size(), new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.dm
                @Override // java.lang.Runnable
                public final void run() {
                    aoVar.B(feVar, jnVar, asVar, eyVar);
                }
            });
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((com.google.android.libraries.navigation.internal.nu.an) arrayList.get(i8)).f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.dn
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.a();
                    }
                });
            }
        }
        return aoVar;
    }

    public final com.google.android.libraries.navigation.internal.ox.h k(com.google.android.libraries.navigation.internal.ace.fe feVar) {
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11944f);
        feVar.h(bhVarS);
        if (!feVar.A.n(bhVarS.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11945g);
            feVar.h(bhVarS2);
            Object objK = feVar.A.k(bhVarS2.f15126d);
            if (((List) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).isEmpty()) {
                if (feVar.f12028n != -1) {
                    ((com.google.android.libraries.navigation.internal.ye.h) f30617i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(833)).r("Client-injected line using global style %s; this won't work.", feVar.f12028n);
                }
                return this.f30618b.f30863f;
            }
        }
        return this.f30618b.f30864g;
    }
}
