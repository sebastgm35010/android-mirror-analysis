package d1;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends g {
    public /* synthetic */ h(kotlinx.coroutines.flow.e eVar, CoroutineContext coroutineContext, int i7, c1.e eVar2, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, (i8 & 2) != 0 ? EmptyCoroutineContext.f48964b : coroutineContext, (i8 & 4) != 0 ? -3 : i7, (i8 & 8) != 0 ? c1.e.SUSPEND : eVar2);
    }

    @Override // d1.e
    protected e h(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return new h(this.f47262h0, coroutineContext, i7, eVar);
    }

    @Override // d1.e
    public kotlinx.coroutines.flow.e j() {
        return this.f47262h0;
    }

    @Override // d1.g
    protected Object q(kotlinx.coroutines.flow.f fVar, Continuation continuation) {
        Object objCollect = this.f47262h0.collect(fVar, continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
    }

    public h(kotlinx.coroutines.flow.e eVar, CoroutineContext coroutineContext, int i7, c1.e eVar2) {
        super(eVar, coroutineContext, i7, eVar2);
    }
}
