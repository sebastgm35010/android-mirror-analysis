package okio;

import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f59226b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final g f59227f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Deflater f59228g0;

    public j(g sink, Deflater deflater) {
        Intrinsics.j(sink, "sink");
        Intrinsics.j(deflater, "deflater");
        this.f59227f0 = sink;
        this.f59228g0 = deflater;
    }

    private final void c(boolean z6) {
        y yVarJ0;
        int iDeflate;
        f fVarF = this.f59227f0.F();
        while (true) {
            yVarJ0 = fVarF.j0(1);
            if (z6) {
                Deflater deflater = this.f59228g0;
                byte[] bArr = yVarJ0.f59261a;
                int i7 = yVarJ0.f59263c;
                iDeflate = deflater.deflate(bArr, i7, 8192 - i7, 2);
            } else {
                Deflater deflater2 = this.f59228g0;
                byte[] bArr2 = yVarJ0.f59261a;
                int i8 = yVarJ0.f59263c;
                iDeflate = deflater2.deflate(bArr2, i8, 8192 - i8);
            }
            if (iDeflate > 0) {
                yVarJ0.f59263c += iDeflate;
                fVarF.f0(fVarF.g0() + ((long) iDeflate));
                this.f59227f0.T();
            } else if (this.f59228g0.needsInput()) {
                break;
            }
        }
        if (yVarJ0.f59262b == yVarJ0.f59263c) {
            fVarF.f59210b = yVarJ0.b();
            z.b(yVarJ0);
        }
    }

    @Override // okio.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f59226b) {
            return;
        }
        d();
        th = null;
        try {
            this.f59228g0.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f59227f0.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f59226b = true;
        if (th != null) {
            throw th;
        }
    }

    public final void d() {
        this.f59228g0.finish();
        c(false);
    }

    @Override // okio.b0, java.io.Flushable
    public void flush() {
        c(true);
        this.f59227f0.flush();
    }

    @Override // okio.b0
    public e0 timeout() {
        return this.f59227f0.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f59227f0 + ')';
    }

    @Override // okio.b0
    public void write(f source, long j7) {
        Intrinsics.j(source, "source");
        c.b(source.g0(), 0L, j7);
        while (j7 > 0) {
            y yVar = source.f59210b;
            Intrinsics.g(yVar);
            int iMin = (int) Math.min(j7, yVar.f59263c - yVar.f59262b);
            this.f59228g0.setInput(yVar.f59261a, yVar.f59262b, iMin);
            c(false);
            long j8 = iMin;
            source.f0(source.g0() - j8);
            int i7 = yVar.f59262b + iMin;
            yVar.f59262b = i7;
            if (i7 == yVar.f59263c) {
                source.f59210b = yVar.b();
                z.b(yVar);
            }
            j7 -= j8;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(b0 sink, Deflater deflater) {
        this(q.c(sink), deflater);
        Intrinsics.j(sink, "sink");
        Intrinsics.j(deflater, "deflater");
    }
}
