package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.a3;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z f53084a = new z("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f53085b = new z("REUSABLE_CLAIMED");

    public static final void b(Continuation continuation, Object obj, Function1 function1) {
        if (!(continuation instanceof f)) {
            continuation.resumeWith(obj);
            return;
        }
        f fVar = (f) continuation;
        Object objB = kotlinx.coroutines.h0.b(obj, function1);
        if (fVar.f53079h0.isDispatchNeeded(fVar.getF48726b())) {
            fVar.f53081j0 = objB;
            fVar.f52806g0 = 1;
            fVar.f53079h0.dispatch(fVar.getF48726b(), fVar);
            return;
        }
        j1 j1VarB = a3.f52808a.b();
        if (j1VarB.B()) {
            fVar.f53081j0 = objB;
            fVar.f52806g0 = 1;
            j1VarB.t(fVar);
            return;
        }
        j1VarB.x(true);
        try {
            z1 z1Var = (z1) fVar.getF48726b().get(z1.f53241e0);
            if (z1Var == null || z1Var.isActive()) {
                Continuation continuation2 = fVar.f53080i0;
                Object obj2 = fVar.f53082k0;
                CoroutineContext context = continuation2.getF48726b();
                Object objC = d0.c(context, obj2);
                f3 f3VarG = objC != d0.f53067a ? kotlinx.coroutines.i0.g(continuation2, context, objC) : null;
                try {
                    fVar.f53080i0.resumeWith(obj);
                    Unit unit = Unit.f48771a;
                    if (f3VarG == null || f3VarG.R0()) {
                        d0.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (f3VarG == null || f3VarG.R0()) {
                        d0.a(context, objC);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionV = z1Var.v();
                fVar.a(objB, cancellationExceptionV);
                Result.Companion companion = Result.INSTANCE;
                fVar.resumeWith(Result.b(ResultKt.a(cancellationExceptionV)));
            }
            while (j1VarB.O()) {
            }
        } catch (Throwable th2) {
            try {
                fVar.h(th2, null);
            } finally {
                j1VarB.p(true);
            }
        }
    }

    public static /* synthetic */ void c(Continuation continuation, Object obj, Function1 function1, int i7, Object obj2) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        b(continuation, obj, function1);
    }

    public static final boolean d(f fVar) {
        Unit unit = Unit.f48771a;
        j1 j1VarB = a3.f52808a.b();
        if (j1VarB.C()) {
            return false;
        }
        if (j1VarB.B()) {
            fVar.f53081j0 = unit;
            fVar.f52806g0 = 1;
            j1VarB.t(fVar);
            return true;
        }
        j1VarB.x(true);
        try {
            fVar.run();
            do {
            } while (j1VarB.O());
        } catch (Throwable th) {
            try {
                fVar.h(th, null);
            } finally {
                j1VarB.p(true);
            }
        }
        return false;
    }
}
