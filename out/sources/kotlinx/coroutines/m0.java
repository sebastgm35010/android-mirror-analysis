package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class m0 {
    public static final void a(CoroutineContext coroutineContext, Throwable th) {
        try {
            k0 k0Var = (k0) coroutineContext.get(k0.f53128d0);
            if (k0Var != null) {
                k0Var.n(coroutineContext, th);
            } else {
                l0.a(coroutineContext, th);
            }
        } catch (Throwable th2) {
            l0.a(coroutineContext, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        kotlin.b.a(runtimeException, th);
        return runtimeException;
    }
}
