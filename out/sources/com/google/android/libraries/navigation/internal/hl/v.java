package com.google.android.libraries.navigation.internal.hl;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.ba;
import com.google.android.libraries.navigation.internal.io.ab;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f25940a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f25941k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f25942l = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.hl.v");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f25943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ab f25944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ab f25945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ab f25946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ab f25947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f25948g = new r();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile CountDownLatch f25949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.io.e f25950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ie.g f25951j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final bl f25952m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile CountDownLatch f25953n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile CountDownLatch f25954o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Executor f25955p;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f25940a = timeUnit.toMillis(10L);
        timeUnit.toMillis(35L);
        fu.p(ba.EIT_TIMELINE_PUBLIC_URL, ba.EIT_TIMELINE_NOTIFICATION);
    }

    public v(bl blVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.ie.g gVar) {
        ac acVar = ac.INSTANCE;
        this.f25955p = acVar;
        this.f25950i = new com.google.android.libraries.navigation.internal.io.e(new q(this));
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MapEnvironmentImpl - startupScheduler.get()");
        try {
            this.f25952m = blVar;
            this.f25943b = eVar;
            this.f25951j = gVar;
            this.f25944c = new ab(acVar);
            this.f25945d = new ab(acVar);
            this.f25946e = new ab(acVar);
            this.f25947f = new ab(acVar);
            this.f25949h = new CountDownLatch(0);
            this.f25953n = new CountDownLatch(0);
            this.f25954o = new CountDownLatch(0);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private final void h(Runnable runnable, Executor executor, u uVar) {
        final t tVar = new t(runnable, executor, uVar);
        int iOrdinal = uVar.ordinal();
        if (iOrdinal == 0) {
            this.f25944c.execute(tVar);
            return;
        }
        if (iOrdinal == 1) {
            this.f25944c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25923a.f25945d.execute(tVar);
                }
            });
        } else if (iOrdinal == 2) {
            this.f25944c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25925a.f25946e.execute(tVar);
                }
            });
        } else {
            if (iOrdinal != 3) {
                return;
            }
            this.f25947f.execute(tVar);
        }
    }

    public final void a() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler.unleashMapStableTasks");
        try {
            this.f25947f.b();
        } catch (IllegalStateException unused) {
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
        if (dVarB != null) {
            Trace.endSection();
        }
        this.f25952m.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.p
            @Override // java.lang.Runnable
            public final void run() {
                int i7 = v.f25941k;
                if (com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler received OnInitialLabelingComplete") != null) {
                    Trace.endSection();
                }
                ap.UI_THREAD.f();
            }
        });
    }

    final void b() {
        ap.UI_THREAD.f();
        if (com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler signaling network readiness") != null) {
            Trace.endSection();
        }
        this.f25948g.a();
    }

    public final void c(Runnable runnable, Executor executor) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler.scheduleClientParametersLoadedTask");
        try {
            h(runnable, executor, u.ON_CLIENT_PARAMETERS_LOADED);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void d(Runnable runnable, Executor executor, u uVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler.schedulePostStartupTask");
        try {
            h(runnable, executor, uVar);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void e() {
        com.google.android.libraries.navigation.internal.io.e eVar;
        f();
        g();
        b();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler.unleashStartupCompleteTasks");
        try {
            ap.UI_THREAD.f();
            try {
                this.f25946e.b();
                this.f25954o.countDown();
                eVar = this.f25950i;
            } catch (IllegalStateException unused) {
                this.f25954o.countDown();
                eVar = this.f25950i;
            } catch (Throwable th) {
                this.f25954o.countDown();
                this.f25950i.a();
                throw th;
            }
            eVar.a();
            if (dVarB != null) {
                Trace.endSection();
            }
            this.f25943b.a(new c());
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public final void f() {
        CountDownLatch countDownLatch;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler.unleashClientParametersLoadedTasks");
        try {
            try {
                try {
                    this.f25944c.b();
                    countDownLatch = this.f25949h;
                } catch (Throwable th) {
                    this.f25949h.countDown();
                    throw th;
                }
            } catch (IllegalStateException unused) {
                countDownLatch = this.f25949h;
            }
            countDownLatch.countDown();
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public final void g() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("StartupScheduler.unleashFirstTransitionCompleteTasks");
        try {
            ap.UI_THREAD.f();
            try {
                this.f25945d.b();
                this.f25953n.countDown();
            } catch (IllegalStateException unused) {
                this.f25953n.countDown();
            } finally {
                this.f25953n.countDown();
                b();
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
