package com.google.android.libraries.navigation.internal.ro;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ct implements com.google.android.libraries.navigation.internal.rp.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.rp.l f34436a = com.google.android.libraries.navigation.internal.rp.l.MUTED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.rp.l f34437b = com.google.android.libraries.navigation.internal.rp.l.UNMUTED;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f34438c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f34440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f34441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.rp.l f34442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f34443h;

    public ct(com.google.android.libraries.navigation.internal.hi.d dVar, Executor executor) {
        this.f34439d = dVar;
        this.f34440e = executor;
        this.f34441f = dVar.x(com.google.android.libraries.navigation.internal.hi.y.T, false);
        com.google.android.libraries.navigation.internal.hi.r rVar = com.google.android.libraries.navigation.internal.hi.y.U;
        com.google.android.libraries.navigation.internal.rp.l lVar = com.google.android.libraries.navigation.internal.rp.l.UNMUTED;
        com.google.android.libraries.navigation.internal.rp.l lVarA = com.google.android.libraries.navigation.internal.rp.l.a(dVar.a(rVar, lVar.f34701d));
        this.f34442g = lVarA != null ? lVarA : lVar;
    }

    private final synchronized void f() {
        for (final com.google.android.libraries.navigation.internal.rp.j jVar : this.f34438c) {
            Executor executor = this.f34440e;
            Objects.requireNonNull(jVar);
            executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.cs
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.a();
                }
            });
        }
    }

    private final void g(boolean z6) {
        this.f34441f = z6;
        this.f34439d.n(com.google.android.libraries.navigation.internal.hi.y.T, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.k
    public final synchronized com.google.android.libraries.navigation.internal.rp.l a() {
        if (this.f34441f) {
            return f34436a;
        }
        if (this.f34443h) {
            return this.f34442g;
        }
        return f34437b;
    }

    public final synchronized void b(com.google.android.libraries.navigation.internal.rp.j jVar) {
        this.f34438c.add(jVar);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.k
    public final void c(boolean z6) {
        if (this.f34443h != z6) {
            this.f34443h = z6;
            f();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rp.k
    public final synchronized void d(com.google.android.libraries.navigation.internal.rp.l lVar) {
        try {
            if (lVar == a()) {
                return;
            }
            if (lVar.equals(f34436a)) {
                g(true);
            } else {
                g(false);
                if (this.f34443h) {
                    this.f34442g = lVar;
                    this.f34439d.p(com.google.android.libraries.navigation.internal.hi.y.U, lVar.f34701d);
                }
            }
            f();
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean e(com.google.android.libraries.navigation.internal.rp.g gVar) {
        return ((com.google.android.libraries.navigation.internal.rp.i) gVar.f34679l).f34692d.f34702e > a().f34702e;
    }
}
