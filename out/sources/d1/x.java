package d1;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements kotlinx.coroutines.flow.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1.z f47326b;

    public x(c1.z zVar) {
        this.f47326b = zVar;
    }

    @Override // kotlinx.coroutines.flow.f
    public Object emit(Object obj, Continuation continuation) {
        Object objE = this.f47326b.E(obj, continuation);
        return objE == kotlin.coroutines.intrinsics.a.c() ? objE : Unit.f48771a;
    }
}
