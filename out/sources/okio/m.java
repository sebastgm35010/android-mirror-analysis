package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class m extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e0 f59229a;

    public m(e0 delegate) {
        Intrinsics.j(delegate, "delegate");
        this.f59229a = delegate;
    }

    public final e0 a() {
        return this.f59229a;
    }

    public final m b(e0 delegate) {
        Intrinsics.j(delegate, "delegate");
        this.f59229a = delegate;
        return this;
    }

    @Override // okio.e0
    public e0 clearDeadline() {
        return this.f59229a.clearDeadline();
    }

    @Override // okio.e0
    public e0 clearTimeout() {
        return this.f59229a.clearTimeout();
    }

    @Override // okio.e0
    public long deadlineNanoTime() {
        return this.f59229a.deadlineNanoTime();
    }

    @Override // okio.e0
    public boolean hasDeadline() {
        return this.f59229a.hasDeadline();
    }

    @Override // okio.e0
    public void throwIfReached() throws IOException {
        this.f59229a.throwIfReached();
    }

    @Override // okio.e0
    public e0 timeout(long j7, TimeUnit unit) {
        Intrinsics.j(unit, "unit");
        return this.f59229a.timeout(j7, unit);
    }

    @Override // okio.e0
    public long timeoutNanos() {
        return this.f59229a.timeoutNanos();
    }

    @Override // okio.e0
    public e0 deadlineNanoTime(long j7) {
        return this.f59229a.deadlineNanoTime(j7);
    }
}
