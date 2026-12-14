package d1;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient kotlinx.coroutines.flow.f f47240b;

    public a(kotlinx.coroutines.flow.f fVar) {
        super("Flow was aborted, no more elements needed");
        this.f47240b = fVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
