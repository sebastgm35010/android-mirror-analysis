package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a1 extends kotlinx.coroutines.scheduling.h {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f52806g0;

    public a1(int i7) {
        this.f52806g0 = i7;
    }

    public abstract void a(Object obj, Throwable th);

    public abstract Continuation c();

    public Throwable d(Object obj) {
        d0 d0Var = obj instanceof d0 ? (d0) obj : null;
        if (d0Var != null) {
            return d0Var.f52820a;
        }
        return null;
    }

    public Object g(Object obj) {
        return obj;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            kotlin.b.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        Intrinsics.g(th);
        m0.a(c().getF48726b(), new q0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        Object objB;
        Object objB2;
        kotlinx.coroutines.scheduling.i iVar = this.f53191f0;
        try {
            kotlinx.coroutines.internal.f fVar = (kotlinx.coroutines.internal.f) c();
            Continuation continuation = fVar.f53080i0;
            Object obj = fVar.f53082k0;
            CoroutineContext context = continuation.getF48726b();
            Object objC = kotlinx.coroutines.internal.d0.c(context, obj);
            f3 f3VarG = objC != kotlinx.coroutines.internal.d0.f53067a ? i0.g(continuation, context, objC) : null;
            try {
                CoroutineContext context2 = continuation.getF48726b();
                Object objI = i();
                Throwable thD = d(objI);
                z1 z1Var = (thD == null && b1.b(this.f52806g0)) ? (z1) context2.get(z1.f53241e0) : null;
                if (z1Var != null && !z1Var.isActive()) {
                    CancellationException cancellationExceptionV = z1Var.v();
                    a(objI, cancellationExceptionV);
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.b(ResultKt.a(cancellationExceptionV)));
                } else if (thD != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation.resumeWith(Result.b(ResultKt.a(thD)));
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation.resumeWith(Result.b(g(objI)));
                }
                Unit unit = Unit.f48771a;
                if (f3VarG == null || f3VarG.R0()) {
                    kotlinx.coroutines.internal.d0.a(context, objC);
                }
                try {
                    iVar.a();
                    objB2 = Result.b(Unit.f48771a);
                } catch (Throwable th) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objB2 = Result.b(ResultKt.a(th));
                }
                h(null, Result.d(objB2));
            } catch (Throwable th2) {
                if (f3VarG == null || f3VarG.R0()) {
                    kotlinx.coroutines.internal.d0.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                iVar.a();
                objB = Result.b(Unit.f48771a);
            } catch (Throwable th4) {
                Result.Companion companion6 = Result.INSTANCE;
                objB = Result.b(ResultKt.a(th4));
            }
            h(th3, Result.d(objB));
        }
    }
}
