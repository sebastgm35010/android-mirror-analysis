package com.google.android.libraries.navigation.internal.va;

import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.sc.ab;
import com.google.android.libraries.navigation.internal.sc.ak;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bi;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.bx;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.google.android.libraries.navigation.internal.uu.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sa.c f37859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f37860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ak f37861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f37862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f37863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    t f37864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sc.q f37865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f37866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f37867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final e f37868k;

    public u(Application application, com.google.android.libraries.navigation.internal.sc.q qVar, com.google.android.libraries.navigation.internal.sa.c cVar, bl blVar, ak akVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar, e eVar2, com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f37858a = application;
        this.f37865h = qVar;
        this.f37859b = cVar;
        this.f37860c = blVar;
        this.f37861d = akVar;
        this.f37862e = bVar;
        this.f37866i = new bx(blVar);
        this.f37867j = eVar;
        this.f37868k = eVar2;
        this.f37863f = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.uu.g
    public final void a() {
        d(com.google.android.libraries.navigation.internal.uu.c.ROUTE_CANCELED);
    }

    @Override // com.google.android.libraries.navigation.internal.uu.g
    public final void b() {
        fv fvVar = new fv();
        ap apVar = ap.UI_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.dd.f.class, new x(com.google.android.libraries.navigation.internal.dd.f.class, this, apVar));
        this.f37867j.c(this, fvVar.a());
        this.f37859b.b(this.f37867j);
        e eVar = this.f37868k;
        if (eVar.f37835d.compareAndSet(false, true)) {
            com.google.android.libraries.navigation.internal.ir.e eVar2 = this.f37867j;
            fv fvVar2 = new fv();
            fvVar2.b(com.google.android.libraries.navigation.internal.dd.f.class, new g(com.google.android.libraries.navigation.internal.dd.f.class, eVar, apVar));
            eVar2.c(eVar, fvVar2.a());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.uu.g
    public final void c(final List list, final List list2, final hv hvVar, final long j7, final com.google.android.libraries.navigation.internal.uu.f fVar, @Nullable com.google.android.libraries.navigation.internal.rm.e eVar, @Nullable final com.google.android.libraries.navigation.internal.rm.f fVar2) {
        final e eVar2 = this.f37868k;
        bh bhVarH = com.google.android.libraries.navigation.internal.ze.j.h(ax.j(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.va.b
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final bh a() {
                final e eVar3 = eVar2;
                com.google.android.libraries.navigation.internal.dd.c cVar = eVar3.f37832a;
                if (cVar != null) {
                    return ax.g(cVar);
                }
                bi biVar = new bi(new Callable() { // from class: com.google.android.libraries.navigation.internal.va.d
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        com.google.android.libraries.navigation.internal.dd.c cVar2 = eVar3.f37832a;
                        Objects.requireNonNull(cVar2);
                        return cVar2;
                    }
                });
                eVar3.f37833b.add(biVar);
                return biVar;
            }
        }, eVar2.f37834c), new o(), this.f37860c);
        a();
        bh bhVarI = com.google.android.libraries.navigation.internal.ze.j.i(bhVarH, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.va.i
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                u uVar = this.f37837a;
                return ax.k(uVar.f37859b.a(), j7, TimeUnit.MILLISECONDS, uVar.f37860c);
            }
        }, this.f37860c);
        if (eVar != null) {
            if (!bhVarI.isDone()) {
                eVar.b();
            }
            ax.m(bhVarI, new r(eVar), this.f37860c);
        }
        ax.m(bhVarI, new q(fVar), this.f37860c);
        bh bhVarH2 = com.google.android.libraries.navigation.internal.ze.j.h(bhVarI, new aa() { // from class: com.google.android.libraries.navigation.internal.va.j
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                com.google.android.libraries.navigation.internal.sc.a aVar = new com.google.android.libraries.navigation.internal.sc.a();
                aVar.f35125e = hvVar;
                aVar.f35123c = (com.google.android.libraries.navigation.internal.di.o) obj;
                aVar.c(false);
                aVar.f35126f = er.o(list);
                aVar.f35127g = er.o(list2);
                aVar.b(false);
                return aVar.d();
            }
        }, this.f37860c);
        final bh bhVarI2 = com.google.android.libraries.navigation.internal.ze.j.i(bhVarH2, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.va.k
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                com.google.android.libraries.navigation.internal.rm.f fVar3 = fVar2;
                ab abVar = (ab) obj;
                if (fVar3 != null) {
                    fVar3.b();
                }
                return this.f37842a.f37865h.a(abVar);
            }
        }, this.f37860c);
        this.f37866i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.va.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f37844a.f37864g = new t(bhVarI2, fVar);
            }
        });
        ax.m(bhVarI2, new p(this, fVar2, fVar, bhVarH2), this.f37860c);
    }

    public final void d(final com.google.android.libraries.navigation.internal.uu.c cVar) {
        this.f37866i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.va.n
            @Override // java.lang.Runnable
            public final void run() {
                t tVar = this.f37848a.f37864g;
                if (tVar == null || tVar.f37856a.isDone()) {
                    return;
                }
                com.google.android.libraries.navigation.internal.uu.c cVar2 = cVar;
                tVar.f37856a.cancel(false);
                tVar.f37857b.a(cVar2);
            }
        });
    }

    public final void e() {
        this.f37866i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.va.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f37847a.f37864g = null;
            }
        });
    }
}
