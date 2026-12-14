package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes7.dex */
public abstract class l1 extends j1 {
    protected abstract Thread f0();

    protected void g0(long j7, k1.c cVar) {
        s0.f53156j0.r0(j7, cVar);
    }

    protected final void h0() {
        Thread threadF0 = f0();
        if (Thread.currentThread() != threadF0) {
            c.a();
            LockSupport.unpark(threadF0);
        }
    }
}
