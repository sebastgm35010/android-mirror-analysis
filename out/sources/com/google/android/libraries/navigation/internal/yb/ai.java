package com.google.android.libraries.navigation.internal.yb;

import com.google.android.libraries.navigation.internal.ya.bm;
import com.google.android.libraries.navigation.internal.ze.by;
import com.google.android.libraries.navigation.internal.ze.ci;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class ai implements ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile ax f39570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final by f39571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final bm f39572c;

    public ai() {
        this(bi.f39651b);
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final int a() {
        return this.f39570a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final ax b(ReferenceQueue referenceQueue, Object obj, bj bjVar) {
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final bj c() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final Object d() throws ExecutionException {
        return ci.a(this.f39571b);
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final void e(Object obj) {
        if (obj != null) {
            j(obj);
        } else {
            this.f39570a = bi.f39651b;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final boolean f() {
        return this.f39570a.f();
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.ax
    public final Object get() {
        return this.f39570a.get();
    }

    public final long h() {
        return this.f39572c.a(TimeUnit.NANOSECONDS);
    }

    public final com.google.android.libraries.navigation.internal.ze.bh i(Object obj, j jVar) {
        try {
            this.f39572c.d();
            if (this.f39570a.get() == null) {
                Object objA = jVar.a(obj);
                return j(objA) ? this.f39571b : com.google.android.libraries.navigation.internal.ze.ax.g(objA);
            }
            com.google.android.libraries.navigation.internal.ya.ar.q(obj);
            return com.google.android.libraries.navigation.internal.ze.j.h(com.google.android.libraries.navigation.internal.ze.ax.g(jVar.a(obj)), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.yb.ah
                @Override // com.google.android.libraries.navigation.internal.ya.aa
                public final Object a(Object obj2) {
                    this.f39569a.j(obj2);
                    return obj2;
                }
            }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
        } catch (Throwable th) {
            com.google.android.libraries.navigation.internal.ze.bh bhVarF = k(th) ? this.f39571b : com.google.android.libraries.navigation.internal.ze.ax.f(th);
            if (th instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            return bhVarF;
        }
    }

    public final boolean j(Object obj) {
        return this.f39571b.d(obj);
    }

    public final boolean k(Throwable th) {
        return this.f39571b.an(th);
    }

    public ai(ax axVar) {
        this.f39571b = new by();
        this.f39572c = new bm();
        this.f39570a = axVar;
    }
}
