package com.google.android.libraries.navigation.internal.aak;

import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapColorScheme;
import com.google.android.libraries.navigation.internal.aaf.du;
import com.google.android.libraries.navigation.internal.aaf.ec;
import com.google.android.libraries.navigation.internal.aaf.ee;
import com.google.android.libraries.navigation.internal.aaf.fb;
import com.google.android.libraries.navigation.internal.aaf.fj;
import com.google.android.libraries.navigation.internal.aaf.fr;
import com.google.android.libraries.navigation.internal.aaf.gy;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bc implements ec {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ee f7305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.nv.q f7306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.no.i f7307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.nx.b f7308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aaf.ac f7309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aal.c f7310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aal.as f7311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final fj f7312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final da f7313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final gy f7314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final al f7315l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final w f7316m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final af f7317n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final dc f7318o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.aaf.d f7319p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final du f7320q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aaf.be f7321r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @MapColorScheme
    private int f7322s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f7326w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aaf.bq f7328y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aaf.bl f7329z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile boolean f7327x = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7323t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private String f7324u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f7325v = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    com.google.android.libraries.navigation.internal.pl.x f7304a = null;

    @Nullable
    private com.google.android.libraries.navigation.internal.aaf.bj A = null;

    @VisibleForTesting
    public bc(ee eeVar, String str, @Nullable com.google.android.libraries.navigation.internal.nv.q qVar, com.google.android.libraries.navigation.internal.no.i iVar, @Nullable com.google.android.libraries.navigation.internal.nx.b bVar, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.aal.c cVar, com.google.android.libraries.navigation.internal.aal.as asVar, fj fjVar, da daVar, gy gyVar, al alVar, w wVar, af afVar, dc dcVar, @Nullable com.google.android.libraries.navigation.internal.aaf.d dVar, du duVar, @Nullable com.google.android.libraries.navigation.internal.aaf.bq bqVar, com.google.android.libraries.navigation.internal.aaf.bl blVar, com.google.android.libraries.navigation.internal.aaf.be beVar) {
        this.f7305b = eeVar;
        this.f7306c = qVar;
        this.f7307d = iVar;
        this.f7308e = bVar;
        this.f7309f = acVar;
        this.f7310g = cVar;
        this.f7311h = asVar;
        this.f7312i = fjVar;
        this.f7313j = daVar;
        this.f7314k = gyVar;
        this.f7315l = alVar;
        this.f7316m = wVar;
        this.f7317n = afVar;
        this.f7318o = dcVar;
        this.f7319p = dVar;
        this.f7320q = duVar;
        this.f7328y = bqVar;
        this.f7329z = blVar;
        this.f7326w = str;
        this.f7321r = beVar;
        if (qVar != null) {
            qVar.d(str);
        }
        String strA = com.google.android.libraries.navigation.internal.aeo.v.f18282a.a().a();
        if (com.google.android.libraries.navigation.internal.ya.aq.c(strA)) {
            return;
        }
        if (com.google.android.libraries.navigation.internal.ya.c.c("blocked", strA)) {
            int i7 = com.google.android.gms.maps.am.f3380p;
            duVar.e(false, true, beVar.n(i7), "The Google Maps SDK has been disabled for this application. This might be because of an incorrectly configured project, or an invalid API key. See the Google API console: https://console.developers.google.com, and information about Obtaining an API key: https://developers.google.com/maps/documentation/android-sdk/signup.");
            com.google.android.libraries.navigation.internal.aad.p.a(5, String.valueOf(strA).concat("The Google Maps SDK has been disabled for this application. This might be because of an incorrectly configured project, or an invalid API key. See the Google API console: https://console.developers.google.com, and information about Obtaining an API key: https://developers.google.com/maps/documentation/android-sdk/signup."), new Object[0]);
            m(String.valueOf(strA).concat(String.valueOf(beVar.n(i7))));
            return;
        }
        if (com.google.android.libraries.navigation.internal.ya.c.c("exceeded", strA)) {
            duVar.e(true, false, beVar.n(com.google.android.gms.maps.am.f3379o), "The number of requests has exceeded the usage limits for the Google Maps SDK.");
            com.google.android.libraries.navigation.internal.aad.p.a(5, String.valueOf(strA).concat("The number of requests has exceeded the usage limits for the Google Maps SDK."), new Object[0]);
        } else if (com.google.android.libraries.navigation.internal.ya.c.c("ok", strA)) {
            duVar.e(false, false, "", "");
        } else {
            com.google.android.libraries.navigation.internal.aad.p.a(5, com.google.android.libraries.navigation.internal.b.b.g(strA, "Invalid value for Quota Override Flag: ", ". Value has to be one of blocked, exceeded, ok."), new Object[0]);
        }
    }

    private final void X() {
        String str;
        int i7 = this.f7323t;
        if (i7 != 1) {
            str = "s.t:33|p.v:off";
            if (i7 == 2 ? this.f7326w.isEmpty() : i7 != 3 && i7 != 4) {
                str = null;
            }
        } else {
            str = this.f7324u;
        }
        this.f7307d.b().s(str);
    }

    private final void Y(int i7) {
        if (i7 == 1) {
            com.google.android.libraries.navigation.internal.no.i iVar = this.f7307d;
            iVar.f29385v.d(this.f7318o);
        } else {
            com.google.android.libraries.navigation.internal.no.i iVar2 = this.f7307d;
            iVar2.f29385v.f(this.f7318o);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void A(com.google.android.libraries.navigation.internal.aaf.bv bvVar) {
        this.f7316m.g(bvVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void B(LatLngBounds latLngBounds) {
        this.f7310g.e(latLngBounds);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void C(@MapColorScheme int i7) {
        if (!com.google.android.libraries.navigation.internal.aeo.p.c() || this.f7328y.g()) {
            return;
        }
        this.f7322s = i7;
        if (i7 == 0) {
            this.f7307d.s(false);
        } else if (i7 == 1) {
            this.f7307d.s(true);
        } else {
            if (i7 != 2) {
                return;
            }
            this.f7307d.s((this.f7321r.f6308a.getResources().getConfiguration().uiMode & 48) == 32);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void D(@Nullable String str) {
        this.f7324u = str;
        X();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void E(int i7) {
        this.f7323t = i7;
        if (this.f7325v) {
            Y(i7);
            if (i7 == 0) {
                this.f7307d.u();
            } else if (i7 == 1) {
                this.f7307d.v();
            } else if (i7 == 2) {
                this.f7307d.b().E();
            } else if (i7 == 3) {
                this.f7307d.z();
            } else if (i7 != 4) {
                this.f7307d.v();
            } else {
                this.f7307d.w();
            }
            X();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void F(float f7) {
        this.f7310g.f(f7);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void G(float f7) {
        this.f7310g.g(f7);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void H(String str, Set set) {
        al alVar = this.f7315l;
        alVar.f7267a.a();
        alVar.f7271e.put(str, set);
        Iterator it = alVar.f7271e.values().iterator();
        while (it.hasNext() && ((Set) it.next()).isEmpty()) {
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void I(@Nullable com.google.android.libraries.navigation.internal.lq.av avVar) {
        al alVar = this.f7315l;
        alVar.f7267a.a();
        alVar.f7272f = avVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void J(@Nullable com.google.android.libraries.navigation.internal.lq.az azVar) {
        al alVar = this.f7315l;
        alVar.f7267a.a();
        alVar.f7273g = azVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void K(@Nullable com.google.android.libraries.navigation.internal.lq.bn bnVar) {
        al alVar = this.f7315l;
        alVar.f7267a.a();
        alVar.f7270d.c(bnVar != null);
        alVar.f7274h = bnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void L(@Nullable com.google.android.libraries.navigation.internal.lq.bt btVar) {
        this.f7316m.h(btVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean M() {
        return this.f7311h.y().f30295g;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean N() {
        return this.f7311h.y().f30289a;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean O() {
        return this.f7311h.y().f30294f;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean P() {
        com.google.android.libraries.navigation.internal.aal.a aVarY = this.f7311h.y();
        return aVarY.f30293e && aVarY.f30291c && aVarY.f30292d && aVarY.f30290b;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean Q() {
        com.google.android.libraries.navigation.internal.nv.q qVar = this.f7306c;
        if (qVar != null) {
            return qVar.g(this.f7326w);
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean R(boolean z6) {
        this.f7307d.b().p(z6);
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean S(boolean z6) {
        com.google.android.libraries.navigation.internal.no.i iVar = this.f7307d;
        if (z6) {
            iVar.b().w();
        } else {
            iVar.b().v();
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final boolean T(boolean z6) {
        this.f7307d.t(com.google.android.libraries.navigation.internal.np.h.f29429a, z6);
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final af U() {
        return this.f7317n;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void V(com.google.android.libraries.navigation.internal.aaf.bj bjVar) {
        this.A = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    @Nullable
    public final void W() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    @MapColorScheme
    public final int a() {
        return this.f7322s;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final View b() {
        com.google.android.libraries.navigation.internal.nx.b bVar;
        return (!com.google.android.libraries.navigation.internal.aeo.m.c() || (bVar = this.f7308e) == null) ? this.f7307d.a() : bVar.f();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final com.google.android.libraries.navigation.internal.aaf.ac c() {
        return this.f7309f;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final com.google.android.libraries.navigation.internal.aaf.bq d() {
        return this.f7328y;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    @Nullable
    public final ee e() {
        return this.f7305b;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final fb f() {
        return this.f7313j;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final fj g() {
        return this.f7312i;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final fr h() {
        return this.f7313j;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final gy i() {
        return this.f7314k;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final String j() {
        return "P";
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void k() {
        if (com.google.android.libraries.navigation.internal.aad.x.a(this.f7326w)) {
            return;
        }
        com.google.android.libraries.navigation.internal.no.i iVar = this.f7307d;
        iVar.b().n(this.f7326w);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void l() {
        this.f7307d.b().n("");
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void m(String str) {
        this.f7325v = false;
        this.f7307d.u();
        Y(0);
        this.f7329z.a(str);
        this.f7329z.f6333a.setVisibility(0);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void n() {
        this.f7325v = true;
        E(this.f7323t);
        this.f7329z.f6333a.setVisibility(8);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void o() {
        com.google.android.libraries.navigation.internal.nx.b bVar;
        com.google.android.libraries.navigation.internal.nv.q qVar = this.f7306c;
        if (qVar != null) {
            qVar.b(this.f7307d.hashCode());
            this.f7306c.c(this.f7307d.hashCode());
        }
        this.f7307d.f29385v.f(this.f7318o);
        this.f7312i.d();
        this.f7305b.a().b();
        if (!com.google.android.libraries.navigation.internal.aeo.m.c() || (bVar = this.f7308e) == null) {
            this.f7307d.j();
        } else {
            bVar.k();
        }
        this.f7305b.b().h(0.0f);
        this.f7307d.c().f30017d = null;
        com.google.android.libraries.navigation.internal.nv.q qVar2 = this.f7306c;
        if (qVar2 != null) {
            com.google.android.libraries.navigation.internal.nv.t tVarD = qVar2.a().d();
            String str = this.f7326w;
            com.google.android.libraries.navigation.internal.acg.an anVar = com.google.android.libraries.navigation.internal.acg.an.MAPS_API_DDS_1P;
            tVarD.a(str, anVar);
            this.f7307d.p(anVar.name());
        }
        if (!com.google.android.libraries.navigation.internal.aeo.ab.c()) {
            this.f7320q.f6530b.remove(this);
        }
        al alVar = this.f7315l;
        alVar.f7267a.a();
        com.google.android.libraries.navigation.internal.nu.y yVar = alVar.f7276j;
        if (yVar == null) {
            return;
        }
        yVar.i(null);
        alVar.f7276j.j(null);
        alVar.f7276j = null;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void p() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void q() {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void r() {
        com.google.android.libraries.navigation.internal.nx.b bVar;
        if (this.f7327x) {
            if (!com.google.android.libraries.navigation.internal.aeo.m.c() || (bVar = this.f7308e) == null) {
                this.f7307d.m();
            } else {
                bVar.l();
            }
            this.f7327x = false;
        }
        this.f7307d.e().o();
        this.f7307d.h();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void s() {
        com.google.android.libraries.navigation.internal.nx.b bVar;
        if (this.f7327x) {
            if (!com.google.android.libraries.navigation.internal.aeo.m.c() || (bVar = this.f7308e) == null) {
                this.f7307d.m();
            } else {
                bVar.l();
            }
            this.f7327x = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void t() {
        com.google.android.libraries.navigation.internal.nx.b bVar;
        if (this.f7327x) {
            return;
        }
        if (!com.google.android.libraries.navigation.internal.aeo.m.c() || (bVar = this.f7308e) == null) {
            this.f7307d.n();
        } else {
            bVar.m();
        }
        this.f7327x = true;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void u() {
        this.f7310g.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void v(boolean z6) {
        this.f7311h.y().f30295g = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void w(boolean z6) {
        this.f7311h.y().f30289a = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void x(boolean z6) {
        this.f7311h.y().f7656j = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void y(boolean z6) {
        this.f7311h.y().f30294f = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ec
    public final void z(boolean z6) {
        com.google.android.libraries.navigation.internal.aal.a aVarY = this.f7311h.y();
        aVarY.f30293e = z6;
        aVarY.f30291c = z6;
        aVarY.f30292d = z6;
        aVarY.f30290b = z6;
    }
}
