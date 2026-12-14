package com.google.android.libraries.navigation.internal.xi;

import android.net.Uri;
import com.google.android.libraries.navigation.internal.ya.bm;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bc;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final at f39234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.xs.h f39235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f39236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.xt.p f39237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f39238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final bh f39239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.al f39240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.xs.h f39241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.xm.a f39242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f39243k;

    public as(at atVar, com.google.android.libraries.navigation.internal.xm.a aVar, bh bhVar) {
        ap apVar = new ap(this);
        com.google.android.libraries.navigation.internal.ze.ac acVar = com.google.android.libraries.navigation.internal.ze.ac.INSTANCE;
        this.f39241i = new com.google.android.libraries.navigation.internal.xs.h(apVar, acVar);
        this.f39236d = new Object();
        this.f39238f = new ArrayList();
        this.f39234b = atVar;
        this.f39242j = aVar;
        this.f39239g = bhVar;
        this.f39233a = ((ae) atVar).f39201a;
        final ae aeVar = (ae) atVar;
        this.f39235c = new com.google.android.libraries.navigation.internal.xs.h(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.xi.y
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final bh a() {
                final ae aeVar2 = aeVar;
                return ax.h(com.google.android.libraries.navigation.internal.ze.j.i(aeVar2.f39202b, com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.v
                    @Override // com.google.android.libraries.navigation.internal.ze.t
                    public final bh a(Object obj) {
                        Uri uri = (Uri) obj;
                        Uri uriA = com.google.android.libraries.navigation.internal.xj.c.a(uri, ".bak");
                        ae aeVar3 = aeVar2;
                        try {
                            if (aeVar3.f39204d.d(uriA)) {
                                aeVar3.f39204d.c(uriA, uri);
                            }
                            return bc.f42320a;
                        } catch (IOException e7) {
                            return ax.f(e7);
                        }
                    }
                }), aeVar2.f39203c));
            }
        }, acVar);
        this.f39240h = new com.google.android.libraries.navigation.internal.ze.al();
        this.f39243k = com.google.android.libraries.navigation.internal.yw.af.f41997b;
        this.f39237e = new com.google.android.libraries.navigation.internal.xt.o();
        d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.am
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                return this.f39224a.f39235c.c();
            }
        });
    }

    public bh a() {
        bh bhVarA;
        this.f39237e.b();
        bm.b(com.google.android.libraries.navigation.internal.xz.c.f39424a);
        if (this.f39241i.f39320d.isDone()) {
            bhVarA = ((ae) this.f39234b).a();
        } else {
            com.google.android.libraries.navigation.internal.xt.w wVarA = this.f39237e.a("Get ".concat(String.valueOf(this.f39233a)), com.google.android.libraries.navigation.internal.xt.au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
            try {
                bh bhVarI = com.google.android.libraries.navigation.internal.ze.j.i(this.f39241i.c(), com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.an
                    @Override // com.google.android.libraries.navigation.internal.ze.t
                    public final bh a(Object obj) {
                        return this.f39225a.e();
                    }
                }), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                wVarA.a(bhVarI);
                wVarA.close();
                bhVarA = bhVarI;
            } catch (Throwable th) {
                try {
                    wVarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        this.f39242j.a();
        com.google.android.libraries.navigation.internal.xm.a aVar = this.f39242j;
        ax.h(this.f39239g);
        aVar.b();
        return ax.h(bhVarA);
    }

    public bh b(final com.google.android.libraries.navigation.internal.ya.aa aaVar, Executor executor) {
        return c(com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.aj
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                return ax.g(aaVar.a(obj));
            }
        }), executor);
    }

    public final bh c(final com.google.android.libraries.navigation.internal.ze.t tVar, final Executor executor) {
        bm.b(com.google.android.libraries.navigation.internal.xz.c.f39424a);
        com.google.android.libraries.navigation.internal.xt.w wVarA = this.f39237e.a("Update ".concat(String.valueOf(this.f39233a)), com.google.android.libraries.navigation.internal.xt.au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            final bh bhVarC = this.f39241i.c();
            com.google.android.libraries.navigation.internal.ze.al alVar = this.f39240h;
            com.google.android.libraries.navigation.internal.ze.s sVar = new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.xi.ak
                @Override // com.google.android.libraries.navigation.internal.ze.s
                public final bh a() {
                    return bhVarC;
                }
            };
            com.google.android.libraries.navigation.internal.ze.ac acVar = com.google.android.libraries.navigation.internal.ze.ac.INSTANCE;
            alVar.a(sVar, acVar);
            bh bhVarA = this.f39240h.a(com.google.android.libraries.navigation.internal.xt.ak.c(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.xi.al
                @Override // com.google.android.libraries.navigation.internal.ze.s
                public final bh a() {
                    final as asVar = this.f39220a;
                    final com.google.android.libraries.navigation.internal.ze.t tVar2 = tVar;
                    final Executor executor2 = executor;
                    return com.google.android.libraries.navigation.internal.ze.j.i(bhVarC, com.google.android.libraries.navigation.internal.xt.ak.d(new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.ai
                        @Override // com.google.android.libraries.navigation.internal.ze.t
                        public final bh a(Object obj) {
                            return asVar.f39234b.d(tVar2, executor2);
                        }
                    }), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                }
            }), acVar);
            com.google.android.libraries.navigation.internal.ya.ar.q(bhVarA);
            if (!bhVarC.isDone()) {
                if (bhVarA.isDone()) {
                    ax.n(bhVarA, bhVarC);
                } else {
                    com.google.android.libraries.navigation.internal.ze.au auVar = new com.google.android.libraries.navigation.internal.ze.au(bhVarA, bhVarC);
                    bhVarA.l(auVar, acVar);
                    bhVarC.l(auVar, acVar);
                }
            }
            this.f39242j.a();
            com.google.android.libraries.navigation.internal.xm.a aVar = this.f39242j;
            ax.h(this.f39239g);
            aVar.c();
            bh bhVarA2 = com.google.android.libraries.navigation.internal.xj.b.a(bhVarA);
            wVarA.a(bhVarA2);
            wVarA.close();
            return bhVarA2;
        } catch (Throwable th) {
            try {
                wVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void d(com.google.android.libraries.navigation.internal.ze.t tVar) {
        synchronized (this.f39236d) {
            this.f39238f.add(tVar);
        }
    }

    final /* synthetic */ bh e() throws Exception {
        return ((ae) this.f39234b).a();
    }
}
