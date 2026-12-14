package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
class c extends d1.e {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Function2 f52854h0;

    public /* synthetic */ c(Function2 function2, CoroutineContext coroutineContext, int i7, c1.e eVar, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i8 & 2) != 0 ? EmptyCoroutineContext.f48964b : coroutineContext, (i8 & 4) != 0 ? -2 : i7, (i8 & 8) != 0 ? c1.e.SUSPEND : eVar);
    }

    static /* synthetic */ Object n(c cVar, c1.t tVar, Continuation continuation) {
        Object objInvoke = cVar.f52854h0.invoke(tVar, continuation);
        return objInvoke == kotlin.coroutines.intrinsics.a.c() ? objInvoke : Unit.f48771a;
    }

    @Override // d1.e
    protected Object e(c1.t tVar, Continuation continuation) {
        return n(this, tVar, continuation);
    }

    @Override // d1.e
    protected d1.e h(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return new c(this.f52854h0, coroutineContext, i7, eVar);
    }

    @Override // d1.e
    public String toString() {
        return "block[" + this.f52854h0 + "] -> " + super.toString();
    }

    public c(Function2 function2, CoroutineContext coroutineContext, int i7, c1.e eVar) {
        super(coroutineContext, i7, eVar);
        this.f52854h0 = function2;
    }
}
