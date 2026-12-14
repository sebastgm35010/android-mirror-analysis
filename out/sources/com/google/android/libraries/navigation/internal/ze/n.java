package com.google.android.libraries.navigation.internal.ze;

import com.google.android.libraries.navigation.internal.yc.eg;
import com.google.android.libraries.navigation.internal.yc.ml;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
abstract class n extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final bg f42400b = new bg(n.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private eg f42401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f42402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f42403e;

    public n(eg egVar, boolean z6, boolean z7) {
        super(egVar.size());
        com.google.android.libraries.navigation.internal.ya.ar.q(egVar);
        this.f42401c = egVar;
        this.f42402d = z6;
        this.f42403e = z7;
    }

    private final void t(int i7, Future future) {
        try {
            g(i7, ci.a(future));
        } catch (ExecutionException e7) {
            u(e7.getCause());
        } catch (Throwable th) {
            u(th);
        }
    }

    private final void u(Throwable th) {
        com.google.android.libraries.navigation.internal.ya.ar.q(th);
        if (this.f42402d && !an(th)) {
            Set<Throwable> set = this.seenExceptions;
            if (set == null) {
                Set setH = ml.h();
                f(setH);
                r.f42406a.b(this, setH);
                Set<Throwable> set2 = this.seenExceptions;
                Objects.requireNonNull(set2);
                set = set2;
            }
            if (w(set, th)) {
                v(th);
                return;
            }
        }
        if (th instanceof Error) {
            v(th);
        }
    }

    private static void v(Throwable th) {
        f42400b.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    private static boolean w(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        eg egVar = this.f42401c;
        return egVar != null ? "futures=".concat(egVar.toString()) : super.am();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        eg egVar = this.f42401c;
        s(m.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (egVar != null)) {
            boolean zP = p();
            nj njVarListIterator = egVar.listIterator();
            while (njVarListIterator.hasNext()) {
                ((Future) njVarListIterator.next()).cancel(zP);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.r
    public final void f(Set set) {
        com.google.android.libraries.navigation.internal.ya.ar.q(set);
        if (isCancelled()) {
            return;
        }
        Throwable thK = k();
        Objects.requireNonNull(thK);
        w(set, thK);
    }

    public abstract void g(int i7, Object obj);

    public final void h(eg egVar) {
        int iA = r.f42406a.a(this);
        int i7 = 0;
        com.google.android.libraries.navigation.internal.ya.ar.l(iA >= 0, "Less than 0 remaining futures");
        if (iA == 0) {
            if (egVar != null) {
                nj njVarListIterator = egVar.listIterator();
                while (njVarListIterator.hasNext()) {
                    Future future = (Future) njVarListIterator.next();
                    if (!future.isCancelled()) {
                        t(i7, future);
                    }
                    i7++;
                }
            }
            this.seenExceptions = null;
            i();
            s(m.ALL_INPUT_FUTURES_PROCESSED);
        }
    }

    public abstract void i();

    final void q() {
        Objects.requireNonNull(this.f42401c);
        if (this.f42401c.isEmpty()) {
            i();
            return;
        }
        if (!this.f42402d) {
            final eg egVar = this.f42403e ? this.f42401c : null;
            Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ze.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f42395a.h(egVar);
                }
            };
            nj njVarListIterator = this.f42401c.listIterator();
            while (njVarListIterator.hasNext()) {
                bh bhVar = (bh) njVarListIterator.next();
                if (bhVar.isDone()) {
                    h(egVar);
                } else {
                    bhVar.l(runnable, ac.INSTANCE);
                }
            }
            return;
        }
        nj njVarListIterator2 = this.f42401c.listIterator();
        final int i7 = 0;
        while (njVarListIterator2.hasNext()) {
            final bh bhVar2 = (bh) njVarListIterator2.next();
            int i8 = i7 + 1;
            if (bhVar2.isDone()) {
                r(i7, bhVar2);
            } else {
                bhVar2.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ze.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f42392a.r(i7, bhVar2);
                    }
                }, ac.INSTANCE);
            }
            i7 = i8;
        }
    }

    public final void r(int i7, bh bhVar) {
        try {
            if (bhVar.isCancelled()) {
                this.f42401c = null;
                cancel(false);
            } else {
                t(i7, bhVar);
            }
        } finally {
            h((eg) null);
        }
    }

    public void s(m mVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(mVar);
        this.f42401c = null;
    }
}
