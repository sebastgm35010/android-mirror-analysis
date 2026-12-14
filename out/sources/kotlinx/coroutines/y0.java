package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
final class y0 extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f53238b;

    public y0(CoroutineContext coroutineContext) {
        this.f53238b = coroutineContext;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f53238b.toString();
    }
}
