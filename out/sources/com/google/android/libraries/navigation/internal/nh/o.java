package com.google.android.libraries.navigation.internal.nh;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class o extends s implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ab f29294a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private by f29295b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private br f29296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f29297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f29298f;

    public o() {
        super(f29294a);
        this.f29297e = null;
        this.f29298f = null;
        this.f29296d = null;
        this.f29295b = new by();
    }

    @Override // com.google.android.libraries.navigation.internal.nh.m
    public final synchronized Object c() {
        br brVar = this.f29296d;
        if (brVar == null) {
            return null;
        }
        return brVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nh.s
    public final synchronized bh d() {
        bh bhVarH;
        try {
            by byVar = this.f29295b;
            if (byVar == null) {
                br brVar = this.f29296d;
                ar.q(brVar);
                bhVarH = ax.g(brVar.a());
            } else {
                bhVarH = ax.h(byVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return bhVarH;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.m
    public final void e(t tVar, Executor executor) {
        super.o(tVar, executor);
    }

    @Override // com.google.android.libraries.navigation.internal.nh.m
    public final void f(t tVar, Executor executor) {
        o(new ad(new WeakReference(tVar)), executor);
    }

    @Override // com.google.android.libraries.navigation.internal.nh.m
    public final void g(t tVar, Executor executor) {
        super.p(tVar, executor);
    }

    @Override // com.google.android.libraries.navigation.internal.nh.m
    public final void h(t tVar) {
        super.s(tVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nh.m
    public final synchronized boolean i() {
        by byVar = this.f29295b;
        return byVar == null || byVar.isDone();
    }

    final void j() {
        synchronized (this) {
            ar.k(this.f29296d != null);
        }
        super.r();
        k kVar = (k) this.f29303c.get();
        while (true) {
            aa aaVar = (aa) kVar.f29292a.poll();
            if (aaVar == null) {
                return;
            } else {
                aaVar.b(this);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nh.s
    protected final void k() {
        Runnable runnable;
        synchronized (this) {
            runnable = this.f29297e;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final synchronized void l(Runnable runnable) {
        this.f29298f = runnable;
    }

    public final synchronized void m(Runnable runnable) {
        this.f29297e = runnable;
    }

    public final synchronized void n(br brVar) {
        this.f29296d = brVar;
        by byVar = this.f29295b;
        if (byVar != null) {
            byVar.d(brVar.a());
            this.f29295b = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nh.s
    protected void u() {
        Runnable runnable;
        synchronized (this) {
            runnable = this.f29298f;
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public o(br brVar) {
        super(f29294a);
        this.f29297e = null;
        this.f29298f = null;
        this.f29296d = brVar;
        this.f29295b = null;
    }
}
