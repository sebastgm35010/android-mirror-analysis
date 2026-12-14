package okio;

import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f59256b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f59257f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final d0 f59258g0;

    public x(d0 source) {
        Intrinsics.j(source, "source");
        this.f59258g0 = source;
        this.f59256b = new f();
    }

    @Override // okio.h, okio.g
    public f E() {
        return this.f59256b;
    }

    @Override // okio.h, okio.g
    public f F() {
        return this.f59256b;
    }

    @Override // okio.h
    public byte[] L() {
        this.f59256b.W(this.f59258g0);
        return this.f59256b.L();
    }

    @Override // okio.h
    public String M(Charset charset) {
        Intrinsics.j(charset, "charset");
        this.f59256b.W(this.f59258g0);
        return this.f59256b.M(charset);
    }

    @Override // okio.h
    public i N() {
        this.f59256b.W(this.f59258g0);
        return this.f59256b.N();
    }

    @Override // okio.h
    public long P(b0 sink) {
        Intrinsics.j(sink, "sink");
        long j7 = 0;
        while (this.f59258g0.read(this.f59256b, 8192) != -1) {
            long jM = this.f59256b.m();
            if (jM > 0) {
                j7 += jM;
                sink.write(this.f59256b, jM);
            }
        }
        if (this.f59256b.g0() <= 0) {
            return j7;
        }
        long jG0 = j7 + this.f59256b.g0();
        f fVar = this.f59256b;
        sink.write(fVar, fVar.g0());
        return jG0;
    }

    @Override // okio.h
    public long Q() throws EOFException {
        Z(1L);
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            if (!request(i8)) {
                break;
            }
            byte bS = this.f59256b.s(i7);
            if ((bS < ((byte) 48) || bS > ((byte) 57)) && ((bS < ((byte) 97) || bS > ((byte) 102)) && (bS < ((byte) 65) || bS > ((byte) 70)))) {
                if (i7 != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bS, kotlin.text.a.a(kotlin.text.a.a(16)));
                Intrinsics.i(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            i7 = i8;
        }
        return this.f59256b.Q();
    }

    @Override // okio.h
    public void S(f sink, long j7) throws EOFException {
        Intrinsics.j(sink, "sink");
        try {
            Z(j7);
            this.f59256b.S(sink, j7);
        } catch (EOFException e7) {
            sink.W(this.f59256b);
            throw e7;
        }
    }

    @Override // okio.h
    public String U(long j7) throws EOFException {
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j7).toString());
        }
        long j8 = j7 == Long.MAX_VALUE ? Long.MAX_VALUE : j7 + 1;
        byte b7 = (byte) 10;
        long jC = c(b7, 0L, j8);
        if (jC != -1) {
            return a6.a.c(this.f59256b, jC);
        }
        if (j8 < Long.MAX_VALUE && request(j8) && this.f59256b.s(j8 - 1) == ((byte) 13) && request(1 + j8) && this.f59256b.s(j8) == b7) {
            return a6.a.c(this.f59256b, j8);
        }
        f fVar = new f();
        f fVar2 = this.f59256b;
        fVar2.p(fVar, 0L, Math.min(32, fVar2.g0()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f59256b.g0(), j7) + " content=" + fVar.N().B() + "…");
    }

    @Override // okio.h
    public String X() {
        return U(Long.MAX_VALUE);
    }

    @Override // okio.h
    public byte[] Y(long j7) throws EOFException {
        Z(j7);
        return this.f59256b.Y(j7);
    }

    @Override // okio.h
    public void Z(long j7) throws EOFException {
        if (!request(j7)) {
            throw new EOFException();
        }
    }

    public long a(byte b7) {
        return c(b7, 0L, Long.MAX_VALUE);
    }

    @Override // okio.h
    public boolean a0() {
        if (!this.f59257f0) {
            return this.f59256b.a0() && this.f59258g0.read(this.f59256b, (long) 8192) == -1;
        }
        throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
    }

    @Override // okio.h
    public long b(i bytes) {
        Intrinsics.j(bytes, "bytes");
        return d(bytes, 0L);
    }

    @Override // okio.h
    public long b0() throws EOFException {
        Z(1L);
        long j7 = 0;
        while (true) {
            long j8 = j7 + 1;
            if (!request(j8)) {
                break;
            }
            byte bS = this.f59256b.s(j7);
            if ((bS < ((byte) 48) || bS > ((byte) 57)) && !(j7 == 0 && bS == ((byte) 45))) {
                if (j7 != 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Expected leading [0-9] or '-' character but was 0x");
                String string = Integer.toString(bS, kotlin.text.a.a(kotlin.text.a.a(16)));
                Intrinsics.i(string, "java.lang.Integer.toStri…(this, checkRadix(radix))");
                sb.append(string);
                throw new NumberFormatException(sb.toString());
            }
            j7 = j8;
        }
        return this.f59256b.b0();
    }

    public long c(byte b7, long j7, long j8) {
        if (!(!this.f59257f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        if (!(0 <= j7 && j8 >= j7)) {
            throw new IllegalArgumentException(("fromIndex=" + j7 + " toIndex=" + j8).toString());
        }
        while (j7 < j8) {
            long jT = this.f59256b.t(b7, j7, j8);
            if (jT != -1) {
                return jT;
            }
            long jG0 = this.f59256b.g0();
            if (jG0 >= j8 || this.f59258g0.read(this.f59256b, 8192) == -1) {
                return -1L;
            }
            j7 = Math.max(j7, jG0);
        }
        return -1L;
    }

    @Override // okio.h
    public InputStream c0() {
        return new a();
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.f59257f0) {
            return;
        }
        this.f59257f0 = true;
        this.f59258g0.close();
        this.f59256b.k();
    }

    public long d(i bytes, long j7) {
        Intrinsics.j(bytes, "bytes");
        if (!(!this.f59257f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        while (true) {
            long jU = this.f59256b.u(bytes, j7);
            if (jU != -1) {
                return jU;
            }
            long jG0 = this.f59256b.g0();
            if (this.f59258g0.read(this.f59256b, 8192) == -1) {
                return -1L;
            }
            j7 = Math.max(j7, (jG0 - ((long) bytes.Q())) + 1);
        }
    }

    @Override // okio.h
    public int d0(t options) throws EOFException {
        Intrinsics.j(options, "options");
        if (!(!this.f59257f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        do {
            int iD = a6.a.d(this.f59256b, options, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                this.f59256b.skip(options.B()[iD].Q());
                return iD;
            }
        } while (this.f59258g0.read(this.f59256b, 8192) != -1);
        return -1;
    }

    @Override // okio.h
    public long e(i targetBytes) {
        Intrinsics.j(targetBytes, "targetBytes");
        return f(targetBytes, 0L);
    }

    public long f(i targetBytes, long j7) {
        Intrinsics.j(targetBytes, "targetBytes");
        if (!(!this.f59257f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        while (true) {
            long jV = this.f59256b.v(targetBytes, j7);
            if (jV != -1) {
                return jV;
            }
            long jG0 = this.f59256b.g0();
            if (this.f59258g0.read(this.f59256b, 8192) == -1) {
                return -1L;
            }
            j7 = Math.max(j7, jG0);
        }
    }

    @Override // okio.h
    public boolean g(long j7, i bytes) {
        Intrinsics.j(bytes, "bytes");
        return h(j7, bytes, 0, bytes.Q());
    }

    public boolean h(long j7, i bytes, int i7, int i8) {
        Intrinsics.j(bytes, "bytes");
        if (!(!this.f59257f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        if (j7 >= 0 && i7 >= 0 && i8 >= 0 && bytes.Q() - i7 >= i8) {
            for (int i9 = 0; i9 < i8; i9++) {
                long j8 = ((long) i9) + j7;
                if (request(1 + j8) && this.f59256b.s(j8) == bytes.r(i7 + i9)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f59257f0;
    }

    public int k() throws EOFException {
        Z(4L);
        return this.f59256b.B();
    }

    public short l() throws EOFException {
        Z(2L);
        return this.f59256b.C();
    }

    @Override // okio.h
    public i o(long j7) throws EOFException {
        Z(j7);
        return this.f59256b.o(j7);
    }

    @Override // okio.h
    public h peek() {
        return q.d(new v(this));
    }

    @Override // okio.d0
    public long read(f sink, long j7) {
        Intrinsics.j(sink, "sink");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (!(!this.f59257f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        if (this.f59256b.g0() == 0 && this.f59258g0.read(this.f59256b, 8192) == -1) {
            return -1L;
        }
        return this.f59256b.read(sink, Math.min(j7, this.f59256b.g0()));
    }

    @Override // okio.h
    public byte readByte() throws EOFException {
        Z(1L);
        return this.f59256b.readByte();
    }

    @Override // okio.h
    public void readFully(byte[] sink) throws EOFException {
        Intrinsics.j(sink, "sink");
        try {
            Z(sink.length);
            this.f59256b.readFully(sink);
        } catch (EOFException e7) {
            int i7 = 0;
            while (this.f59256b.g0() > 0) {
                f fVar = this.f59256b;
                int i8 = fVar.read(sink, i7, (int) fVar.g0());
                if (i8 == -1) {
                    throw new AssertionError();
                }
                i7 += i8;
            }
            throw e7;
        }
    }

    @Override // okio.h
    public int readInt() throws EOFException {
        Z(4L);
        return this.f59256b.readInt();
    }

    @Override // okio.h
    public long readLong() throws EOFException {
        Z(8L);
        return this.f59256b.readLong();
    }

    @Override // okio.h
    public short readShort() throws EOFException {
        Z(2L);
        return this.f59256b.readShort();
    }

    @Override // okio.h
    public boolean request(long j7) {
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (!(!this.f59257f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        while (this.f59256b.g0() < j7) {
            if (this.f59258g0.read(this.f59256b, 8192) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.h
    public void skip(long j7) throws EOFException {
        if (!(!this.f59257f0)) {
            throw new IllegalStateException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE.toString());
        }
        while (j7 > 0) {
            if (this.f59256b.g0() == 0 && this.f59258g0.read(this.f59256b, 8192) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j7, this.f59256b.g0());
            this.f59256b.skip(jMin);
            j7 -= jMin;
        }
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f59258g0.timeout();
    }

    public String toString() {
        return "buffer(" + this.f59258g0 + ')';
    }

    public static final class a extends InputStream implements InputStreamRetargetInterface {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            x xVar = x.this;
            if (xVar.f59257f0) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            return (int) Math.min(xVar.f59256b.g0(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            x.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            x xVar = x.this;
            if (xVar.f59257f0) {
                throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            }
            if (xVar.f59256b.g0() == 0) {
                x xVar2 = x.this;
                if (xVar2.f59258g0.read(xVar2.f59256b, 8192) == -1) {
                    return -1;
                }
            }
            return x.this.f59256b.readByte() & 255;
        }

        public String toString() {
            return x.this + ".inputStream()";
        }

        @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
        public /* synthetic */ long transferTo(OutputStream outputStream) {
            return DesugarInputStream.transferTo(this, outputStream);
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i7, int i8) throws IOException {
            Intrinsics.j(data, "data");
            if (!x.this.f59257f0) {
                c.b(data.length, i7, i8);
                if (x.this.f59256b.g0() == 0) {
                    x xVar = x.this;
                    if (xVar.f59258g0.read(xVar.f59256b, 8192) == -1) {
                        return -1;
                    }
                }
                return x.this.f59256b.read(data, i7, i8);
            }
            throw new IOException(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.j(sink, "sink");
        if (this.f59256b.g0() == 0 && this.f59258g0.read(this.f59256b, 8192) == -1) {
            return -1;
        }
        return this.f59256b.read(sink);
    }
}
