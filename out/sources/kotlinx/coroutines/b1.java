package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b1 {
    public static final void a(a1 a1Var, int i7) {
        Continuation continuationC = a1Var.c();
        boolean z6 = i7 == 4;
        if (z6 || !(continuationC instanceof kotlinx.coroutines.internal.f) || b(i7) != b(a1Var.f52806g0)) {
            d(a1Var, continuationC, z6);
            return;
        }
        j0 j0Var = ((kotlinx.coroutines.internal.f) continuationC).f53079h0;
        CoroutineContext f48726b = continuationC.getF48726b();
        if (j0Var.isDispatchNeeded(f48726b)) {
            j0Var.dispatch(f48726b, a1Var);
        } else {
            e(a1Var);
        }
    }

    public static final boolean b(int i7) {
        return i7 == 1 || i7 == 2;
    }

    public static final boolean c(int i7) {
        return i7 == 2;
    }

    public static final void d(a1 a1Var, Continuation continuation, boolean z6) {
        Object objG;
        Object objI = a1Var.i();
        Throwable thD = a1Var.d(objI);
        if (thD != null) {
            Result.Companion companion = Result.INSTANCE;
            objG = ResultKt.a(thD);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objG = a1Var.g(objI);
        }
        Object objB = Result.b(objG);
        if (!z6) {
            continuation.resumeWith(objB);
            return;
        }
        kotlinx.coroutines.internal.f fVar = (kotlinx.coroutines.internal.f) continuation;
        Continuation continuation2 = fVar.f53080i0;
        Object obj = fVar.f53082k0;
        CoroutineContext f48726b = continuation2.getF48726b();
        Object objC = kotlinx.coroutines.internal.d0.c(f48726b, obj);
        f3 f3VarG = objC != kotlinx.coroutines.internal.d0.f53067a ? i0.g(continuation2, f48726b, objC) : null;
        try {
            fVar.f53080i0.resumeWith(objB);
            Unit unit = Unit.f48771a;
        } finally {
            if (f3VarG == null || f3VarG.R0()) {
                kotlinx.coroutines.internal.d0.a(f48726b, objC);
            }
        }
    }

    private static final void e(a1 a1Var) {
        j1 j1VarB = a3.f52808a.b();
        if (j1VarB.B()) {
            j1VarB.t(a1Var);
            return;
        }
        j1VarB.x(true);
        try {
            d(a1Var, a1Var.c(), true);
            do {
            } while (j1VarB.O());
        } catch (Throwable th) {
            try {
                a1Var.h(th, null);
            } finally {
                j1VarB.p(true);
            }
        }
    }
}
