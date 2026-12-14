package com.google.android.libraries.navigation.internal.pl;

import com.google.android.libraries.geo.mapcore.renderer.ag;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.geo.mapcore.renderer.dx;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.ps.ar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f31965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ab f31966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f31967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f31968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f31969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ag f31970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ax f31971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final gn f31972h;

    public f(ar[] arVarArr, o oVar, ax axVar, gn gnVar, ag agVar, boolean z6) {
        j jVar = new j();
        this.f31965a = jVar;
        this.f31968d = new Runnable() { // from class: com.google.android.libraries.navigation.internal.pl.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f31964a.i();
            }
        };
        this.f31969e = false;
        this.f31967c = oVar;
        this.f31971g = axVar;
        this.f31972h = gnVar;
        this.f31970f = agVar;
        this.f31966b = new ac(oVar, arVarArr);
        jVar.f31980c = z6;
    }

    public final synchronized void f() {
        com.google.android.libraries.geo.mapcore.renderer.w wVar = this.f31971g.f4556l;
        com.google.android.libraries.navigation.internal.ya.ar.q(wVar);
        this.f31967c.f();
        this.f31967c.j((com.google.android.libraries.navigation.internal.oj.t) wVar, this.f31965a.f31978a);
        this.f31967c.a();
        this.f31972h.c(this.f31968d);
        this.f31972h.b();
    }

    public final synchronized void g() {
        this.f31967c.d();
        this.f31969e = false;
    }

    public final synchronized void h() {
        this.f31967c.i();
        this.f31972h.b();
    }

    public final synchronized void i() {
        try {
            if (this.f31969e) {
                com.google.android.libraries.geo.mapcore.renderer.w wVar = this.f31971g.f4556l;
                com.google.android.libraries.navigation.internal.ya.ar.q(wVar);
                if (this.f31965a.a((com.google.android.libraries.navigation.internal.oj.t) wVar)) {
                    this.f31966b.a((com.google.android.libraries.navigation.internal.oj.t) wVar, this.f31965a);
                    this.f31972h.b();
                }
                this.f31967c.j((com.google.android.libraries.navigation.internal.oj.t) wVar, this.f31965a.f31978a);
                this.f31972h.c(this.f31968d);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d
    public final synchronized void j() {
        try {
            this.f31967c.g(this.f31970f);
            ArrayList arrayList = new ArrayList();
            ab abVar = this.f31966b;
            for (a aVar : ((ac) abVar).f31959b) {
                arrayList.add(aVar.f31955a);
            }
            o oVar = ((ac) abVar).f31958a;
            com.google.android.libraries.navigation.internal.ya.ar.q(oVar.f32017k);
            com.google.android.libraries.navigation.internal.pz.p pVar = new com.google.android.libraries.navigation.internal.pz.p(oVar.f32026t, arrayList);
            synchronized (oVar.f32018l) {
                try {
                    com.google.android.libraries.navigation.internal.pz.u uVar = new com.google.android.libraries.navigation.internal.pz.u(pVar);
                    oVar.f32019m = uVar;
                    if (oVar.f32020n) {
                        oVar.f32017k.f4530n = uVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f31969e = true;
            com.google.android.libraries.geo.mapcore.renderer.w tVar = this.f31971g.f4556l;
            if (tVar != null) {
                if (!dx.c()) {
                    tVar = new com.google.android.libraries.navigation.internal.oj.t((com.google.android.libraries.navigation.internal.oj.t) tVar);
                }
                if (this.f31965a.a((com.google.android.libraries.navigation.internal.oj.t) tVar)) {
                    this.f31966b.a((com.google.android.libraries.navigation.internal.oj.t) tVar, this.f31965a);
                }
                this.f31967c.j((com.google.android.libraries.navigation.internal.oj.t) tVar, this.f31965a.f31978a);
            }
            this.f31972h.c(this.f31968d);
            this.f31972h.b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d
    public final void k() {
        this.f31972h.b();
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d
    public final void l() {
        g();
    }
}
