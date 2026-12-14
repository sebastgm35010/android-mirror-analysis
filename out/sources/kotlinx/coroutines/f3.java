package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public final class f3 extends kotlinx.coroutines.internal.x {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ThreadLocal f52841h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public f3(CoroutineContext coroutineContext, Continuation continuation) {
        g3 g3Var = g3.f53026b;
        super(coroutineContext.get(g3Var) == null ? coroutineContext.plus(g3Var) : coroutineContext, continuation);
        this.f52841h0 = new ThreadLocal();
        if (continuation.getF48726b().get(ContinuationInterceptor.INSTANCE) instanceof j0) {
            return;
        }
        Object objC = kotlinx.coroutines.internal.d0.c(coroutineContext, null);
        kotlinx.coroutines.internal.d0.a(coroutineContext, objC);
        S0(coroutineContext, objC);
    }

    @Override // kotlinx.coroutines.internal.x, kotlinx.coroutines.a
    protected void M0(Object obj) {
        Pair pair = (Pair) this.f52841h0.get();
        if (pair != null) {
            kotlinx.coroutines.internal.d0.a((CoroutineContext) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), pair.getSecond());
            this.f52841h0.set(null);
        }
        Object objA = h0.a(obj, this.f53119g0);
        Continuation continuation = this.f53119g0;
        CoroutineContext f48726b = continuation.getF48726b();
        Object objC = kotlinx.coroutines.internal.d0.c(f48726b, null);
        f3 f3VarG = objC != kotlinx.coroutines.internal.d0.f53067a ? i0.g(continuation, f48726b, objC) : null;
        try {
            this.f53119g0.resumeWith(objA);
            Unit unit = Unit.f48771a;
        } finally {
            if (f3VarG == null || f3VarG.R0()) {
                kotlinx.coroutines.internal.d0.a(f48726b, objC);
            }
        }
    }

    public final boolean R0() {
        if (this.f52841h0.get() == null) {
            return false;
        }
        this.f52841h0.set(null);
        return true;
    }

    public final void S0(CoroutineContext coroutineContext, Object obj) {
        this.f52841h0.set(TuplesKt.a(coroutineContext, obj));
    }
}
