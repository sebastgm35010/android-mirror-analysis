package c1;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.m0;

/* JADX INFO: loaded from: classes7.dex */
final class s extends g implements t {
    public s(CoroutineContext coroutineContext, f fVar) {
        super(coroutineContext, fVar, true, true);
    }

    @Override // kotlinx.coroutines.a
    protected void N0(Throwable th, boolean z6) {
        if (R0().D(th) || z6) {
            return;
        }
        m0.a(getF48726b(), th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.a
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public void O0(Unit unit) {
        z.a.a(R0(), null, 1, null);
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.h2, kotlinx.coroutines.z1
    public boolean isActive() {
        return super.isActive();
    }

    @Override // c1.t
    public /* bridge */ /* synthetic */ z k() {
        return Q0();
    }
}
