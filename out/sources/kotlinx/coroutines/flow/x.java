package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
final class x extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f53003b;

    public x(Function2 function2) {
        this.f53003b = function2;
    }

    @Override // kotlinx.coroutines.flow.a
    public Object c(f fVar, Continuation continuation) {
        Object objInvoke = this.f53003b.invoke(fVar, continuation);
        return objInvoke == kotlin.coroutines.intrinsics.a.c() ? objInvoke : Unit.f48771a;
    }
}
