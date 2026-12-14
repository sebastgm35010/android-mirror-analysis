package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.n0;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f53074b;

    public e(CoroutineContext coroutineContext) {
        this.f53074b = coroutineContext;
    }

    @Override // kotlinx.coroutines.n0
    public CoroutineContext getCoroutineContext() {
        return this.f53074b;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
