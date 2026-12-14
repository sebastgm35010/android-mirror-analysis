package com.google.android.libraries.navigation.internal.oq;

import com.google.android.libraries.navigation.internal.ya.ax;
import java.util.Collections;
import java.util.TreeSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nd.b f30169i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nd.b f30161a = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nd.b f30164d = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nd.b f30165e = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nd.b f30162b = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nd.b f30166f = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nd.b f30163c = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nd.b f30167g = new com.google.android.libraries.navigation.internal.nd.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ab f30168h = new ab();

    public s() {
        Collections.synchronizedSortedSet(new TreeSet(com.google.android.libraries.navigation.internal.or.d.f30173a));
        this.f30169i = new com.google.android.libraries.navigation.internal.nd.b();
    }

    public final void a(n nVar, Executor executor) {
        this.f30169i.b(nVar, executor);
    }

    public final void b(o oVar, Executor executor) {
        this.f30167g.b(oVar, executor);
    }

    public final void c(com.google.android.libraries.navigation.internal.or.a aVar) {
        this.f30168h.f30149a.size();
        this.f30168h.f30149a.add(aVar);
    }

    public final void d(p pVar, Executor executor) {
        this.f30166f.b(pVar, executor);
    }

    public final void e(final u uVar) {
        this.f30165e.d(new ax() { // from class: com.google.android.libraries.navigation.internal.oq.k
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((l) obj).a();
            }
        });
    }

    public final void f(final w wVar) {
        this.f30169i.d(new ax() { // from class: com.google.android.libraries.navigation.internal.oq.i
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((n) obj).i(wVar);
            }
        });
    }

    public final void g(final x xVar) {
        this.f30167g.d(new ax() { // from class: com.google.android.libraries.navigation.internal.oq.j
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((o) obj).b(xVar);
            }
        });
    }

    public final void h(final ac acVar) {
        this.f30166f.d(new ax() { // from class: com.google.android.libraries.navigation.internal.oq.f
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((p) obj).aD(acVar);
            }
        });
    }

    public final void i(final ad adVar) {
        this.f30161a.d(new ax() { // from class: com.google.android.libraries.navigation.internal.oq.h
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((q) obj).c(adVar);
            }
        });
    }

    public final void j(final ae aeVar) {
        this.f30164d.d(new ax() { // from class: com.google.android.libraries.navigation.internal.oq.e
            @Override // com.google.android.libraries.navigation.internal.ya.ax
            public final void a(Object obj) {
                ((r) obj).a();
            }
        });
    }

    public final void k(n nVar) {
        this.f30169i.e(nVar);
    }

    public final void l(o oVar) {
        this.f30167g.e(oVar);
    }

    public final void m(com.google.android.libraries.navigation.internal.or.a aVar) {
        this.f30168h.f30149a.remove(aVar);
    }

    public final void n(p pVar) {
        this.f30166f.e(pVar);
    }
}
