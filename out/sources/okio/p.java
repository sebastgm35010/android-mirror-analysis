package okio;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
final class p implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InputStream f59239b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final e0 f59240f0;

    public p(InputStream input, e0 timeout) {
        Intrinsics.j(input, "input");
        Intrinsics.j(timeout, "timeout");
        this.f59239b = input;
        this.f59240f0 = timeout;
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f59239b.close();
    }

    @Override // okio.d0
    public long read(f sink, long j7) throws IOException {
        Intrinsics.j(sink, "sink");
        if (j7 == 0) {
            return 0L;
        }
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        try {
            this.f59240f0.throwIfReached();
            y yVarJ0 = sink.j0(1);
            int i7 = this.f59239b.read(yVarJ0.f59261a, yVarJ0.f59263c, (int) Math.min(j7, 8192 - yVarJ0.f59263c));
            if (i7 != -1) {
                yVarJ0.f59263c += i7;
                long j8 = i7;
                sink.f0(sink.g0() + j8);
                return j8;
            }
            if (yVarJ0.f59262b != yVarJ0.f59263c) {
                return -1L;
            }
            sink.f59210b = yVarJ0.b();
            z.b(yVarJ0);
            return -1L;
        } catch (AssertionError e7) {
            if (q.e(e7)) {
                throw new IOException(e7);
            }
            throw e7;
        }
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f59240f0;
    }

    public String toString() {
        return "source(" + this.f59239b + ')';
    }
}
