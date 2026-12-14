package okio;

import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.MediaPeriodQueue;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import j$.io.DesugarInputStream;
import j$.io.InputStreamRetargetInterface;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements h, g, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y f59210b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f59211f0;

    public static final class a implements Closeable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f f59212b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public boolean f59213f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private y f59214g0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public byte[] f59216i0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public long f59215h0 = -1;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f59217j0 = -1;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int f59218k0 = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!(this.f59212b != null)) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.f59212b = null;
            this.f59214g0 = null;
            this.f59215h0 = -1L;
            this.f59216i0 = null;
            this.f59217j0 = -1;
            this.f59218k0 = -1;
        }

        public final int d() {
            long j7 = this.f59215h0;
            f fVar = this.f59212b;
            Intrinsics.g(fVar);
            if (!(j7 != fVar.g0())) {
                throw new IllegalStateException("no more bytes".toString());
            }
            long j8 = this.f59215h0;
            return h(j8 == -1 ? 0L : j8 + ((long) (this.f59218k0 - this.f59217j0)));
        }

        public final long f(long j7) {
            f fVar = this.f59212b;
            if (fVar == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (!this.f59213f0) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
            long jG0 = fVar.g0();
            int i7 = 1;
            if (j7 <= jG0) {
                if (!(j7 >= 0)) {
                    throw new IllegalArgumentException(("newSize < 0: " + j7).toString());
                }
                long j8 = jG0 - j7;
                while (j8 > 0) {
                    y yVar = fVar.f59210b;
                    Intrinsics.g(yVar);
                    y yVar2 = yVar.f59267g;
                    Intrinsics.g(yVar2);
                    int i8 = yVar2.f59263c;
                    long j9 = i8 - yVar2.f59262b;
                    if (j9 > j8) {
                        yVar2.f59263c = i8 - ((int) j8);
                        break;
                    }
                    fVar.f59210b = yVar2.b();
                    z.b(yVar2);
                    j8 -= j9;
                }
                this.f59214g0 = null;
                this.f59215h0 = j7;
                this.f59216i0 = null;
                this.f59217j0 = -1;
                this.f59218k0 = -1;
            } else if (j7 > jG0) {
                long j10 = j7 - jG0;
                boolean z6 = true;
                while (j10 > 0) {
                    y yVarJ0 = fVar.j0(i7);
                    int iMin = (int) Math.min(j10, 8192 - yVarJ0.f59263c);
                    int i9 = yVarJ0.f59263c + iMin;
                    yVarJ0.f59263c = i9;
                    j10 -= (long) iMin;
                    if (z6) {
                        this.f59214g0 = yVarJ0;
                        this.f59215h0 = jG0;
                        this.f59216i0 = yVarJ0.f59261a;
                        this.f59217j0 = i9 - iMin;
                        this.f59218k0 = i9;
                        z6 = false;
                    }
                    i7 = 1;
                }
            }
            fVar.f0(j7);
            return jG0;
        }

        public final int h(long j7) {
            y yVarC;
            f fVar = this.f59212b;
            if (fVar == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (j7 < -1 || j7 > fVar.g0()) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
                String str = String.format("offset=%s > size=%s", Arrays.copyOf(new Object[]{Long.valueOf(j7), Long.valueOf(fVar.g0())}, 2));
                Intrinsics.i(str, "java.lang.String.format(format, *args)");
                throw new ArrayIndexOutOfBoundsException(str);
            }
            if (j7 == -1 || j7 == fVar.g0()) {
                this.f59214g0 = null;
                this.f59215h0 = j7;
                this.f59216i0 = null;
                this.f59217j0 = -1;
                this.f59218k0 = -1;
                return -1;
            }
            long jG0 = fVar.g0();
            y yVar = fVar.f59210b;
            y yVar2 = this.f59214g0;
            long j8 = 0;
            if (yVar2 != null) {
                long j9 = this.f59215h0;
                int i7 = this.f59217j0;
                Intrinsics.g(yVar2);
                long j10 = j9 - ((long) (i7 - yVar2.f59262b));
                if (j10 > j7) {
                    yVarC = yVar;
                    yVar = this.f59214g0;
                    jG0 = j10;
                } else {
                    yVarC = this.f59214g0;
                    j8 = j10;
                }
            } else {
                yVarC = yVar;
            }
            if (jG0 - j7 > j7 - j8) {
                while (true) {
                    Intrinsics.g(yVarC);
                    int i8 = yVarC.f59263c;
                    int i9 = yVarC.f59262b;
                    if (j7 < ((long) (i8 - i9)) + j8) {
                        break;
                    }
                    j8 += (long) (i8 - i9);
                    yVarC = yVarC.f59266f;
                }
            } else {
                while (jG0 > j7) {
                    Intrinsics.g(yVar);
                    yVar = yVar.f59267g;
                    Intrinsics.g(yVar);
                    jG0 -= (long) (yVar.f59263c - yVar.f59262b);
                }
                j8 = jG0;
                yVarC = yVar;
            }
            if (this.f59213f0) {
                Intrinsics.g(yVarC);
                if (yVarC.f59264d) {
                    y yVarF = yVarC.f();
                    if (fVar.f59210b == yVarC) {
                        fVar.f59210b = yVarF;
                    }
                    yVarC = yVarC.c(yVarF);
                    y yVar3 = yVarC.f59267g;
                    Intrinsics.g(yVar3);
                    yVar3.b();
                }
            }
            this.f59214g0 = yVarC;
            this.f59215h0 = j7;
            Intrinsics.g(yVarC);
            this.f59216i0 = yVarC.f59261a;
            int i10 = yVarC.f59262b + ((int) (j7 - j8));
            this.f59217j0 = i10;
            int i11 = yVarC.f59263c;
            this.f59218k0 = i11;
            return i11 - i10;
        }
    }

    public static final class c extends OutputStream {
        c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return f.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i7) {
            f.this.writeByte(i7);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i7, int i8) {
            Intrinsics.j(data, "data");
            f.this.write(data, i7, i8);
        }
    }

    public static /* synthetic */ a A(f fVar, a aVar, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            aVar = new a();
        }
        return fVar.z(aVar);
    }

    public int B() {
        return okio.c.c(readInt());
    }

    public short C() {
        return okio.c.d(readShort());
    }

    public String D(long j7, Charset charset) throws EOFException {
        Intrinsics.j(charset, "charset");
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (this.f59211f0 < j7) {
            throw new EOFException();
        }
        if (j7 == 0) {
            return "";
        }
        y yVar = this.f59210b;
        Intrinsics.g(yVar);
        int i7 = yVar.f59262b;
        if (((long) i7) + j7 > yVar.f59263c) {
            return new String(Y(j7), charset);
        }
        int i8 = (int) j7;
        String str = new String(yVar.f59261a, i7, i8, charset);
        int i9 = yVar.f59262b + i8;
        yVar.f59262b = i9;
        this.f59211f0 -= j7;
        if (i9 == yVar.f59263c) {
            this.f59210b = yVar.b();
            z.b(yVar);
        }
        return str;
    }

    @Override // okio.h, okio.g
    public f E() {
        return this;
    }

    @Override // okio.h, okio.g
    public f F() {
        return this;
    }

    public String G() {
        return D(this.f59211f0, Charsets.UTF_8);
    }

    @Override // okio.h
    public byte[] L() {
        return Y(g0());
    }

    @Override // okio.h
    public String M(Charset charset) {
        Intrinsics.j(charset, "charset");
        return D(this.f59211f0, charset);
    }

    @Override // okio.h
    public i N() {
        return o(g0());
    }

    public String O(long j7) throws EOFException {
        return D(j7, Charsets.UTF_8);
    }

    @Override // okio.h
    public long P(b0 sink) {
        Intrinsics.j(sink, "sink");
        long jG0 = g0();
        if (jG0 > 0) {
            sink.write(this, jG0);
        }
        return jG0;
    }

    @Override // okio.h
    public long Q() throws EOFException {
        int i7;
        if (g0() == 0) {
            throw new EOFException();
        }
        int i8 = 0;
        boolean z6 = false;
        long j7 = 0;
        do {
            y yVar = this.f59210b;
            Intrinsics.g(yVar);
            byte[] bArr = yVar.f59261a;
            int i9 = yVar.f59262b;
            int i10 = yVar.f59263c;
            while (i9 < i10) {
                byte b7 = bArr[i9];
                byte b8 = (byte) 48;
                if (b7 < b8 || b7 > ((byte) 57)) {
                    byte b9 = (byte) 97;
                    if ((b7 < b9 || b7 > ((byte) 102)) && (b7 < (b9 = (byte) 65) || b7 > ((byte) 70))) {
                        if (i8 != 0) {
                            z6 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + okio.c.e(b7));
                    }
                    i7 = (b7 - b9) + 10;
                } else {
                    i7 = b7 - b8;
                }
                if (((-1152921504606846976L) & j7) != 0) {
                    throw new NumberFormatException("Number too large: " + new f().J(j7).writeByte(b7).G());
                }
                j7 = (j7 << 4) | ((long) i7);
                i9++;
                i8++;
            }
            if (i9 == i10) {
                this.f59210b = yVar.b();
                z.b(yVar);
            } else {
                yVar.f59262b = i9;
            }
            if (z6) {
                break;
            }
        } while (this.f59210b != null);
        f0(g0() - ((long) i8));
        return j7;
    }

    @Override // okio.h
    public void S(f sink, long j7) throws EOFException {
        Intrinsics.j(sink, "sink");
        if (g0() >= j7) {
            sink.write(this, j7);
        } else {
            sink.write(this, g0());
            throw new EOFException();
        }
    }

    @Override // okio.h
    public String U(long j7) throws EOFException {
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j7).toString());
        }
        long j8 = j7 != Long.MAX_VALUE ? j7 + 1 : Long.MAX_VALUE;
        byte b7 = (byte) 10;
        long jT = t(b7, 0L, j8);
        if (jT != -1) {
            return a6.a.c(this, jT);
        }
        if (j8 < g0() && s(j8 - 1) == ((byte) 13) && s(j8) == b7) {
            return a6.a.c(this, j8);
        }
        f fVar = new f();
        p(fVar, 0L, Math.min(32, g0()));
        throw new EOFException("\\n not found: limit=" + Math.min(g0(), j7) + " content=" + fVar.N().B() + (char) 8230);
    }

    @Override // okio.g
    public long W(d0 source) {
        Intrinsics.j(source, "source");
        long j7 = 0;
        while (true) {
            long j8 = source.read(this, 8192);
            if (j8 == -1) {
                return j7;
            }
            j7 += j8;
        }
    }

    @Override // okio.h
    public String X() {
        return U(Long.MAX_VALUE);
    }

    @Override // okio.h
    public byte[] Y(long j7) throws EOFException {
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (g0() < j7) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j7];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.h
    public void Z(long j7) throws EOFException {
        if (this.f59211f0 < j7) {
            throw new EOFException();
        }
    }

    @Override // okio.h
    public boolean a0() {
        return this.f59211f0 == 0;
    }

    @Override // okio.h
    public long b(i bytes) {
        Intrinsics.j(bytes, "bytes");
        return u(bytes, 0L);
    }

    @Override // okio.h
    public long b0() throws EOFException {
        if (g0() == 0) {
            throw new EOFException();
        }
        int i7 = 0;
        boolean z6 = false;
        long j7 = -7;
        long j8 = 0;
        boolean z7 = false;
        do {
            y yVar = this.f59210b;
            Intrinsics.g(yVar);
            byte[] bArr = yVar.f59261a;
            int i8 = yVar.f59262b;
            int i9 = yVar.f59263c;
            while (i8 < i9) {
                byte b7 = bArr[i8];
                byte b8 = (byte) 48;
                if (b7 >= b8 && b7 <= ((byte) 57)) {
                    int i10 = b8 - b7;
                    if (j8 < -922337203685477580L || (j8 == -922337203685477580L && i10 < j7)) {
                        f fVarWriteByte = new f().I(j8).writeByte(b7);
                        if (!z6) {
                            fVarWriteByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + fVarWriteByte.G());
                    }
                    j8 = (j8 * 10) + ((long) i10);
                } else {
                    if (b7 != ((byte) 45) || i7 != 0) {
                        if (i7 != 0) {
                            z7 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + okio.c.e(b7));
                    }
                    j7--;
                    z6 = true;
                }
                i8++;
                i7++;
            }
            if (i8 == i9) {
                this.f59210b = yVar.b();
                z.b(yVar);
            } else {
                yVar.f59262b = i8;
            }
            if (z7) {
                break;
            }
        } while (this.f59210b != null);
        f0(g0() - ((long) i7));
        return z6 ? j8 : -j8;
    }

    @Override // okio.h
    public InputStream c0() {
        return new b();
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.h
    public int d0(t options) throws EOFException {
        Intrinsics.j(options, "options");
        int iE = a6.a.e(this, options, false, 2, null);
        if (iE == -1) {
            return -1;
        }
        skip(options.B()[iE].Q());
        return iE;
    }

    @Override // okio.h
    public long e(i targetBytes) {
        Intrinsics.j(targetBytes, "targetBytes");
        return v(targetBytes, 0L);
    }

    public int e0() throws EOFException {
        int i7;
        int i8;
        int i9;
        if (g0() == 0) {
            throw new EOFException();
        }
        byte bS = s(0L);
        if ((bS & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
            i7 = bS & Ascii.DEL;
            i9 = 0;
            i8 = 1;
        } else if ((bS & 224) == 192) {
            i7 = bS & 31;
            i8 = 2;
            i9 = 128;
        } else if ((bS & 240) == 224) {
            i7 = bS & 15;
            i8 = 3;
            i9 = 2048;
        } else {
            if ((bS & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i7 = bS & 7;
            i8 = 4;
            i9 = 65536;
        }
        long j7 = i8;
        if (g0() < j7) {
            throw new EOFException("size < " + i8 + ": " + g0() + " (to read code point prefixed 0x" + okio.c.e(bS) + ')');
        }
        for (int i10 = 1; i10 < i8; i10++) {
            long j8 = i10;
            byte bS2 = s(j8);
            if ((bS2 & 192) != 128) {
                skip(j8);
                return 65533;
            }
            i7 = (i7 << 6) | (bS2 & 63);
        }
        skip(j7);
        if (i7 > 1114111) {
            return 65533;
        }
        if ((55296 <= i7 && 57343 >= i7) || i7 < i9) {
            return 65533;
        }
        return i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (g0() == fVar.g0()) {
                if (g0() == 0) {
                    return true;
                }
                y yVar = this.f59210b;
                Intrinsics.g(yVar);
                y yVar2 = fVar.f59210b;
                Intrinsics.g(yVar2);
                int i7 = yVar.f59262b;
                int i8 = yVar2.f59262b;
                long j7 = 0;
                while (j7 < g0()) {
                    long jMin = Math.min(yVar.f59263c - i7, yVar2.f59263c - i8);
                    long j8 = 0;
                    while (j8 < jMin) {
                        int i9 = i7 + 1;
                        int i10 = i8 + 1;
                        if (yVar.f59261a[i7] == yVar2.f59261a[i8]) {
                            j8++;
                            i7 = i9;
                            i8 = i10;
                        }
                    }
                    if (i7 == yVar.f59263c) {
                        yVar = yVar.f59266f;
                        Intrinsics.g(yVar);
                        i7 = yVar.f59262b;
                    }
                    if (i8 == yVar2.f59263c) {
                        yVar2 = yVar2.f59266f;
                        Intrinsics.g(yVar2);
                        i8 = yVar2.f59262b;
                    }
                    j7 += jMin;
                }
                return true;
            }
        }
        return false;
    }

    public final void f0(long j7) {
        this.f59211f0 = j7;
    }

    @Override // okio.g, okio.b0, java.io.Flushable
    public void flush() {
    }

    @Override // okio.h
    public boolean g(long j7, i bytes) {
        Intrinsics.j(bytes, "bytes");
        return y(j7, bytes, 0, bytes.Q());
    }

    public final long g0() {
        return this.f59211f0;
    }

    public final i h0() {
        if (g0() <= ((long) Integer.MAX_VALUE)) {
            return i0((int) g0());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + g0()).toString());
    }

    public int hashCode() {
        y yVar = this.f59210b;
        if (yVar == null) {
            return 0;
        }
        int i7 = 1;
        do {
            int i8 = yVar.f59263c;
            for (int i9 = yVar.f59262b; i9 < i8; i9++) {
                i7 = (i7 * 31) + yVar.f59261a[i9];
            }
            yVar = yVar.f59266f;
            Intrinsics.g(yVar);
        } while (yVar != this.f59210b);
        return i7;
    }

    public final i i0(int i7) {
        if (i7 == 0) {
            return i.f59221h0;
        }
        okio.c.b(g0(), 0L, i7);
        y yVar = this.f59210b;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            Intrinsics.g(yVar);
            int i11 = yVar.f59263c;
            int i12 = yVar.f59262b;
            if (i11 == i12) {
                throw new AssertionError("s.limit == s.pos");
            }
            i9 += i11 - i12;
            i10++;
            yVar = yVar.f59266f;
        }
        byte[][] bArr = new byte[i10][];
        int[] iArr = new int[i10 * 2];
        y yVar2 = this.f59210b;
        int i13 = 0;
        while (i8 < i7) {
            Intrinsics.g(yVar2);
            bArr[i13] = yVar2.f59261a;
            i8 += yVar2.f59263c - yVar2.f59262b;
            iArr[i13] = Math.min(i8, i7);
            iArr[i13 + i10] = yVar2.f59262b;
            yVar2.f59264d = true;
            i13++;
            yVar2 = yVar2.f59266f;
        }
        return new a0(bArr, iArr);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final y j0(int i7) {
        if (!(i7 >= 1 && i7 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        y yVar = this.f59210b;
        if (yVar != null) {
            Intrinsics.g(yVar);
            y yVar2 = yVar.f59267g;
            Intrinsics.g(yVar2);
            return (yVar2.f59263c + i7 > 8192 || !yVar2.f59265e) ? yVar2.c(z.c()) : yVar2;
        }
        y yVarC = z.c();
        this.f59210b = yVarC;
        yVarC.f59267g = yVarC;
        yVarC.f59266f = yVarC;
        return yVarC;
    }

    public final void k() throws EOFException {
        skip(g0());
    }

    @Override // okio.g
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public f K(i byteString) {
        Intrinsics.j(byteString, "byteString");
        byteString.V(this, 0, byteString.Q());
        return this;
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public f clone() {
        return n();
    }

    public f l0(d0 source, long j7) throws EOFException {
        Intrinsics.j(source, "source");
        while (j7 > 0) {
            long j8 = source.read(this, j7);
            if (j8 == -1) {
                throw new EOFException();
            }
            j7 -= j8;
        }
        return this;
    }

    public final long m() {
        long jG0 = g0();
        if (jG0 == 0) {
            return 0L;
        }
        y yVar = this.f59210b;
        Intrinsics.g(yVar);
        y yVar2 = yVar.f59267g;
        Intrinsics.g(yVar2);
        int i7 = yVar2.f59263c;
        if (i7 < 8192 && yVar2.f59265e) {
            jG0 -= (long) (i7 - yVar2.f59262b);
        }
        return jG0;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public f write(byte[] source) {
        Intrinsics.j(source, "source");
        return write(source, 0, source.length);
    }

    public final f n() {
        f fVar = new f();
        if (g0() != 0) {
            y yVar = this.f59210b;
            Intrinsics.g(yVar);
            y yVarD = yVar.d();
            fVar.f59210b = yVarD;
            yVarD.f59267g = yVarD;
            yVarD.f59266f = yVarD;
            for (y yVar2 = yVar.f59266f; yVar2 != yVar; yVar2 = yVar2.f59266f) {
                y yVar3 = yVarD.f59267g;
                Intrinsics.g(yVar3);
                Intrinsics.g(yVar2);
                yVar3.c(yVar2.d());
            }
            fVar.f0(g0());
        }
        return fVar;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public f write(byte[] source, int i7, int i8) {
        Intrinsics.j(source, "source");
        long j7 = i8;
        okio.c.b(source.length, i7, j7);
        int i9 = i8 + i7;
        while (i7 < i9) {
            y yVarJ0 = j0(1);
            int iMin = Math.min(i9 - i7, 8192 - yVarJ0.f59263c);
            int i10 = i7 + iMin;
            ArraysKt___ArraysJvmKt.g(source, yVarJ0.f59261a, yVarJ0.f59263c, i7, i10);
            yVarJ0.f59263c += iMin;
            i7 = i10;
        }
        f0(g0() + j7);
        return this;
    }

    @Override // okio.h
    public i o(long j7) throws EOFException {
        if (!(j7 >= 0 && j7 <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + j7).toString());
        }
        if (g0() < j7) {
            throw new EOFException();
        }
        if (j7 < 4096) {
            return new i(Y(j7));
        }
        i iVarI0 = i0((int) j7);
        skip(j7);
        return iVarI0;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public f writeByte(int i7) {
        y yVarJ0 = j0(1);
        byte[] bArr = yVarJ0.f59261a;
        int i8 = yVarJ0.f59263c;
        yVarJ0.f59263c = i8 + 1;
        bArr[i8] = (byte) i7;
        f0(g0() + 1);
        return this;
    }

    public final f p(f out, long j7, long j8) {
        Intrinsics.j(out, "out");
        okio.c.b(g0(), j7, j8);
        if (j8 != 0) {
            out.f0(out.g0() + j8);
            y yVar = this.f59210b;
            while (true) {
                Intrinsics.g(yVar);
                int i7 = yVar.f59263c;
                int i8 = yVar.f59262b;
                if (j7 < i7 - i8) {
                    break;
                }
                j7 -= (long) (i7 - i8);
                yVar = yVar.f59266f;
            }
            while (j8 > 0) {
                Intrinsics.g(yVar);
                y yVarD = yVar.d();
                int i9 = yVarD.f59262b + ((int) j7);
                yVarD.f59262b = i9;
                yVarD.f59263c = Math.min(i9 + ((int) j8), yVarD.f59263c);
                y yVar2 = out.f59210b;
                if (yVar2 == null) {
                    yVarD.f59267g = yVarD;
                    yVarD.f59266f = yVarD;
                    out.f59210b = yVarD;
                } else {
                    Intrinsics.g(yVar2);
                    y yVar3 = yVar2.f59267g;
                    Intrinsics.g(yVar3);
                    yVar3.c(yVarD);
                }
                j8 -= (long) (yVarD.f59263c - yVarD.f59262b);
                yVar = yVar.f59266f;
                j7 = 0;
            }
        }
        return this;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public f I(long j7) {
        boolean z6;
        if (j7 == 0) {
            return writeByte(48);
        }
        int i7 = 1;
        if (j7 < 0) {
            j7 = -j7;
            if (j7 < 0) {
                return V("-9223372036854775808");
            }
            z6 = true;
        } else {
            z6 = false;
        }
        if (j7 < 100000000) {
            if (j7 < WorkRequest.MIN_BACKOFF_MILLIS) {
                if (j7 >= 100) {
                    i7 = j7 < 1000 ? 3 : 4;
                } else if (j7 >= 10) {
                    i7 = 2;
                }
            } else if (j7 < 1000000) {
                i7 = j7 < 100000 ? 5 : 6;
            } else {
                i7 = j7 < 10000000 ? 7 : 8;
            }
        } else if (j7 < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US) {
            if (j7 < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                i7 = j7 < C.NANOS_PER_SECOND ? 9 : 10;
            } else {
                i7 = j7 < 100000000000L ? 11 : 12;
            }
        } else if (j7 < 1000000000000000L) {
            if (j7 < 10000000000000L) {
                i7 = 13;
            } else {
                i7 = j7 < 100000000000000L ? 14 : 15;
            }
        } else if (j7 < 100000000000000000L) {
            i7 = j7 < 10000000000000000L ? 16 : 17;
        } else {
            i7 = j7 < 1000000000000000000L ? 18 : 19;
        }
        if (z6) {
            i7++;
        }
        y yVarJ0 = j0(i7);
        byte[] bArr = yVarJ0.f59261a;
        int i8 = yVarJ0.f59263c + i7;
        while (j7 != 0) {
            long j8 = 10;
            i8--;
            bArr[i8] = a6.a.a()[(int) (j7 % j8)];
            j7 /= j8;
        }
        if (z6) {
            bArr[i8 - 1] = (byte) 45;
        }
        yVarJ0.f59263c += i7;
        f0(g0() + ((long) i7));
        return this;
    }

    @Override // okio.h
    public h peek() {
        return q.d(new v(this));
    }

    @Override // okio.g
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public f R() {
        return this;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public f J(long j7) {
        if (j7 == 0) {
            return writeByte(48);
        }
        long j8 = (j7 >>> 1) | j7;
        long j9 = j8 | (j8 >>> 2);
        long j10 = j9 | (j9 >>> 4);
        long j11 = j10 | (j10 >>> 8);
        long j12 = j11 | (j11 >>> 16);
        long j13 = j12 | (j12 >>> 32);
        long j14 = j13 - ((j13 >>> 1) & 6148914691236517205L);
        long j15 = ((j14 >>> 2) & 3689348814741910323L) + (j14 & 3689348814741910323L);
        long j16 = ((j15 >>> 4) + j15) & 1085102592571150095L;
        long j17 = j16 + (j16 >>> 8);
        long j18 = j17 + (j17 >>> 16);
        int i7 = (int) ((((j18 & 63) + ((j18 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        y yVarJ0 = j0(i7);
        byte[] bArr = yVarJ0.f59261a;
        int i8 = yVarJ0.f59263c;
        for (int i9 = (i8 + i7) - 1; i9 >= i8; i9--) {
            bArr[i9] = a6.a.a()[(int) (15 & j7)];
            j7 >>>= 4;
        }
        yVarJ0.f59263c += i7;
        f0(g0() + ((long) i7));
        return this;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public f T() {
        return this;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public f writeInt(int i7) {
        y yVarJ0 = j0(4);
        byte[] bArr = yVarJ0.f59261a;
        int i8 = yVarJ0.f59263c;
        bArr[i8] = (byte) ((i7 >>> 24) & 255);
        bArr[i8 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i8 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 3] = (byte) (i7 & 255);
        yVarJ0.f59263c = i8 + 4;
        f0(g0() + 4);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.j(sink, "sink");
        y yVar = this.f59210b;
        if (yVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), yVar.f59263c - yVar.f59262b);
        sink.put(yVar.f59261a, yVar.f59262b, iMin);
        int i7 = yVar.f59262b + iMin;
        yVar.f59262b = i7;
        this.f59211f0 -= (long) iMin;
        if (i7 == yVar.f59263c) {
            this.f59210b = yVar.b();
            z.b(yVar);
        }
        return iMin;
    }

    @Override // okio.h
    public byte readByte() throws EOFException {
        if (g0() == 0) {
            throw new EOFException();
        }
        y yVar = this.f59210b;
        Intrinsics.g(yVar);
        int i7 = yVar.f59262b;
        int i8 = yVar.f59263c;
        int i9 = i7 + 1;
        byte b7 = yVar.f59261a[i7];
        f0(g0() - 1);
        if (i9 == i8) {
            this.f59210b = yVar.b();
            z.b(yVar);
        } else {
            yVar.f59262b = i9;
        }
        return b7;
    }

    @Override // okio.h
    public void readFully(byte[] sink) throws EOFException {
        Intrinsics.j(sink, "sink");
        int i7 = 0;
        while (i7 < sink.length) {
            int i8 = read(sink, i7, sink.length - i7);
            if (i8 == -1) {
                throw new EOFException();
            }
            i7 += i8;
        }
    }

    @Override // okio.h
    public int readInt() throws EOFException {
        if (g0() < 4) {
            throw new EOFException();
        }
        y yVar = this.f59210b;
        Intrinsics.g(yVar);
        int i7 = yVar.f59262b;
        int i8 = yVar.f59263c;
        if (i8 - i7 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = yVar.f59261a;
        int i9 = i7 + 3;
        int i10 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 2] & 255) << 8);
        int i11 = i7 + 4;
        int i12 = (bArr[i9] & 255) | i10;
        f0(g0() - 4);
        if (i11 == i8) {
            this.f59210b = yVar.b();
            z.b(yVar);
        } else {
            yVar.f59262b = i11;
        }
        return i12;
    }

    @Override // okio.h
    public long readLong() throws EOFException {
        if (g0() < 8) {
            throw new EOFException();
        }
        y yVar = this.f59210b;
        Intrinsics.g(yVar);
        int i7 = yVar.f59262b;
        int i8 = yVar.f59263c;
        if (i8 - i7 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = yVar.f59261a;
        int i9 = i7 + 7;
        long j7 = ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
        int i10 = i7 + 8;
        long j8 = j7 | (((long) bArr[i9]) & 255);
        f0(g0() - 8);
        if (i10 == i8) {
            this.f59210b = yVar.b();
            z.b(yVar);
        } else {
            yVar.f59262b = i10;
        }
        return j8;
    }

    @Override // okio.h
    public short readShort() throws EOFException {
        if (g0() < 2) {
            throw new EOFException();
        }
        y yVar = this.f59210b;
        Intrinsics.g(yVar);
        int i7 = yVar.f59262b;
        int i8 = yVar.f59263c;
        if (i8 - i7 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = yVar.f59261a;
        int i9 = i7 + 1;
        int i10 = (bArr[i7] & 255) << 8;
        int i11 = i7 + 2;
        int i12 = (bArr[i9] & 255) | i10;
        f0(g0() - 2);
        if (i11 == i8) {
            this.f59210b = yVar.b();
            z.b(yVar);
        } else {
            yVar.f59262b = i11;
        }
        return (short) i12;
    }

    @Override // okio.h
    public boolean request(long j7) {
        return this.f59211f0 >= j7;
    }

    public final byte s(long j7) {
        okio.c.b(g0(), j7, 1L);
        y yVar = this.f59210b;
        if (yVar == null) {
            Intrinsics.g(null);
            throw null;
        }
        if (g0() - j7 < j7) {
            long jG0 = g0();
            while (jG0 > j7) {
                yVar = yVar.f59267g;
                Intrinsics.g(yVar);
                jG0 -= (long) (yVar.f59263c - yVar.f59262b);
            }
            Intrinsics.g(yVar);
            return yVar.f59261a[(int) ((((long) yVar.f59262b) + j7) - jG0)];
        }
        long j8 = 0;
        while (true) {
            long j9 = ((long) (yVar.f59263c - yVar.f59262b)) + j8;
            if (j9 > j7) {
                Intrinsics.g(yVar);
                return yVar.f59261a[(int) ((((long) yVar.f59262b) + j7) - j8)];
            }
            yVar = yVar.f59266f;
            Intrinsics.g(yVar);
            j8 = j9;
        }
    }

    public f s0(long j7) {
        y yVarJ0 = j0(8);
        byte[] bArr = yVarJ0.f59261a;
        int i7 = yVarJ0.f59263c;
        bArr[i7] = (byte) ((j7 >>> 56) & 255);
        bArr[i7 + 1] = (byte) ((j7 >>> 48) & 255);
        bArr[i7 + 2] = (byte) ((j7 >>> 40) & 255);
        bArr[i7 + 3] = (byte) ((j7 >>> 32) & 255);
        bArr[i7 + 4] = (byte) ((j7 >>> 24) & 255);
        bArr[i7 + 5] = (byte) ((j7 >>> 16) & 255);
        bArr[i7 + 6] = (byte) ((j7 >>> 8) & 255);
        bArr[i7 + 7] = (byte) (j7 & 255);
        yVarJ0.f59263c = i7 + 8;
        f0(g0() + 8);
        return this;
    }

    @Override // okio.h
    public void skip(long j7) throws EOFException {
        while (j7 > 0) {
            y yVar = this.f59210b;
            if (yVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j7, yVar.f59263c - yVar.f59262b);
            long j8 = iMin;
            f0(g0() - j8);
            j7 -= j8;
            int i7 = yVar.f59262b + iMin;
            yVar.f59262b = i7;
            if (i7 == yVar.f59263c) {
                this.f59210b = yVar.b();
                z.b(yVar);
            }
        }
    }

    public long t(byte b7, long j7, long j8) {
        y yVar;
        int i7;
        long jG0 = 0;
        if (!(0 <= j7 && j8 >= j7)) {
            throw new IllegalArgumentException(("size=" + g0() + " fromIndex=" + j7 + " toIndex=" + j8).toString());
        }
        if (j8 > g0()) {
            j8 = g0();
        }
        if (j7 == j8 || (yVar = this.f59210b) == null) {
            return -1L;
        }
        if (g0() - j7 < j7) {
            jG0 = g0();
            while (jG0 > j7) {
                yVar = yVar.f59267g;
                Intrinsics.g(yVar);
                jG0 -= (long) (yVar.f59263c - yVar.f59262b);
            }
            while (jG0 < j8) {
                byte[] bArr = yVar.f59261a;
                int iMin = (int) Math.min(yVar.f59263c, (((long) yVar.f59262b) + j8) - jG0);
                i7 = (int) ((((long) yVar.f59262b) + j7) - jG0);
                while (i7 < iMin) {
                    if (bArr[i7] != b7) {
                        i7++;
                    }
                }
                jG0 += (long) (yVar.f59263c - yVar.f59262b);
                yVar = yVar.f59266f;
                Intrinsics.g(yVar);
                j7 = jG0;
            }
            return -1L;
        }
        while (true) {
            long j9 = ((long) (yVar.f59263c - yVar.f59262b)) + jG0;
            if (j9 > j7) {
                break;
            }
            yVar = yVar.f59266f;
            Intrinsics.g(yVar);
            jG0 = j9;
        }
        while (jG0 < j8) {
            byte[] bArr2 = yVar.f59261a;
            int iMin2 = (int) Math.min(yVar.f59263c, (((long) yVar.f59262b) + j8) - jG0);
            i7 = (int) ((((long) yVar.f59262b) + j7) - jG0);
            while (i7 < iMin2) {
                if (bArr2[i7] != b7) {
                    i7++;
                }
            }
            jG0 += (long) (yVar.f59263c - yVar.f59262b);
            yVar = yVar.f59266f;
            Intrinsics.g(yVar);
            j7 = jG0;
        }
        return -1L;
        return ((long) (i7 - yVar.f59262b)) + jG0;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public f writeShort(int i7) {
        y yVarJ0 = j0(2);
        byte[] bArr = yVarJ0.f59261a;
        int i8 = yVarJ0.f59263c;
        bArr[i8] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 1] = (byte) (i7 & 255);
        yVarJ0.f59263c = i8 + 2;
        f0(g0() + 2);
        return this;
    }

    @Override // okio.d0
    public e0 timeout() {
        return e0.NONE;
    }

    public String toString() {
        return h0().toString();
    }

    public long u(i bytes, long j7) {
        long j8 = j7;
        Intrinsics.j(bytes, "bytes");
        if (!(bytes.Q() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        long j9 = 0;
        if (!(j8 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j8).toString());
        }
        y yVar = this.f59210b;
        if (yVar != null) {
            if (g0() - j8 < j8) {
                long jG0 = g0();
                while (jG0 > j8) {
                    yVar = yVar.f59267g;
                    Intrinsics.g(yVar);
                    jG0 -= (long) (yVar.f59263c - yVar.f59262b);
                }
                byte[] bArrC = bytes.C();
                byte b7 = bArrC[0];
                int iQ = bytes.Q();
                long jG1 = (g0() - ((long) iQ)) + 1;
                while (jG0 < jG1) {
                    byte[] bArr = yVar.f59261a;
                    long j10 = jG0;
                    int iMin = (int) Math.min(yVar.f59263c, (((long) yVar.f59262b) + jG1) - jG0);
                    for (int i7 = (int) ((((long) yVar.f59262b) + j8) - j10); i7 < iMin; i7++) {
                        if (bArr[i7] == b7 && a6.a.b(yVar, i7 + 1, bArrC, 1, iQ)) {
                            return ((long) (i7 - yVar.f59262b)) + j10;
                        }
                    }
                    jG0 = j10 + ((long) (yVar.f59263c - yVar.f59262b));
                    yVar = yVar.f59266f;
                    Intrinsics.g(yVar);
                    j8 = jG0;
                }
            } else {
                while (true) {
                    long j11 = ((long) (yVar.f59263c - yVar.f59262b)) + j9;
                    if (j11 > j8) {
                        break;
                    }
                    yVar = yVar.f59266f;
                    Intrinsics.g(yVar);
                    j9 = j11;
                }
                byte[] bArrC2 = bytes.C();
                byte b8 = bArrC2[0];
                int iQ2 = bytes.Q();
                long jG2 = (g0() - ((long) iQ2)) + 1;
                while (j9 < jG2) {
                    byte[] bArr2 = yVar.f59261a;
                    long j12 = jG2;
                    int iMin2 = (int) Math.min(yVar.f59263c, (((long) yVar.f59262b) + jG2) - j9);
                    for (int i8 = (int) ((((long) yVar.f59262b) + j8) - j9); i8 < iMin2; i8++) {
                        if (bArr2[i8] == b8 && a6.a.b(yVar, i8 + 1, bArrC2, 1, iQ2)) {
                            return ((long) (i8 - yVar.f59262b)) + j9;
                        }
                    }
                    j9 += (long) (yVar.f59263c - yVar.f59262b);
                    yVar = yVar.f59266f;
                    Intrinsics.g(yVar);
                    j8 = j9;
                    jG2 = j12;
                }
            }
        }
        return -1L;
    }

    public f u0(String string, int i7, int i8, Charset charset) {
        Intrinsics.j(string, "string");
        Intrinsics.j(charset, "charset");
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i7).toString());
        }
        if (!(i8 >= i7)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i8 + " < " + i7).toString());
        }
        if (!(i8 <= string.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i8 + " > " + string.length()).toString());
        }
        if (Intrinsics.e(charset, Charsets.UTF_8)) {
            return H(string, i7, i8);
        }
        String strSubstring = string.substring(i7, i8);
        Intrinsics.i(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (strSubstring == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.i(bytes, "(this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    public long v(i targetBytes, long j7) {
        int i7;
        int i8;
        Intrinsics.j(targetBytes, "targetBytes");
        long jG0 = 0;
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j7).toString());
        }
        y yVar = this.f59210b;
        if (yVar == null) {
            return -1L;
        }
        if (g0() - j7 < j7) {
            jG0 = g0();
            while (jG0 > j7) {
                yVar = yVar.f59267g;
                Intrinsics.g(yVar);
                jG0 -= (long) (yVar.f59263c - yVar.f59262b);
            }
            if (targetBytes.Q() == 2) {
                byte bR = targetBytes.r(0);
                byte bR2 = targetBytes.r(1);
                while (jG0 < g0()) {
                    byte[] bArr = yVar.f59261a;
                    i7 = (int) ((((long) yVar.f59262b) + j7) - jG0);
                    int i9 = yVar.f59263c;
                    while (true) {
                        if (i7 >= i9) {
                            jG0 += (long) (yVar.f59263c - yVar.f59262b);
                            yVar = yVar.f59266f;
                            Intrinsics.g(yVar);
                            j7 = jG0;
                        } else {
                            byte b7 = bArr[i7];
                            if (b7 == bR || b7 == bR2) {
                                i8 = yVar.f59262b;
                            } else {
                                i7++;
                            }
                        }
                    }
                }
                return -1L;
            }
            byte[] bArrC = targetBytes.C();
            while (jG0 < g0()) {
                byte[] bArr2 = yVar.f59261a;
                i7 = (int) ((((long) yVar.f59262b) + j7) - jG0);
                int i10 = yVar.f59263c;
                while (true) {
                    if (i7 < i10) {
                        byte b8 = bArr2[i7];
                        int length = bArrC.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                i7++;
                            } else if (b8 == bArrC[i11]) {
                                i8 = yVar.f59262b;
                            } else {
                                i11++;
                            }
                        }
                    } else {
                        jG0 += (long) (yVar.f59263c - yVar.f59262b);
                        yVar = yVar.f59266f;
                        Intrinsics.g(yVar);
                        j7 = jG0;
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j8 = ((long) (yVar.f59263c - yVar.f59262b)) + jG0;
            if (j8 > j7) {
                break;
            }
            yVar = yVar.f59266f;
            Intrinsics.g(yVar);
            jG0 = j8;
        }
        if (targetBytes.Q() == 2) {
            byte bR3 = targetBytes.r(0);
            byte bR4 = targetBytes.r(1);
            while (jG0 < g0()) {
                byte[] bArr3 = yVar.f59261a;
                i7 = (int) ((((long) yVar.f59262b) + j7) - jG0);
                int i12 = yVar.f59263c;
                while (true) {
                    if (i7 >= i12) {
                        jG0 += (long) (yVar.f59263c - yVar.f59262b);
                        yVar = yVar.f59266f;
                        Intrinsics.g(yVar);
                        j7 = jG0;
                    } else {
                        byte b9 = bArr3[i7];
                        if (b9 == bR3 || b9 == bR4) {
                            i8 = yVar.f59262b;
                        } else {
                            i7++;
                        }
                    }
                }
            }
            return -1L;
        }
        byte[] bArrC2 = targetBytes.C();
        while (jG0 < g0()) {
            byte[] bArr4 = yVar.f59261a;
            i7 = (int) ((((long) yVar.f59262b) + j7) - jG0);
            int i13 = yVar.f59263c;
            while (true) {
                if (i7 < i13) {
                    byte b10 = bArr4[i7];
                    int length2 = bArrC2.length;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= length2) {
                            i7++;
                        } else if (b10 == bArrC2[i14]) {
                            i8 = yVar.f59262b;
                        } else {
                            i14++;
                        }
                    }
                } else {
                    jG0 += (long) (yVar.f59263c - yVar.f59262b);
                    yVar = yVar.f59266f;
                    Intrinsics.g(yVar);
                    j7 = jG0;
                }
            }
        }
        return -1L;
        return ((long) (i7 - i8)) + jG0;
    }

    public f v0(String string, Charset charset) {
        Intrinsics.j(string, "string");
        Intrinsics.j(charset, "charset");
        return u0(string, 0, string.length(), charset);
    }

    public final f w0(OutputStream out, long j7) throws IOException {
        Intrinsics.j(out, "out");
        okio.c.b(this.f59211f0, 0L, j7);
        y yVar = this.f59210b;
        while (j7 > 0) {
            Intrinsics.g(yVar);
            int iMin = (int) Math.min(j7, yVar.f59263c - yVar.f59262b);
            out.write(yVar.f59261a, yVar.f59262b, iMin);
            int i7 = yVar.f59262b + iMin;
            yVar.f59262b = i7;
            long j8 = iMin;
            this.f59211f0 -= j8;
            j7 -= j8;
            if (i7 == yVar.f59263c) {
                y yVarB = yVar.b();
                this.f59210b = yVarB;
                z.b(yVar);
                yVar = yVarB;
            }
        }
        return this;
    }

    public OutputStream x() {
        return new c();
    }

    @Override // okio.g
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public f V(String string) {
        Intrinsics.j(string, "string");
        return H(string, 0, string.length());
    }

    public boolean y(long j7, i bytes, int i7, int i8) {
        Intrinsics.j(bytes, "bytes");
        if (j7 < 0 || i7 < 0 || i8 < 0 || g0() - j7 < i8 || bytes.Q() - i7 < i8) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (s(((long) i9) + j7) != bytes.r(i7 + i9)) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.g
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public f H(String string, int i7, int i8) {
        Intrinsics.j(string, "string");
        if (!(i7 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i7).toString());
        }
        if (!(i8 >= i7)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i8 + " < " + i7).toString());
        }
        if (!(i8 <= string.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i8 + " > " + string.length()).toString());
        }
        while (i7 < i8) {
            char cCharAt = string.charAt(i7);
            if (cCharAt < 128) {
                y yVarJ0 = j0(1);
                byte[] bArr = yVarJ0.f59261a;
                int i9 = yVarJ0.f59263c - i7;
                int iMin = Math.min(i8, 8192 - i9);
                int i10 = i7 + 1;
                bArr[i7 + i9] = (byte) cCharAt;
                while (i10 < iMin) {
                    char cCharAt2 = string.charAt(i10);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i10 + i9] = (byte) cCharAt2;
                    i10++;
                }
                int i11 = yVarJ0.f59263c;
                int i12 = (i9 + i10) - i11;
                yVarJ0.f59263c = i11 + i12;
                f0(g0() + ((long) i12));
                i7 = i10;
            } else {
                if (cCharAt < 2048) {
                    y yVarJ1 = j0(2);
                    byte[] bArr2 = yVarJ1.f59261a;
                    int i13 = yVarJ1.f59263c;
                    bArr2[i13] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                    bArr2[i13 + 1] = (byte) ((cCharAt & '?') | 128);
                    yVarJ1.f59263c = i13 + 2;
                    f0(g0() + 2);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    y yVarJ2 = j0(3);
                    byte[] bArr3 = yVarJ2.f59261a;
                    int i14 = yVarJ2.f59263c;
                    bArr3[i14] = (byte) ((cCharAt >> '\f') | 224);
                    bArr3[i14 + 1] = (byte) ((63 & (cCharAt >> 6)) | 128);
                    bArr3[i14 + 2] = (byte) ((cCharAt & '?') | 128);
                    yVarJ2.f59263c = i14 + 3;
                    f0(g0() + 3);
                } else {
                    int i15 = i7 + 1;
                    char cCharAt3 = i15 < i8 ? string.charAt(i15) : (char) 0;
                    if (cCharAt > 56319 || 56320 > cCharAt3 || 57343 < cCharAt3) {
                        writeByte(63);
                        i7 = i15;
                    } else {
                        int i16 = (((cCharAt & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        y yVarJ3 = j0(4);
                        byte[] bArr4 = yVarJ3.f59261a;
                        int i17 = yVarJ3.f59263c;
                        bArr4[i17] = (byte) ((i16 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        bArr4[i17 + 1] = (byte) (((i16 >> 12) & 63) | 128);
                        bArr4[i17 + 2] = (byte) (((i16 >> 6) & 63) | 128);
                        bArr4[i17 + 3] = (byte) ((i16 & 63) | 128);
                        yVarJ3.f59263c = i17 + 4;
                        f0(g0() + 4);
                        i7 += 2;
                    }
                }
                i7++;
            }
        }
        return this;
    }

    public final a z(a unsafeCursor) {
        Intrinsics.j(unsafeCursor, "unsafeCursor");
        if (!(unsafeCursor.f59212b == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor.f59212b = this;
        unsafeCursor.f59213f0 = true;
        return unsafeCursor;
    }

    public f z0(int i7) {
        if (i7 < 128) {
            writeByte(i7);
        } else if (i7 < 2048) {
            y yVarJ0 = j0(2);
            byte[] bArr = yVarJ0.f59261a;
            int i8 = yVarJ0.f59263c;
            bArr[i8] = (byte) ((i7 >> 6) | PsExtractor.AUDIO_STREAM);
            bArr[i8 + 1] = (byte) ((i7 & 63) | 128);
            yVarJ0.f59263c = i8 + 2;
            f0(g0() + 2);
        } else if (55296 <= i7 && 57343 >= i7) {
            writeByte(63);
        } else if (i7 < 65536) {
            y yVarJ1 = j0(3);
            byte[] bArr2 = yVarJ1.f59261a;
            int i9 = yVarJ1.f59263c;
            bArr2[i9] = (byte) ((i7 >> 12) | 224);
            bArr2[i9 + 1] = (byte) (((i7 >> 6) & 63) | 128);
            bArr2[i9 + 2] = (byte) ((i7 & 63) | 128);
            yVarJ1.f59263c = i9 + 3;
            f0(g0() + 3);
        } else {
            if (i7 > 1114111) {
                throw new IllegalArgumentException("Unexpected code point: 0x" + okio.c.f(i7));
            }
            y yVarJ2 = j0(4);
            byte[] bArr3 = yVarJ2.f59261a;
            int i10 = yVarJ2.f59263c;
            bArr3[i10] = (byte) ((i7 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            bArr3[i10 + 1] = (byte) (((i7 >> 12) & 63) | 128);
            bArr3[i10 + 2] = (byte) (((i7 >> 6) & 63) | 128);
            bArr3[i10 + 3] = (byte) ((i7 & 63) | 128);
            yVarJ2.f59263c = i10 + 4;
            f0(g0() + 4);
        }
        return this;
    }

    public static final class b extends InputStream implements InputStreamRetargetInterface {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(f.this.g0(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (f.this.g0() > 0) {
                return f.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return f.this + ".inputStream()";
        }

        @Override // java.io.InputStream, j$.io.InputStreamRetargetInterface
        public /* synthetic */ long transferTo(OutputStream outputStream) {
            return DesugarInputStream.transferTo(this, outputStream);
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i7, int i8) {
            Intrinsics.j(sink, "sink");
            return f.this.read(sink, i7, i8);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.j(source, "source");
        int iRemaining = source.remaining();
        int i7 = iRemaining;
        while (i7 > 0) {
            y yVarJ0 = j0(1);
            int iMin = Math.min(i7, 8192 - yVarJ0.f59263c);
            source.get(yVarJ0.f59261a, yVarJ0.f59263c, iMin);
            i7 -= iMin;
            yVarJ0.f59263c += iMin;
        }
        this.f59211f0 += (long) iRemaining;
        return iRemaining;
    }

    public int read(byte[] sink, int i7, int i8) {
        Intrinsics.j(sink, "sink");
        okio.c.b(sink.length, i7, i8);
        y yVar = this.f59210b;
        if (yVar == null) {
            return -1;
        }
        int iMin = Math.min(i8, yVar.f59263c - yVar.f59262b);
        byte[] bArr = yVar.f59261a;
        int i9 = yVar.f59262b;
        ArraysKt___ArraysJvmKt.g(bArr, sink, i7, i9, i9 + iMin);
        yVar.f59262b += iMin;
        f0(g0() - ((long) iMin));
        if (yVar.f59262b != yVar.f59263c) {
            return iMin;
        }
        this.f59210b = yVar.b();
        z.b(yVar);
        return iMin;
    }

    @Override // okio.b0
    public void write(f source, long j7) {
        y yVar;
        Intrinsics.j(source, "source");
        if (source != this) {
            okio.c.b(source.g0(), 0L, j7);
            while (j7 > 0) {
                y yVar2 = source.f59210b;
                Intrinsics.g(yVar2);
                int i7 = yVar2.f59263c;
                y yVar3 = source.f59210b;
                Intrinsics.g(yVar3);
                if (j7 < i7 - yVar3.f59262b) {
                    y yVar4 = this.f59210b;
                    if (yVar4 != null) {
                        Intrinsics.g(yVar4);
                        yVar = yVar4.f59267g;
                    } else {
                        yVar = null;
                    }
                    if (yVar != null && yVar.f59265e) {
                        if ((((long) yVar.f59263c) + j7) - ((long) (yVar.f59264d ? 0 : yVar.f59262b)) <= 8192) {
                            y yVar5 = source.f59210b;
                            Intrinsics.g(yVar5);
                            yVar5.g(yVar, (int) j7);
                            source.f0(source.g0() - j7);
                            f0(g0() + j7);
                            return;
                        }
                    }
                    y yVar6 = source.f59210b;
                    Intrinsics.g(yVar6);
                    source.f59210b = yVar6.e((int) j7);
                }
                y yVar7 = source.f59210b;
                Intrinsics.g(yVar7);
                long j8 = yVar7.f59263c - yVar7.f59262b;
                source.f59210b = yVar7.b();
                y yVar8 = this.f59210b;
                if (yVar8 == null) {
                    this.f59210b = yVar7;
                    yVar7.f59267g = yVar7;
                    yVar7.f59266f = yVar7;
                } else {
                    Intrinsics.g(yVar8);
                    y yVar9 = yVar8.f59267g;
                    Intrinsics.g(yVar9);
                    yVar9.c(yVar7).a();
                }
                source.f0(source.g0() - j8);
                f0(g0() + j8);
                j7 -= j8;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // okio.d0
    public long read(f sink, long j7) {
        Intrinsics.j(sink, "sink");
        if (!(j7 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
        }
        if (g0() == 0) {
            return -1L;
        }
        if (j7 > g0()) {
            j7 = g0();
        }
        sink.write(this, j7);
        return j7;
    }
}
