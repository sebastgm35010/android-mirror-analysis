package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class h extends a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Thread f53027g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final j1 f53028h0;

    public h(CoroutineContext coroutineContext, Thread thread, j1 j1Var) {
        super(coroutineContext, true, true);
        this.f53027g0 = thread;
        this.f53028h0 = j1Var;
    }

    @Override // kotlinx.coroutines.h2
    protected void K(Object obj) {
        if (Intrinsics.e(Thread.currentThread(), this.f53027g0)) {
            return;
        }
        Thread thread = this.f53027g0;
        c.a();
        LockSupport.unpark(thread);
    }

    public final Object Q0() throws Throwable {
        c.a();
        try {
            j1 j1Var = this.f53028h0;
            if (j1Var != null) {
                j1.A(j1Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    j1 j1Var2 = this.f53028h0;
                    long jD = j1Var2 != null ? j1Var2.D() : Long.MAX_VALUE;
                    if (isCompleted()) {
                        j1 j1Var3 = this.f53028h0;
                        if (j1Var3 != null) {
                            j1.q(j1Var3, false, 1, null);
                        }
                        c.a();
                        Object objH = i2.h(g0());
                        d0 d0Var = objH instanceof d0 ? (d0) objH : null;
                        if (d0Var == null) {
                            return objH;
                        }
                        throw d0Var.f52820a;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jD);
                } catch (Throwable th) {
                    j1 j1Var4 = this.f53028h0;
                    if (j1Var4 != null) {
                        j1.q(j1Var4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            N(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            c.a();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.h2
    protected boolean k0() {
        return true;
    }
}
