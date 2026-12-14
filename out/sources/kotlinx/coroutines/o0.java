package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class o0 {
    public static final n0 a(CoroutineContext coroutineContext) {
        if (coroutineContext.get(z1.f53241e0) == null) {
            coroutineContext = coroutineContext.plus(f2.b(null, 1, null));
        }
        return new kotlinx.coroutines.internal.e(coroutineContext);
    }

    public static final n0 b() {
        return new kotlinx.coroutines.internal.e(x2.b(null, 1, null).plus(d1.c()));
    }

    public static final void c(n0 n0Var, CancellationException cancellationException) {
        z1 z1Var = (z1) n0Var.getCoroutineContext().get(z1.f53241e0);
        if (z1Var != null) {
            z1Var.a(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + n0Var).toString());
    }

    public static /* synthetic */ void d(n0 n0Var, CancellationException cancellationException, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            cancellationException = null;
        }
        c(n0Var, cancellationException);
    }

    public static final Object e(Function2 function2, Continuation continuation) {
        kotlinx.coroutines.internal.x xVar = new kotlinx.coroutines.internal.x(continuation.getF48726b(), continuation);
        Object objB = e1.b.b(xVar, xVar, function2);
        if (objB == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objB;
    }

    public static final void f(n0 n0Var) {
        d2.i(n0Var.getCoroutineContext());
    }

    public static final boolean g(n0 n0Var) {
        z1 z1Var = (z1) n0Var.getCoroutineContext().get(z1.f53241e0);
        if (z1Var != null) {
            return z1Var.isActive();
        }
        return true;
    }
}
