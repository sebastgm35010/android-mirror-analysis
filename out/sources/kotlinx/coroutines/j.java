package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {
    public static final u0 a(n0 n0Var, CoroutineContext coroutineContext, p0 p0Var, Function2 function2) {
        return l.a(n0Var, coroutineContext, p0Var, function2);
    }

    public static final z1 c(n0 n0Var, CoroutineContext coroutineContext, p0 p0Var, Function2 function2) {
        return l.c(n0Var, coroutineContext, p0Var, function2);
    }

    public static final Object e(CoroutineContext coroutineContext, Function2 function2) {
        return k.a(coroutineContext, function2);
    }

    public static final Object g(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        return l.e(coroutineContext, function2, continuation);
    }
}
