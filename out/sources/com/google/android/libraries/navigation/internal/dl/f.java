package com.google.android.libraries.navigation.internal.dl;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.dd.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f22781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final e f22782b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f22791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final bl f22792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Executor f22793m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f22783c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap f22784d = new WeakHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile float f22785e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile float f22786f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile int f22787g = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22794n = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f22788h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f22789i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22790j = false;

    public f(com.google.android.libraries.navigation.internal.ir.e eVar, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f22791k = eVar;
        this.f22792l = blVar;
        this.f22793m = executor;
        this.f22781a = bVar;
        e eVar2 = new e(this);
        this.f22782b = eVar2;
        fv fvVar = new fv();
        fvVar.b(com.google.android.libraries.navigation.internal.df.d.class, new g(com.google.android.libraries.navigation.internal.df.d.class, eVar2, ap.UI_THREAD));
        eVar.c(eVar2, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void a() {
        this.f22788h = true;
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void b() {
        this.f22788h = false;
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void c(com.google.android.libraries.navigation.internal.dd.n nVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void d(h hVar) {
        synchronized (this.f22783c) {
            this.f22784d.put(hVar, null);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dd.p
    public final void e(h hVar) {
        synchronized (this.f22783c) {
            this.f22784d.remove(hVar);
        }
    }

    public final void f(boolean z6) {
        com.google.android.libraries.navigation.internal.mz.i.b();
        if (z6 == this.f22794n) {
            return;
        }
        this.f22794n = z6;
        if (!z6) {
            this.f22785e = -1.0f;
            this.f22786f = Float.NaN;
            this.f22787g = -1;
        }
        this.f22791k.a(new com.google.android.libraries.navigation.internal.df.c(z6));
    }

    public final void g() {
        com.google.android.libraries.navigation.internal.mz.i.b();
        if (this.f22790j) {
            return;
        }
        try {
            com.google.android.libraries.navigation.internal.xw.c.c(this.f22792l.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.dl.d
                @Override // java.lang.Runnable
                public final void run() {
                    f fVar = this.f22779a;
                    fVar.f22790j = false;
                    if (fVar.f22781a.c() - fVar.f22789i >= 2000) {
                        fVar.f(false);
                    } else {
                        fVar.g();
                    }
                }
            }, Math.max(0L, (this.f22789i + 2000) - this.f22781a.c()), TimeUnit.MILLISECONDS), new com.google.android.libraries.navigation.internal.io.o(), this.f22793m);
        } catch (RejectedExecutionException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 313)).p("Failed to schedule hearbeat runnable; will force mark provider as inactive.");
            f(false);
        }
        this.f22790j = true;
    }
}
