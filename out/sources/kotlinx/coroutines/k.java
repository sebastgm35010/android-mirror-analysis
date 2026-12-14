package kotlinx.coroutines;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class k {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final Object a(CoroutineContext coroutineContext, Function2 function2) {
        j1 j1VarA;
        CoroutineContext coroutineContextE;
        Thread threadCurrentThread = Thread.currentThread();
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext.get(ContinuationInterceptor.INSTANCE);
        if (continuationInterceptor == null) {
            j1VarA = a3.f52808a.b();
            coroutineContextE = i0.e(s1.f53158b, coroutineContext.plus(j1VarA));
        } else {
            j1 j1Var = continuationInterceptor instanceof j1 ? (j1) continuationInterceptor : null;
            if (j1Var == null) {
                j1VarA = a3.f52808a.a();
            } else {
                j1 j1Var2 = j1Var.e0() ? j1Var : null;
                if (j1Var2 == null) {
                    j1VarA = a3.f52808a.a();
                } else {
                    j1VarA = j1Var2;
                }
            }
            coroutineContextE = i0.e(s1.f53158b, coroutineContext);
        }
        h hVar = new h(coroutineContextE, threadCurrentThread, j1VarA);
        hVar.P0(p0.DEFAULT, hVar, function2);
        return hVar.Q0();
    }

    public static /* synthetic */ Object b(CoroutineContext coroutineContext, Function2 function2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f48964b;
        }
        return j.e(coroutineContext, function2);
    }
}
