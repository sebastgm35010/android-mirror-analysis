package e1;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.internal.x;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static final void a(Function2 function2, Object obj, Continuation continuation) {
        Continuation continuationA = DebugProbesKt.a(continuation);
        try {
            CoroutineContext f48726b = continuation.getF48726b();
            Object objC = d0.c(f48726b, null);
            try {
                Object objInvoke = ((Function2) TypeIntrinsics.f(function2, 2)).invoke(obj, continuationA);
                d0.a(f48726b, objC);
                if (objInvoke != kotlin.coroutines.intrinsics.a.c()) {
                    continuationA.resumeWith(Result.b(objInvoke));
                }
            } catch (Throwable th) {
                d0.a(f48726b, objC);
                throw th;
            }
        } catch (Throwable th2) {
            Result.Companion companion = Result.INSTANCE;
            continuationA.resumeWith(Result.b(ResultKt.a(th2)));
        }
    }

    public static final Object b(x xVar, Object obj, Function2 function2) {
        Object d0Var;
        Object objP0;
        try {
            d0Var = ((Function2) TypeIntrinsics.f(function2, 2)).invoke(obj, xVar);
        } catch (Throwable th) {
            d0Var = new kotlinx.coroutines.d0(th, false, 2, null);
        }
        if (d0Var != kotlin.coroutines.intrinsics.a.c() && (objP0 = xVar.p0(d0Var)) != i2.f53053b) {
            if (objP0 instanceof kotlinx.coroutines.d0) {
                throw ((kotlinx.coroutines.d0) objP0).f52820a;
            }
            return i2.h(objP0);
        }
        return kotlin.coroutines.intrinsics.a.c();
    }

    public static final Object c(x xVar, Object obj, Function2 function2) throws Throwable {
        Object d0Var;
        Object objP0;
        try {
            d0Var = ((Function2) TypeIntrinsics.f(function2, 2)).invoke(obj, xVar);
        } catch (Throwable th) {
            d0Var = new kotlinx.coroutines.d0(th, false, 2, null);
        }
        if (d0Var != kotlin.coroutines.intrinsics.a.c() && (objP0 = xVar.p0(d0Var)) != i2.f53053b) {
            if (objP0 instanceof kotlinx.coroutines.d0) {
                Throwable th2 = ((kotlinx.coroutines.d0) objP0).f52820a;
                if (!(th2 instanceof b3) || ((b3) th2).f52810b != xVar) {
                    throw th2;
                }
                if (d0Var instanceof kotlinx.coroutines.d0) {
                    throw ((kotlinx.coroutines.d0) d0Var).f52820a;
                }
            } else {
                d0Var = i2.h(objP0);
            }
            return d0Var;
        }
        return kotlin.coroutines.intrinsics.a.c();
    }
}
