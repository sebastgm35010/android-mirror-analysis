package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class l {
    public static final u0 a(n0 n0Var, CoroutineContext coroutineContext, p0 p0Var, Function2 function2) {
        CoroutineContext coroutineContextE = i0.e(n0Var, coroutineContext);
        v0 j2Var = p0Var.k() ? new j2(coroutineContextE, function2) : new v0(coroutineContextE, true);
        j2Var.P0(p0Var, j2Var, function2);
        return j2Var;
    }

    public static /* synthetic */ u0 b(n0 n0Var, CoroutineContext coroutineContext, p0 p0Var, Function2 function2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f48964b;
        }
        if ((i7 & 2) != 0) {
            p0Var = p0.DEFAULT;
        }
        return j.a(n0Var, coroutineContext, p0Var, function2);
    }

    public static final z1 c(n0 n0Var, CoroutineContext coroutineContext, p0 p0Var, Function2 function2) {
        CoroutineContext coroutineContextE = i0.e(n0Var, coroutineContext);
        a k2Var = p0Var.k() ? new k2(coroutineContextE, function2) : new v2(coroutineContextE, true);
        k2Var.P0(p0Var, k2Var, function2);
        return k2Var;
    }

    public static /* synthetic */ z1 d(n0 n0Var, CoroutineContext coroutineContext, p0 p0Var, Function2 function2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f48964b;
        }
        if ((i7 & 2) != 0) {
            p0Var = p0.DEFAULT;
        }
        return j.c(n0Var, coroutineContext, p0Var, function2);
    }

    public static final Object e(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) throws Throwable {
        Object objR0;
        CoroutineContext context = continuation.getF48726b();
        CoroutineContext coroutineContextD = i0.d(context, coroutineContext);
        d2.i(coroutineContextD);
        if (coroutineContextD == context) {
            kotlinx.coroutines.internal.x xVar = new kotlinx.coroutines.internal.x(coroutineContextD, continuation);
            objR0 = e1.b.b(xVar, xVar, function2);
        } else {
            ContinuationInterceptor.Companion companion = ContinuationInterceptor.INSTANCE;
            if (Intrinsics.e(coroutineContextD.get(companion), context.get(companion))) {
                f3 f3Var = new f3(coroutineContextD, continuation);
                Object objC = kotlinx.coroutines.internal.d0.c(coroutineContextD, null);
                try {
                    Object objB = e1.b.b(f3Var, f3Var, function2);
                    kotlinx.coroutines.internal.d0.a(coroutineContextD, objC);
                    objR0 = objB;
                } catch (Throwable th) {
                    kotlinx.coroutines.internal.d0.a(coroutineContextD, objC);
                    throw th;
                }
            } else {
                z0 z0Var = new z0(coroutineContextD, continuation);
                e1.a.d(function2, z0Var, z0Var, null, 4, null);
                objR0 = z0Var.R0();
            }
        }
        if (objR0 == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objR0;
    }
}
