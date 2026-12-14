package d1;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* JADX INFO: loaded from: classes7.dex */
final class y implements Continuation, CoroutineStackFrame {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Continuation f47327b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final CoroutineContext f47328f0;

    public y(Continuation continuation, CoroutineContext coroutineContext) {
        this.f47327b = continuation;
        this.f47328f0 = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.f47327b;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return this.f47328f0;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        this.f47327b.resumeWith(obj);
    }
}
