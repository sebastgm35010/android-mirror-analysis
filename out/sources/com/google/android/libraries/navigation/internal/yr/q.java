package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.ya.bm;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bz;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.by;
import com.google.android.libraries.navigation.internal.ze.t;
import com.google.android.libraries.navigation.internal.ze.u;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends com.google.android.libraries.navigation.internal.ze.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f40638a = Logger.getLogger(q.class.getCanonicalName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f40639b = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final k f40640i = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final br f40641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f40642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final as f40643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bm f40644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bl f40645g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f40647j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Executor f40648n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile int f40646h = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicReference f40649o = new AtomicReference(ax.g(new Object()));

    public q(br brVar, g gVar, as asVar, Executor executor, ScheduledExecutorService scheduledExecutorService, bz bzVar, k kVar) {
        this.f40641c = brVar;
        this.f40642d = gVar;
        this.f40643e = asVar;
        ar.q(executor);
        this.f40648n = new m(this, executor);
        this.f40645g = com.google.android.libraries.navigation.internal.ze.br.a(scheduledExecutorService);
        this.f40647j = kVar;
        this.f40644f = bm.b(bzVar);
        f(0L, TimeUnit.MILLISECONDS);
        l(new l(this, kVar), executor);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        bh bhVar = (bh) this.f40649o.get();
        String string = bhVar.toString();
        g gVar = this.f40642d;
        as asVar = this.f40643e;
        return "futureSupplier=[" + String.valueOf(this.f40641c) + "], shouldContinue=[" + String.valueOf(asVar) + "], strategy=[" + String.valueOf(gVar) + "], tries=[" + this.f40646h + "]" + (bhVar.isDone() ? "" : com.google.android.libraries.navigation.internal.b.b.g(string, ", activeTry=[", "]"));
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        bh bhVar = (bh) this.f40649o.getAndSet(ax.e());
        if (bhVar != null) {
            boolean z6 = true;
            if (isCancelled() && !p()) {
                z6 = false;
            }
            bhVar.cancel(z6);
        }
    }

    public final void f(final long j7, final TimeUnit timeUnit) {
        by byVar = new by();
        bh bhVarI = (bh) this.f40649o.getAndSet(byVar);
        if (j7 != 0) {
            bhVarI = com.google.android.libraries.navigation.internal.ze.j.i(bhVarI, new t() { // from class: com.google.android.libraries.navigation.internal.yr.h
                @Override // com.google.android.libraries.navigation.internal.ze.t
                public final bh a(Object obj) {
                    return this.f40620a.f40645g.schedule(new u(), j7, timeUnit);
                }
            }, ac.INSTANCE);
        }
        final bh bhVarI2 = com.google.android.libraries.navigation.internal.ze.j.i(bhVarI, new t() { // from class: com.google.android.libraries.navigation.internal.yr.i
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                q qVar = this.f40623a;
                qVar.f40646h++;
                try {
                    return (bh) qVar.f40641c.a();
                } catch (Exception e7) {
                    qVar.an(e7);
                    return ax.g(null);
                }
            }
        }, this.f40648n);
        byVar.aC(com.google.android.libraries.navigation.internal.ze.c.i(bhVarI2, Exception.class, new t() { // from class: com.google.android.libraries.navigation.internal.yr.j
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) throws a {
                bh bhVar = bhVarI2;
                Exception exc = (Exception) obj;
                if (bhVar.isCancelled()) {
                    return bhVar;
                }
                q qVar = this.f40624a;
                bm bmVar = qVar.f40644f;
                int i7 = qVar.f40646h;
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                long jC = qVar.f40642d.c(i7, bmVar.a(timeUnit2));
                if (jC < 0 || !qVar.f40643e.a(exc)) {
                    q.f40638a.logp(Level.FINE, "com.google.common.labs.concurrent.RetryingFuture$1", "terminalExceptionCaught", "RetryingFuture caught terminal exception", (Throwable) exc);
                    throw new a(exc);
                }
                q.f40638a.logp(Level.FINE, "com.google.common.labs.concurrent.RetryingFuture$1", "retryableExceptionCaught", "RetryingFuture caught exception; retrying", (Throwable) exc);
                qVar.f(jC, timeUnit2);
                return ax.g(q.f40639b);
            }
        }, this.f40648n));
        byVar.l(new n(this, byVar), ac.INSTANCE);
    }
}
