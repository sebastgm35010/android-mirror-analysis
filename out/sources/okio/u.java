package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
final class u implements b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OutputStream f59245b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final e0 f59246f0;

    public u(OutputStream out, e0 timeout) {
        Intrinsics.j(out, "out");
        Intrinsics.j(timeout, "timeout");
        this.f59245b = out;
        this.f59246f0 = timeout;
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f59245b.close();
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() throws IOException {
        this.f59245b.flush();
    }

    @Override // okio.b0
    public e0 timeout() {
        return this.f59246f0;
    }

    public String toString() {
        return "sink(" + this.f59245b + ')';
    }

    @Override // okio.b0
    public void write(f source, long j7) throws IOException {
        Intrinsics.j(source, "source");
        c.b(source.g0(), 0L, j7);
        while (j7 > 0) {
            this.f59246f0.throwIfReached();
            y yVar = source.f59210b;
            Intrinsics.g(yVar);
            int iMin = (int) Math.min(j7, yVar.f59263c - yVar.f59262b);
            this.f59245b.write(yVar.f59261a, yVar.f59262b, iMin);
            yVar.f59262b += iMin;
            long j8 = iMin;
            j7 -= j8;
            source.f0(source.g0() - j8);
            if (yVar.f59262b == yVar.f59263c) {
                source.f59210b = yVar.b();
                z.b(yVar);
            }
        }
    }
}
