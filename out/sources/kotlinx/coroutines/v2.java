package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
class v2 extends a {
    public v2(CoroutineContext coroutineContext, boolean z6) {
        super(coroutineContext, true, z6);
    }

    @Override // kotlinx.coroutines.h2
    protected boolean h0(Throwable th) {
        m0.a(getF48961b(), th);
        return true;
    }
}
