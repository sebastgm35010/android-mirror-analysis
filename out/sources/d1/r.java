package d1;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
final class r implements Continuation {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f47311b = new r();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final CoroutineContext f47312f0 = EmptyCoroutineContext.f48964b;

    private r() {
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return f47312f0;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
    }
}
