package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i3 {
    public static final Object a(Continuation continuation) {
        Object objC;
        CoroutineContext f48726b = continuation.getF48726b();
        d2.i(f48726b);
        Continuation continuationB = IntrinsicsKt__IntrinsicsJvmKt.b(continuation);
        kotlinx.coroutines.internal.f fVar = continuationB instanceof kotlinx.coroutines.internal.f ? (kotlinx.coroutines.internal.f) continuationB : null;
        if (fVar == null) {
            objC = Unit.f48771a;
        } else {
            if (fVar.f53079h0.isDispatchNeeded(f48726b)) {
                fVar.l(f48726b, Unit.f48771a);
            } else {
                h3 h3Var = new h3();
                CoroutineContext coroutineContextPlus = f48726b.plus(h3Var);
                Unit unit = Unit.f48771a;
                fVar.l(coroutineContextPlus, unit);
                objC = (!h3Var.f53045b || kotlinx.coroutines.internal.g.d(fVar)) ? kotlin.coroutines.intrinsics.a.c() : unit;
            }
            objC = kotlin.coroutines.intrinsics.a.c();
        }
        if (objC == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objC == kotlin.coroutines.intrinsics.a.c() ? objC : Unit.f48771a;
    }
}
