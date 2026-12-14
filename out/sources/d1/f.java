package d1;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.internal.d0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    public static final Object b(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation) {
        Object objC = d0.c(coroutineContext, obj2);
        try {
            Object objInvoke = ((Function2) TypeIntrinsics.f(function2, 2)).invoke(obj, new y(continuation, coroutineContext));
            d0.a(coroutineContext, objC);
            if (objInvoke == kotlin.coroutines.intrinsics.a.c()) {
                DebugProbesKt.c(continuation);
            }
            return objInvoke;
        } catch (Throwable th) {
            d0.a(coroutineContext, objC);
            throw th;
        }
    }

    public static /* synthetic */ Object c(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, Continuation continuation, int i7, Object obj3) {
        if ((i7 & 4) != 0) {
            obj2 = d0.b(coroutineContext);
        }
        return b(coroutineContext, obj, obj2, function2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.coroutines.flow.f d(kotlinx.coroutines.flow.f fVar, CoroutineContext coroutineContext) {
        return ((fVar instanceof x) || (fVar instanceof s)) ? fVar : new a0(fVar, coroutineContext);
    }
}
