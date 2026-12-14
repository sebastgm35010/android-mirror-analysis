package d1;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class o {
    public static final Object a(Function2 function2, Continuation continuation) {
        n nVar = new n(continuation.getF48726b(), continuation);
        Object objB = e1.b.b(nVar, nVar, function2);
        if (objB == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objB;
    }
}
