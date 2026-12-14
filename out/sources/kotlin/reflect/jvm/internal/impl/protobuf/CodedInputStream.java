package kotlin.reflect.jvm.internal.impl.protobuf;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class CodedInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f51496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f51497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f51498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f51499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f51500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InputStream f51501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f51503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f51504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f51505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f51506k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f51507l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f51508m;

    private CodedInputStream(InputStream inputStream) {
        this.f51503h = false;
        this.f51505j = Integer.MAX_VALUE;
        this.f51507l = 64;
        this.f51508m = 67108864;
        this.f51496a = new byte[4096];
        this.f51498c = 0;
        this.f51500e = 0;
        this.f51504i = 0;
        this.f51501f = inputStream;
        this.f51497b = false;
    }

    public static int B(int i7, InputStream inputStream) throws IOException {
        if ((i7 & 128) == 0) {
            return i7;
        }
        int i8 = i7 & 127;
        int i9 = 7;
        while (i9 < 32) {
            int i10 = inputStream.read();
            if (i10 == -1) {
                throw InvalidProtocolBufferException.p();
            }
            i8 |= (i10 & 127) << i9;
            if ((i10 & 128) == 0) {
                return i8;
            }
            i9 += 7;
        }
        while (i9 < 64) {
            int i11 = inputStream.read();
            if (i11 == -1) {
                throw InvalidProtocolBufferException.p();
            }
            if ((i11 & 128) == 0) {
                return i8;
            }
            i9 += 7;
        }
        throw InvalidProtocolBufferException.k();
    }

    private void N() {
        int i7 = this.f51498c + this.f51499d;
        this.f51498c = i7;
        int i8 = this.f51504i + i7;
        int i9 = this.f51505j;
        if (i8 <= i9) {
            this.f51499d = 0;
            return;
        }
        int i10 = i8 - i9;
        this.f51499d = i10;
        this.f51498c = i7 - i10;
    }

    private void O(int i7) throws InvalidProtocolBufferException {
        if (!T(i7)) {
            throw InvalidProtocolBufferException.p();
        }
    }

    private void S(int i7) throws InvalidProtocolBufferException {
        if (i7 < 0) {
            throw InvalidProtocolBufferException.l();
        }
        int i8 = this.f51504i;
        int i9 = this.f51500e;
        int i10 = i8 + i9 + i7;
        int i11 = this.f51505j;
        if (i10 > i11) {
            R((i11 - i8) - i9);
            throw InvalidProtocolBufferException.p();
        }
        int i12 = this.f51498c;
        int i13 = i12 - i9;
        this.f51500e = i12;
        O(1);
        while (true) {
            int i14 = i7 - i13;
            int i15 = this.f51498c;
            if (i14 <= i15) {
                this.f51500e = i14;
                return;
            } else {
                i13 += i15;
                this.f51500e = i15;
                O(1);
            }
        }
    }

    private boolean T(int i7) throws IOException {
        int i8 = this.f51500e;
        int i9 = i8 + i7;
        int i10 = this.f51498c;
        if (i9 <= i10) {
            StringBuilder sb = new StringBuilder(77);
            sb.append("refillBuffer() called when ");
            sb.append(i7);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        if (this.f51504i + i8 + i7 <= this.f51505j && this.f51501f != null) {
            if (i8 > 0) {
                if (i10 > i8) {
                    byte[] bArr = this.f51496a;
                    System.arraycopy(bArr, i8, bArr, 0, i10 - i8);
                }
                this.f51504i += i8;
                this.f51498c -= i8;
                this.f51500e = 0;
            }
            InputStream inputStream = this.f51501f;
            byte[] bArr2 = this.f51496a;
            int i11 = this.f51498c;
            int i12 = inputStream.read(bArr2, i11, bArr2.length - i11);
            if (i12 == 0 || i12 < -1 || i12 > this.f51496a.length) {
                StringBuilder sb2 = new StringBuilder(102);
                sb2.append("InputStream#read(byte[]) returned invalid result: ");
                sb2.append(i12);
                sb2.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb2.toString());
            }
            if (i12 > 0) {
                this.f51498c += i12;
                if ((this.f51504i + i7) - this.f51508m > 0) {
                    throw InvalidProtocolBufferException.o();
                }
                N();
                if (this.f51498c >= i7) {
                    return true;
                }
                return T(i7);
            }
        }
        return false;
    }

    public static int b(int i7) {
        return (-(i7 & 1)) ^ (i7 >>> 1);
    }

    public static long c(long j7) {
        return (-(j7 & 1)) ^ (j7 >>> 1);
    }

    private void d(int i7) throws InvalidProtocolBufferException {
        if (this.f51498c - this.f51500e < i7) {
            O(i7);
        }
    }

    public static CodedInputStream g(InputStream inputStream) {
        return new CodedInputStream(inputStream);
    }

    static CodedInputStream h(b bVar) {
        CodedInputStream codedInputStream = new CodedInputStream(bVar);
        try {
            codedInputStream.j(bVar.size());
            return codedInputStream;
        } catch (InvalidProtocolBufferException e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    private byte[] x(int i7) throws InvalidProtocolBufferException {
        if (i7 <= 0) {
            if (i7 == 0) {
                return Internal.f51544a;
            }
            throw InvalidProtocolBufferException.l();
        }
        int i8 = this.f51504i;
        int i9 = this.f51500e;
        int i10 = i8 + i9 + i7;
        int i11 = this.f51505j;
        if (i10 > i11) {
            R((i11 - i8) - i9);
            throw InvalidProtocolBufferException.p();
        }
        if (i7 < 4096) {
            byte[] bArr = new byte[i7];
            int i12 = this.f51498c - i9;
            System.arraycopy(this.f51496a, i9, bArr, 0, i12);
            this.f51500e = this.f51498c;
            int i13 = i7 - i12;
            d(i13);
            System.arraycopy(this.f51496a, 0, bArr, i12, i13);
            this.f51500e = i13;
            return bArr;
        }
        int i14 = this.f51498c;
        this.f51504i = i8 + i14;
        this.f51500e = 0;
        this.f51498c = 0;
        int length = i14 - i9;
        int i15 = i7 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i15 > 0) {
            int iMin = Math.min(i15, 4096);
            byte[] bArr2 = new byte[iMin];
            int i16 = 0;
            while (i16 < iMin) {
                InputStream inputStream = this.f51501f;
                int i17 = inputStream == null ? -1 : inputStream.read(bArr2, i16, iMin - i16);
                if (i17 == -1) {
                    throw InvalidProtocolBufferException.p();
                }
                this.f51504i += i17;
                i16 += i17;
            }
            i15 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i7];
        System.arraycopy(this.f51496a, i9, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    public int A() {
        int i7;
        int i8 = this.f51500e;
        int i9 = this.f51498c;
        if (i9 != i8) {
            byte[] bArr = this.f51496a;
            int i10 = i8 + 1;
            byte b7 = bArr[i8];
            if (b7 >= 0) {
                this.f51500e = i10;
                return b7;
            }
            if (i9 - i10 >= 9) {
                int i11 = i8 + 2;
                int i12 = (bArr[i10] << 7) ^ b7;
                long j7 = i12;
                if (j7 < 0) {
                    i7 = (int) ((-128) ^ j7);
                } else {
                    int i13 = i8 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    long j8 = i14;
                    if (j8 >= 0) {
                        i7 = (int) (16256 ^ j8);
                    } else {
                        int i15 = i8 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        long j9 = i16;
                        if (j9 < 0) {
                            i7 = (int) ((-2080896) ^ j9);
                        } else {
                            i13 = i8 + 5;
                            byte b8 = bArr[i15];
                            int i17 = (int) (((long) (i16 ^ (b8 << 28))) ^ 266354560);
                            if (b8 < 0) {
                                i15 = i8 + 6;
                                if (bArr[i13] < 0) {
                                    i13 = i8 + 7;
                                    if (bArr[i15] < 0) {
                                        i15 = i8 + 8;
                                        if (bArr[i13] < 0) {
                                            i13 = i8 + 9;
                                            if (bArr[i15] < 0) {
                                                int i18 = i8 + 10;
                                                if (bArr[i13] >= 0) {
                                                    i11 = i18;
                                                    i7 = i17;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i17;
                            }
                            i7 = i17;
                        }
                        i11 = i15;
                    }
                    i11 = i13;
                }
                this.f51500e = i11;
                return i7;
            }
        }
        return (int) D();
    }

    public long C() {
        long j7;
        long j8;
        long j9;
        int i7 = this.f51500e;
        int i8 = this.f51498c;
        if (i8 != i7) {
            byte[] bArr = this.f51496a;
            int i9 = i7 + 1;
            byte b7 = bArr[i7];
            if (b7 >= 0) {
                this.f51500e = i9;
                return b7;
            }
            if (i8 - i9 >= 9) {
                int i10 = i7 + 2;
                long j10 = (bArr[i9] << 7) ^ b7;
                if (j10 >= 0) {
                    int i11 = i7 + 3;
                    long j11 = j10 ^ ((long) (bArr[i10] << 14));
                    if (j11 >= 0) {
                        j9 = 16256;
                    } else {
                        i10 = i7 + 4;
                        j10 = j11 ^ ((long) (bArr[i11] << 21));
                        if (j10 < 0) {
                            j8 = -2080896;
                        } else {
                            i11 = i7 + 5;
                            j11 = j10 ^ (((long) bArr[i10]) << 28);
                            if (j11 >= 0) {
                                j9 = 266354560;
                            } else {
                                i10 = i7 + 6;
                                j10 = j11 ^ (((long) bArr[i11]) << 35);
                                if (j10 >= 0) {
                                    i11 = i7 + 7;
                                    j11 = j10 ^ (((long) bArr[i10]) << 42);
                                    if (j11 >= 0) {
                                        j9 = 4363953127296L;
                                    } else {
                                        i10 = i7 + 8;
                                        j10 = j11 ^ (((long) bArr[i11]) << 49);
                                        if (j10 < 0) {
                                            j8 = -558586000294016L;
                                        } else {
                                            i11 = i7 + 9;
                                            long j12 = (j10 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j12 < 0) {
                                                i10 = i7 + 10;
                                                if (bArr[i11] >= 0) {
                                                    j7 = j12;
                                                }
                                            } else {
                                                j7 = j12;
                                                i10 = i11;
                                            }
                                        }
                                    }
                                    this.f51500e = i10;
                                    return j7;
                                }
                                j8 = -34093383808L;
                            }
                        }
                    }
                    j7 = j11 ^ j9;
                    i10 = i11;
                    this.f51500e = i10;
                    return j7;
                }
                j8 = -128;
                j7 = j10 ^ j8;
                this.f51500e = i10;
                return j7;
            }
        }
        return D();
    }

    long D() throws InvalidProtocolBufferException {
        long j7 = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            byte bW = w();
            j7 |= ((long) (bW & Ascii.DEL)) << i7;
            if ((bW & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                return j7;
            }
        }
        throw InvalidProtocolBufferException.k();
    }

    public int E() {
        return y();
    }

    public long F() {
        return z();
    }

    public int G() {
        return b(A());
    }

    public long H() {
        return c(C());
    }

    public String I() {
        int iA = A();
        int i7 = this.f51498c;
        int i8 = this.f51500e;
        if (iA > i7 - i8 || iA <= 0) {
            return iA == 0 ? "" : new String(x(iA), "UTF-8");
        }
        String str = new String(this.f51496a, i8, iA, "UTF-8");
        this.f51500e += iA;
        return str;
    }

    public String J() throws InvalidProtocolBufferException {
        byte[] bArrX;
        int iA = A();
        int i7 = this.f51500e;
        if (iA <= this.f51498c - i7 && iA > 0) {
            bArrX = this.f51496a;
            this.f51500e = i7 + iA;
        } else {
            if (iA == 0) {
                return "";
            }
            bArrX = x(iA);
            i7 = 0;
        }
        if (e.f(bArrX, i7, i7 + iA)) {
            return new String(bArrX, i7, iA, "UTF-8");
        }
        throw InvalidProtocolBufferException.i();
    }

    public int K() throws InvalidProtocolBufferException {
        if (f()) {
            this.f51502g = 0;
            return 0;
        }
        int iA = A();
        this.f51502g = iA;
        if (WireFormat.a(iA) != 0) {
            return this.f51502g;
        }
        throw InvalidProtocolBufferException.h();
    }

    public int L() {
        return A();
    }

    public long M() {
        return C();
    }

    public boolean P(int i7, CodedOutputStream codedOutputStream) throws InvalidProtocolBufferException {
        int iB = WireFormat.b(i7);
        if (iB == 0) {
            long jT = t();
            codedOutputStream.o0(i7);
            codedOutputStream.z0(jT);
            return true;
        }
        if (iB == 1) {
            long jZ = z();
            codedOutputStream.o0(i7);
            codedOutputStream.V(jZ);
            return true;
        }
        if (iB == 2) {
            ByteString byteStringL = l();
            codedOutputStream.o0(i7);
            codedOutputStream.P(byteStringL);
            return true;
        }
        if (iB == 3) {
            codedOutputStream.o0(i7);
            Q(codedOutputStream);
            int iC = WireFormat.c(WireFormat.a(i7), 4);
            a(iC);
            codedOutputStream.o0(iC);
            return true;
        }
        if (iB == 4) {
            return false;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.j();
        }
        int iY = y();
        codedOutputStream.o0(i7);
        codedOutputStream.U(iY);
        return true;
    }

    public void Q(CodedOutputStream codedOutputStream) throws InvalidProtocolBufferException {
        int iK;
        do {
            iK = K();
            if (iK == 0) {
                return;
            }
        } while (P(iK, codedOutputStream));
    }

    public void R(int i7) throws InvalidProtocolBufferException {
        int i8 = this.f51498c;
        int i9 = this.f51500e;
        if (i7 > i8 - i9 || i7 < 0) {
            S(i7);
        } else {
            this.f51500e = i9 + i7;
        }
    }

    public void a(int i7) throws InvalidProtocolBufferException {
        if (this.f51502g != i7) {
            throw InvalidProtocolBufferException.g();
        }
    }

    public int e() {
        int i7 = this.f51505j;
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        return i7 - (this.f51504i + this.f51500e);
    }

    public boolean f() {
        return this.f51500e == this.f51498c && !T(1);
    }

    public void i(int i7) {
        this.f51505j = i7;
        N();
    }

    public int j(int i7) throws InvalidProtocolBufferException {
        if (i7 < 0) {
            throw InvalidProtocolBufferException.l();
        }
        int i8 = i7 + this.f51504i + this.f51500e;
        int i9 = this.f51505j;
        if (i8 > i9) {
            throw InvalidProtocolBufferException.p();
        }
        this.f51505j = i8;
        N();
        return i9;
    }

    public boolean k() {
        return C() != 0;
    }

    public ByteString l() {
        int iA = A();
        int i7 = this.f51498c;
        int i8 = this.f51500e;
        if (iA > i7 - i8 || iA <= 0) {
            return iA == 0 ? ByteString.f51489b : new b(x(iA));
        }
        ByteString aVar = (this.f51497b && this.f51503h) ? new a(this.f51496a, this.f51500e, iA) : ByteString.g(this.f51496a, i8, iA);
        this.f51500e += iA;
        return aVar;
    }

    public double m() {
        return Double.longBitsToDouble(z());
    }

    public int n() {
        return A();
    }

    public int o() {
        return y();
    }

    public long p() {
        return z();
    }

    public float q() {
        return Float.intBitsToFloat(y());
    }

    public void r(int i7, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int i8 = this.f51506k;
        if (i8 >= this.f51507l) {
            throw InvalidProtocolBufferException.m();
        }
        this.f51506k = i8 + 1;
        builder.d(this, extensionRegistryLite);
        a(WireFormat.c(i7, 4));
        this.f51506k--;
    }

    public int s() {
        return A();
    }

    public long t() {
        return C();
    }

    public MessageLite u(Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iA = A();
        if (this.f51506k >= this.f51507l) {
            throw InvalidProtocolBufferException.m();
        }
        int iJ = j(iA);
        this.f51506k++;
        MessageLite messageLite = (MessageLite) parser.d(this, extensionRegistryLite);
        a(0);
        this.f51506k--;
        i(iJ);
        return messageLite;
    }

    public void v(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iA = A();
        if (this.f51506k >= this.f51507l) {
            throw InvalidProtocolBufferException.m();
        }
        int iJ = j(iA);
        this.f51506k++;
        builder.d(this, extensionRegistryLite);
        a(0);
        this.f51506k--;
        i(iJ);
    }

    public byte w() throws InvalidProtocolBufferException {
        if (this.f51500e == this.f51498c) {
            O(1);
        }
        byte[] bArr = this.f51496a;
        int i7 = this.f51500e;
        this.f51500e = i7 + 1;
        return bArr[i7];
    }

    public int y() throws InvalidProtocolBufferException {
        int i7 = this.f51500e;
        if (this.f51498c - i7 < 4) {
            O(4);
            i7 = this.f51500e;
        }
        byte[] bArr = this.f51496a;
        this.f51500e = i7 + 4;
        return ((bArr[i7 + 3] & 255) << 24) | (bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16);
    }

    public long z() throws InvalidProtocolBufferException {
        int i7 = this.f51500e;
        if (this.f51498c - i7 < 8) {
            O(8);
            i7 = this.f51500e;
        }
        byte[] bArr = this.f51496a;
        this.f51500e = i7 + 8;
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    private CodedInputStream(b bVar) {
        this.f51503h = false;
        this.f51505j = Integer.MAX_VALUE;
        this.f51507l = 64;
        this.f51508m = 67108864;
        this.f51496a = bVar.f51572f0;
        int iS = bVar.S();
        this.f51500e = iS;
        this.f51498c = iS + bVar.size();
        this.f51504i = -this.f51500e;
        this.f51501f = null;
        this.f51497b = true;
    }
}
