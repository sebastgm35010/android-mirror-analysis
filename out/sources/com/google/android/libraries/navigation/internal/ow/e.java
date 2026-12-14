package com.google.android.libraries.navigation.internal.ow;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ace.jd;
import com.google.android.libraries.navigation.internal.ace.jf;
import com.google.android.libraries.navigation.internal.ace.jn;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class e implements com.google.android.libraries.navigation.internal.nu.a, com.google.android.libraries.navigation.internal.pz.aj, com.google.android.libraries.navigation.internal.oq.n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f30670j = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.e");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final he f30671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f30672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.renderer.ax f30673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oq.s f30674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f30675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.by f30676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f30677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f30678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final gn f30679i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Set f30680k;

    public e(he heVar, dp dpVar, Map map, com.google.android.libraries.geo.mapcore.renderer.ax axVar, gn gnVar, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.oq.s sVar, Context context, com.google.android.libraries.navigation.internal.ya.br brVar) {
        com.google.android.libraries.navigation.internal.ps.by byVar = new com.google.android.libraries.navigation.internal.ps.by(new com.google.android.libraries.navigation.internal.ps.bx(0, 0, 0), new com.google.android.libraries.navigation.internal.ps.s(), -1, jd.f12378a, jf.f12384a);
        d dVar = new d(dpVar, axVar, gnVar, sVar, tVar, context);
        this.f30680k = new HashSet();
        this.f30671a = heVar;
        this.f30672b = map;
        this.f30673c = axVar;
        this.f30679i = gnVar;
        this.f30675e = tVar;
        this.f30674d = sVar;
        this.f30676f = byVar;
        this.f30677g = dVar;
        this.f30678h = brVar;
    }

    private static com.google.android.libraries.navigation.internal.ox.d g(com.google.android.libraries.navigation.internal.nu.g gVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(gVar instanceof com.google.android.libraries.navigation.internal.ox.d);
        return (com.google.android.libraries.navigation.internal.ox.d) gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.a
    public final com.google.android.libraries.navigation.internal.nu.k a(com.google.android.libraries.navigation.internal.ace.ao aoVar, jn jnVar) {
        if (aoVar.f11494j != -1) {
            ((com.google.android.libraries.navigation.internal.ye.h) f30670j.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(802)).r("Client-injected area using global style %s; this won't work.", aoVar.f11494j);
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11940b);
        aoVar.h(bhVarS);
        return b(aoVar, aoVar.A.n(bhVarS.f15126d) ? this.f30671a.f30864g : this.f30671a.f30863f, jnVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pz.aj
    public final void au() {
        synchronized (this.f30680k) {
            try {
                Iterator it = this.f30680k.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.ox.d) it.next()).g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.nu.a
    public final com.google.android.libraries.navigation.internal.nu.k b(com.google.android.libraries.navigation.internal.ace.ao aoVar, com.google.android.libraries.navigation.internal.nu.as asVar, jn jnVar) {
        com.google.android.libraries.navigation.internal.nu.an anVarC;
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.er.f11940b;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        aoVar.h(bhVarS);
        if (aoVar.A.n(bhVarS.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            aoVar.h(bhVarS2);
            Object objK = aoVar.A.k(bhVarS2.f15126d);
            anVarC = asVar.c(((com.google.android.libraries.navigation.internal.ace.eq) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).f11938c);
        } else {
            anVarC = (aoVar.f11486b & 256) != 0 ? asVar.c(aoVar.f11494j) : asVar.c(aoVar.f11493i);
        }
        com.google.android.libraries.navigation.internal.nu.an anVar = anVarC;
        boolean z6 = true;
        if (jnVar != jn.WORLD_ENCODING_LAT_LNG_E7 && jnVar != jn.WORLD_ENCODING_LAT_LNG_DOUBLE) {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.ya.ar.k(z6);
        com.google.android.libraries.geo.mapcore.api.model.o oVar = (com.google.android.libraries.geo.mapcore.api.model.o) this.f30672b.get(jnVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(oVar);
        return new aa(aoVar, (com.google.android.libraries.geo.mapcore.api.model.k) oVar, asVar, this.f30676f, anVar, this.f30671a, this.f30677g, this.f30673c, this.f30675e, this.f30679i, this.f30674d, this, ((Boolean) this.f30678h.a()).booleanValue());
    }

    @Override // com.google.android.libraries.navigation.internal.nu.a
    public final void c(com.google.android.libraries.navigation.internal.nu.g gVar) {
        Set set = this.f30680k;
        com.google.android.libraries.navigation.internal.ox.d dVarG = g(gVar);
        synchronized (set) {
            this.f30680k.remove(dVarG);
        }
        dVarG.h();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.a
    public final void d(com.google.android.libraries.navigation.internal.nu.g gVar) {
        boolean zRemove;
        Set set = this.f30680k;
        com.google.android.libraries.navigation.internal.ox.d dVarG = g(gVar);
        synchronized (set) {
            zRemove = this.f30680k.remove(dVarG);
        }
        if (zRemove) {
            dVarG.aq();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.a
    public final void e(com.google.android.libraries.navigation.internal.nu.g gVar) {
        boolean zAdd;
        Set set = this.f30680k;
        com.google.android.libraries.navigation.internal.ox.d dVarG = g(gVar);
        synchronized (set) {
            zAdd = this.f30680k.add(dVarG);
        }
        if (zAdd) {
            dVarG.j();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oq.n
    public final void i(com.google.android.libraries.navigation.internal.oq.w wVar) {
        if (wVar instanceof com.google.android.libraries.navigation.internal.oq.a) {
            com.google.android.libraries.navigation.internal.nu.u uVar = (com.google.android.libraries.navigation.internal.nu.g) ((com.google.android.libraries.navigation.internal.oq.a) wVar).a(com.google.android.libraries.navigation.internal.nu.g.class);
            if (uVar instanceof b) {
                ((b) uVar).y(1);
            }
        }
    }
}
