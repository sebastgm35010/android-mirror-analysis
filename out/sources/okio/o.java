package okio;

import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f59235b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f59236f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final h f59237g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Inflater f59238h0;

    public o(h source, Inflater inflater) {
        Intrinsics.j(source, "source");
        Intrinsics.j(inflater, "inflater");
        this.f59237g0 = source;
        this.f59238h0 = inflater;
    }

    private final void k() {
        int i7 = this.f59235b;
        if (i7 == 0) {
            return;
        }
        int remaining = i7 - this.f59238h0.getRemaining();
        this.f59235b -= remaining;
        this.f59237g0.skip(remaining);
    }

    public final long a(f sink, long j7) throws IOException {
        Intrinsics.j(sink, "sink");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (!(!this.f59236f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        if (j7 == 0) {
            return 0L;
        }
        try {
            y yVarJ0 = sink.j0(1);
            int iMin = (int) Math.min(j7, 8192 - yVarJ0.f59263c);
            d();
            int iInflate = this.f59238h0.inflate(yVarJ0.f59261a, yVarJ0.f59263c, iMin);
            k();
            if (iInflate > 0) {
                yVarJ0.f59263c += iInflate;
                long j8 = iInflate;
                sink.f0(sink.g0() + j8);
                return j8;
            }
            if (yVarJ0.f59262b == yVarJ0.f59263c) {
                sink.f59210b = yVarJ0.b();
                z.b(yVarJ0);
            }
            return 0L;
        } catch (DataFormatException e7) {
            throw new IOException(e7);
        }
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f59236f0) {
            return;
        }
        this.f59238h0.end();
        this.f59236f0 = true;
        this.f59237g0.close();
    }

    public final boolean d() {
        if (!this.f59238h0.needsInput()) {
            return false;
        }
        if (this.f59237g0.a0()) {
            return true;
        }
        y yVar = this.f59237g0.F().f59210b;
        Intrinsics.g(yVar);
        int i7 = yVar.f59263c;
        int i8 = yVar.f59262b;
        int i9 = i7 - i8;
        this.f59235b = i9;
        this.f59238h0.setInput(yVar.f59261a, i8, i9);
        return false;
    }

    @Override // okio.d0
    public long read(f sink, long j7) throws IOException {
        Intrinsics.j(sink, "sink");
        do {
            long jA = a(sink, j7);
            if (jA > 0) {
                return jA;
            }
            if (this.f59238h0.finished() || this.f59238h0.needsDictionary()) {
                return -1L;
            }
        } while (!this.f59237g0.a0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f59237g0.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(d0 source, Inflater inflater) {
        this(q.d(source), inflater);
        Intrinsics.j(source, "source");
        Intrinsics.j(inflater, "inflater");
    }
}
