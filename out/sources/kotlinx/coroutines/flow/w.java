package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.z1;

/* JADX INFO: loaded from: classes7.dex */
final class w implements i0, e, d1.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z1 f53001b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final /* synthetic */ i0 f53002f0;

    public w(i0 i0Var, z1 z1Var) {
        this.f53001b = z1Var;
        this.f53002f0 = i0Var;
    }

    @Override // d1.q
    public e b(CoroutineContext coroutineContext, int i7, c1.e eVar) {
        return k0.d(this, coroutineContext, i7, eVar);
    }

    @Override // kotlinx.coroutines.flow.y, kotlinx.coroutines.flow.e
    public Object collect(f fVar, Continuation continuation) {
        return this.f53002f0.collect(fVar, continuation);
    }

    @Override // kotlinx.coroutines.flow.i0
    public Object getValue() {
        return this.f53002f0.getValue();
    }
}
