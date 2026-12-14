package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class CodedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f51509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51510b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final OutputStream f51513e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51512d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51511c = 0;

    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.f51513e = outputStream;
        this.f51509a = bArr;
        this.f51510b = bArr.length;
    }

    public static int A(int i7, long j7) {
        return D(i7) + B(j7);
    }

    public static int B(long j7) {
        return w(H(j7));
    }

    public static int C(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return v(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e7) {
            throw new RuntimeException("UTF-8 not supported.", e7);
        }
    }

    public static int D(int i7) {
        return v(WireFormat.c(i7, 0));
    }

    public static int E(int i7) {
        return v(i7);
    }

    public static int F(long j7) {
        return w(j7);
    }

    public static int G(int i7) {
        return (i7 >> 31) ^ (i7 << 1);
    }

    public static long H(long j7) {
        return (j7 >> 63) ^ (j7 << 1);
    }

    public static CodedOutputStream J(OutputStream outputStream, int i7) {
        return new CodedOutputStream(outputStream, new byte[i7]);
    }

    private void K() throws IOException {
        OutputStream outputStream = this.f51513e;
        if (outputStream == null) {
            throw new OutOfSpaceException();
        }
        outputStream.write(this.f51509a, 0, this.f51511c);
        this.f51511c = 0;
    }

    public static int a(int i7, boolean z6) {
        return D(i7) + b(z6);
    }

    public static int b(boolean z6) {
        return 1;
    }

    public static int c(byte[] bArr) {
        return v(bArr.length) + bArr.length;
    }

    public static int d(int i7, ByteString byteString) {
        return D(i7) + e(byteString);
    }

    public static int e(ByteString byteString) {
        return v(byteString.size()) + byteString.size();
    }

    public static int f(int i7, double d7) {
        return D(i7) + g(d7);
    }

    public static int g(double d7) {
        return 8;
    }

    public static int h(int i7, int i8) {
        return D(i7) + i(i8);
    }

    public static int i(int i7) {
        return p(i7);
    }

    public static int j(int i7) {
        return 4;
    }

    public static int k(long j7) {
        return 8;
    }

    public static int l(int i7, float f7) {
        return D(i7) + m(f7);
    }

    public static int m(float f7) {
        return 4;
    }

    public static int n(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    public static int o(int i7, int i8) {
        return D(i7) + p(i8);
    }

    public static int p(int i7) {
        if (i7 >= 0) {
            return v(i7);
        }
        return 10;
    }

    public static int q(long j7) {
        return w(j7);
    }

    public static int r(LazyFieldLite lazyFieldLite) {
        int iB = lazyFieldLite.b();
        return v(iB) + iB;
    }

    public static int s(int i7, MessageLite messageLite) {
        return D(i7) + t(messageLite);
    }

    public static int t(MessageLite messageLite) {
        int serializedSize = messageLite.getSerializedSize();
        return v(serializedSize) + serializedSize;
    }

    static int u(int i7) {
        if (i7 > 4096) {
            return 4096;
        }
        return i7;
    }

    public static int v(int i7) {
        if ((i7 & (-128)) == 0) {
            return 1;
        }
        if ((i7 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i7) == 0) {
            return 3;
        }
        return (i7 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int w(long j7) {
        if (((-128) & j7) == 0) {
            return 1;
        }
        if (((-16384) & j7) == 0) {
            return 2;
        }
        if (((-2097152) & j7) == 0) {
            return 3;
        }
        if (((-268435456) & j7) == 0) {
            return 4;
        }
        if (((-34359738368L) & j7) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j7) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j7) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j7) == 0) {
            return 8;
        }
        return (j7 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int x(int i7) {
        return 4;
    }

    public static int y(long j7) {
        return 8;
    }

    public static int z(int i7) {
        return v(G(i7));
    }

    public void I() throws IOException {
        if (this.f51513e != null) {
            K();
        }
    }

    public void L(int i7, boolean z6) {
        w0(i7, 0);
        M(z6);
    }

    public void M(boolean z6) throws IOException {
        h0(z6 ? 1 : 0);
    }

    public void N(byte[] bArr) throws IOException {
        o0(bArr.length);
        k0(bArr);
    }

    public void O(int i7, ByteString byteString) {
        w0(i7, 2);
        P(byteString);
    }

    public void P(ByteString byteString) {
        o0(byteString.size());
        i0(byteString);
    }

    public void Q(int i7, double d7) {
        w0(i7, 1);
        R(d7);
    }

    public void R(double d7) throws IOException {
        n0(Double.doubleToRawLongBits(d7));
    }

    public void S(int i7, int i8) {
        w0(i7, 0);
        T(i8);
    }

    public void T(int i7) {
        b0(i7);
    }

    public void U(int i7) {
        m0(i7);
    }

    public void V(long j7) {
        n0(j7);
    }

    public void W(int i7, float f7) {
        w0(i7, 5);
        X(f7);
    }

    public void X(float f7) throws IOException {
        m0(Float.floatToRawIntBits(f7));
    }

    public void Y(int i7, MessageLite messageLite) {
        w0(i7, 3);
        Z(messageLite);
        w0(i7, 4);
    }

    public void Z(MessageLite messageLite) {
        messageLite.a(this);
    }

    public void a0(int i7, int i8) {
        w0(i7, 0);
        b0(i8);
    }

    public void b0(int i7) {
        if (i7 >= 0) {
            o0(i7);
        } else {
            p0(i7);
        }
    }

    public void c0(long j7) throws IOException {
        p0(j7);
    }

    public void d0(int i7, MessageLite messageLite) {
        w0(i7, 2);
        e0(messageLite);
    }

    public void e0(MessageLite messageLite) {
        o0(messageLite.getSerializedSize());
        messageLite.a(this);
    }

    public void f0(int i7, MessageLite messageLite) {
        w0(1, 3);
        x0(2, i7);
        d0(3, messageLite);
        w0(1, 4);
    }

    public void g0(byte b7) throws IOException {
        if (this.f51511c == this.f51510b) {
            K();
        }
        byte[] bArr = this.f51509a;
        int i7 = this.f51511c;
        this.f51511c = i7 + 1;
        bArr[i7] = b7;
        this.f51512d++;
    }

    public void h0(int i7) throws IOException {
        g0((byte) i7);
    }

    public void i0(ByteString byteString) {
        j0(byteString, 0, byteString.size());
    }

    public void j0(ByteString byteString, int i7, int i8) throws IOException {
        int i9 = this.f51510b;
        int i10 = this.f51511c;
        if (i9 - i10 >= i8) {
            byteString.i(this.f51509a, i7, i10, i8);
            this.f51511c += i8;
            this.f51512d += i8;
            return;
        }
        int i11 = i9 - i10;
        byteString.i(this.f51509a, i7, i10, i11);
        int i12 = i7 + i11;
        int i13 = i8 - i11;
        this.f51511c = this.f51510b;
        this.f51512d += i11;
        K();
        if (i13 <= this.f51510b) {
            byteString.i(this.f51509a, i12, 0, i13);
            this.f51511c = i13;
        } else {
            byteString.O(this.f51513e, i12, i13);
        }
        this.f51512d += i13;
    }

    public void k0(byte[] bArr) throws IOException {
        l0(bArr, 0, bArr.length);
    }

    public void l0(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = this.f51510b;
        int i10 = this.f51511c;
        if (i9 - i10 >= i8) {
            System.arraycopy(bArr, i7, this.f51509a, i10, i8);
            this.f51511c += i8;
            this.f51512d += i8;
            return;
        }
        int i11 = i9 - i10;
        System.arraycopy(bArr, i7, this.f51509a, i10, i11);
        int i12 = i7 + i11;
        int i13 = i8 - i11;
        this.f51511c = this.f51510b;
        this.f51512d += i11;
        K();
        if (i13 <= this.f51510b) {
            System.arraycopy(bArr, i12, this.f51509a, 0, i13);
            this.f51511c = i13;
        } else {
            this.f51513e.write(bArr, i12, i13);
        }
        this.f51512d += i13;
    }

    public void m0(int i7) throws IOException {
        h0(i7 & 255);
        h0((i7 >> 8) & 255);
        h0((i7 >> 16) & 255);
        h0((i7 >> 24) & 255);
    }

    public void n0(long j7) throws IOException {
        h0(((int) j7) & 255);
        h0(((int) (j7 >> 8)) & 255);
        h0(((int) (j7 >> 16)) & 255);
        h0(((int) (j7 >> 24)) & 255);
        h0(((int) (j7 >> 32)) & 255);
        h0(((int) (j7 >> 40)) & 255);
        h0(((int) (j7 >> 48)) & 255);
        h0(((int) (j7 >> 56)) & 255);
    }

    public void o0(int i7) {
        while ((i7 & (-128)) != 0) {
            h0((i7 & 127) | 128);
            i7 >>>= 7;
        }
        h0(i7);
    }

    public void p0(long j7) throws IOException {
        while (((-128) & j7) != 0) {
            h0((((int) j7) & 127) | 128);
            j7 >>>= 7;
        }
        h0((int) j7);
    }

    public void q0(int i7) throws IOException {
        m0(i7);
    }

    public void r0(long j7) throws IOException {
        n0(j7);
    }

    public void s0(int i7) {
        o0(G(i7));
    }

    public void t0(int i7, long j7) {
        w0(i7, 0);
        u0(j7);
    }

    public void u0(long j7) throws IOException {
        p0(H(j7));
    }

    public void v0(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        o0(bytes.length);
        k0(bytes);
    }

    public void w0(int i7, int i8) {
        o0(WireFormat.c(i7, i8));
    }

    public void x0(int i7, int i8) {
        w0(i7, 0);
        y0(i8);
    }

    public void y0(int i7) {
        o0(i7);
    }

    public void z0(long j7) {
        p0(j7);
    }
}
