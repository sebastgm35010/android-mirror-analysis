package kotlinx.coroutines.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends kotlinx.coroutines.j0 implements Runnable, w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlinx.coroutines.j0 f53087b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f53088f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final /* synthetic */ w0 f53089g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final n f53090h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Object f53091i0;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public i(kotlinx.coroutines.j0 j0Var, int i7) {
        this.f53087b = j0Var;
        this.f53088f0 = i7;
        w0 w0Var = j0Var instanceof w0 ? (w0) j0Var : null;
        this.f53089g0 = w0Var == null ? t0.a() : w0Var;
        this.f53090h0 = new n(false);
        this.f53091i0 = new Object();
    }

    private final boolean p(Runnable runnable) {
        this.f53090h0.a(runnable);
        return this.runningWorkers >= this.f53088f0;
    }

    private final boolean q() {
        synchronized (this.f53091i0) {
            if (this.runningWorkers >= this.f53088f0) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // kotlinx.coroutines.j0
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        if (p(runnable) || !q()) {
            return;
        }
        this.f53087b.dispatch(this, this);
    }

    @Override // kotlinx.coroutines.j0
    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        if (p(runnable) || !q()) {
            return;
        }
        this.f53087b.dispatchYield(this, this);
    }

    @Override // kotlinx.coroutines.w0
    public void k(long j7, kotlinx.coroutines.p pVar) {
        this.f53089g0.k(j7, pVar);
    }

    @Override // kotlinx.coroutines.j0
    public kotlinx.coroutines.j0 limitedParallelism(int i7) {
        j.a(i7);
        return i7 >= this.f53088f0 ? this : super.limitedParallelism(i7);
    }

    @Override // kotlinx.coroutines.w0
    public f1 m(long j7, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f53089g0.m(j7, runnable, coroutineContext);
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            int i7 = 0;
            while (true) {
                Runnable runnable = (Runnable) this.f53090h0.d();
                if (runnable != null) {
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        m0.a(EmptyCoroutineContext.f48964b, th);
                    }
                    i7++;
                    if (i7 >= 16 && this.f53087b.isDispatchNeeded(this)) {
                        this.f53087b.dispatch(this, this);
                        return;
                    }
                }
            }
            synchronized (this.f53091i0) {
                this.runningWorkers--;
                if (this.f53090h0.c() == 0) {
                    return;
                }
                this.runningWorkers++;
                Unit unit = Unit.f48771a;
            }
        }
    }
}
