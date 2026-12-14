package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
class v0 extends a implements u0 {
    public v0(CoroutineContext coroutineContext, boolean z6) {
        super(coroutineContext, true, z6);
    }

    static /* synthetic */ Object Q0(v0 v0Var, Continuation continuation) throws Throwable {
        Object objL = v0Var.L(continuation);
        kotlin.coroutines.intrinsics.a.c();
        return objL;
    }

    @Override // kotlinx.coroutines.u0
    public Object c(Continuation continuation) {
        return Q0(this, continuation);
    }

    @Override // kotlinx.coroutines.u0
    public Object getCompleted() {
        return Z();
    }
}
