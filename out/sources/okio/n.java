package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f59230b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final x f59231f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Inflater f59232g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final o f59233h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final CRC32 f59234i0;

    public n(d0 source) {
        Intrinsics.j(source, "source");
        x xVar = new x(source);
        this.f59231f0 = xVar;
        Inflater inflater = new Inflater(true);
        this.f59232g0 = inflater;
        this.f59233h0 = new o((h) xVar, inflater);
        this.f59234i0 = new CRC32();
    }

    private final void a(String str, int i7, int i8) throws IOException {
        if (i8 == i7) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i8), Integer.valueOf(i7)}, 3));
        Intrinsics.i(str2, "java.lang.String.format(this, *args)");
        throw new IOException(str2);
    }

    private final void d() throws IOException {
        this.f59231f0.Z(10L);
        byte bS = this.f59231f0.f59256b.s(3L);
        boolean z6 = ((bS >> 1) & 1) == 1;
        if (z6) {
            l(this.f59231f0.f59256b, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f59231f0.readShort());
        this.f59231f0.skip(8L);
        if (((bS >> 2) & 1) == 1) {
            this.f59231f0.Z(2L);
            if (z6) {
                l(this.f59231f0.f59256b, 0L, 2L);
            }
            long jC = this.f59231f0.f59256b.C();
            this.f59231f0.Z(jC);
            if (z6) {
                l(this.f59231f0.f59256b, 0L, jC);
            }
            this.f59231f0.skip(jC);
        }
        if (((bS >> 3) & 1) == 1) {
            long jA = this.f59231f0.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z6) {
                l(this.f59231f0.f59256b, 0L, jA + 1);
            }
            this.f59231f0.skip(jA + 1);
        }
        if (((bS >> 4) & 1) == 1) {
            long jA2 = this.f59231f0.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z6) {
                l(this.f59231f0.f59256b, 0L, jA2 + 1);
            }
            this.f59231f0.skip(jA2 + 1);
        }
        if (z6) {
            a("FHCRC", this.f59231f0.l(), (short) this.f59234i0.getValue());
            this.f59234i0.reset();
        }
    }

    private final void k() throws IOException {
        a("CRC", this.f59231f0.k(), (int) this.f59234i0.getValue());
        a("ISIZE", this.f59231f0.k(), (int) this.f59232g0.getBytesWritten());
    }

    private final void l(f fVar, long j7, long j8) {
        y yVar = fVar.f59210b;
        Intrinsics.g(yVar);
        while (true) {
            int i7 = yVar.f59263c;
            int i8 = yVar.f59262b;
            if (j7 < i7 - i8) {
                break;
            }
            j7 -= (long) (i7 - i8);
            yVar = yVar.f59266f;
            Intrinsics.g(yVar);
        }
        while (j8 > 0) {
            int i9 = (int) (((long) yVar.f59262b) + j7);
            int iMin = (int) Math.min(yVar.f59263c - i9, j8);
            this.f59234i0.update(yVar.f59261a, i9, iMin);
            j8 -= (long) iMin;
            yVar = yVar.f59266f;
            Intrinsics.g(yVar);
            j7 = 0;
        }
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f59233h0.close();
    }

    @Override // okio.d0
    public long read(f sink, long j7) throws IOException {
        Intrinsics.j(sink, "sink");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (j7 == 0) {
            return 0L;
        }
        if (this.f59230b == 0) {
            d();
            this.f59230b = (byte) 1;
        }
        if (this.f59230b == 1) {
            long jG0 = sink.g0();
            long j8 = this.f59233h0.read(sink, j7);
            if (j8 != -1) {
                l(sink, jG0, j8);
                return j8;
            }
            this.f59230b = (byte) 2;
        }
        if (this.f59230b == 2) {
            k();
            this.f59230b = (byte) 3;
            if (!this.f59231f0.a0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f59231f0.timeout();
    }
}
