package d1;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
final class n extends kotlinx.coroutines.internal.x {
    public n(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, continuation);
    }

    @Override // kotlinx.coroutines.h2
    public boolean T(Throwable th) {
        if (th instanceof k) {
            return true;
        }
        return O(th);
    }
}
