package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d2 {
    public static final b0 a(z1 z1Var) {
        return f2.a(z1Var);
    }

    public static final void c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        f2.c(coroutineContext, cancellationException);
    }

    public static final void e(z1 z1Var, CancellationException cancellationException) {
        f2.e(z1Var, cancellationException);
    }

    public static final void g(p pVar, Future future) {
        e2.a(pVar, future);
    }

    public static final f1 h(z1 z1Var, f1 f1Var) {
        return f2.g(z1Var, f1Var);
    }

    public static final void i(CoroutineContext coroutineContext) {
        f2.h(coroutineContext);
    }

    public static final void j(z1 z1Var) {
        f2.i(z1Var);
    }

    public static final z1 k(CoroutineContext coroutineContext) {
        return f2.j(coroutineContext);
    }
}
