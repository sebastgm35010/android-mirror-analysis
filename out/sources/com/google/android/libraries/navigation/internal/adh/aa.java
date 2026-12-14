package com.google.android.libraries.navigation.internal.adh;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class aa extends ac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InputStream f15020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f15021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15027m = Integer.MAX_VALUE;

    public aa(InputStream inputStream) {
        Charset charset = ca.f15142a;
        this.f15020f = inputStream;
        this.f15021g = new byte[4096];
        this.f15022h = 0;
        this.f15024j = 0;
        this.f15026l = 0;
    }

    private static int G(InputStream inputStream, byte[] bArr, int i7, int i8) throws IOException {
        try {
            return inputStream.read(bArr, i7, i8);
        } catch (cc e7) {
            e7.a();
            throw e7;
        }
    }

    private final List O(int i7) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i7 > 0) {
            int iMin = Math.min(i7, 4096);
            byte[] bArr = new byte[iMin];
            int i8 = 0;
            while (i8 < iMin) {
                int i9 = this.f15020f.read(bArr, i8, iMin - i8);
                if (i9 == -1) {
                    throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.f15026l += i9;
                i8 += i9;
            }
            i7 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void P() {
        int i7 = this.f15022h + this.f15023i;
        this.f15022h = i7;
        int i8 = this.f15026l + i7;
        int i9 = this.f15027m;
        if (i8 <= i9) {
            this.f15023i = 0;
            return;
        }
        int i10 = i8 - i9;
        this.f15023i = i10;
        this.f15022h = i7 - i10;
    }

    private final void Q(int i7) throws IOException {
        if (R(i7)) {
            return;
        }
        if (i7 <= (this.f15040c - this.f15026l) - this.f15024j) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new cc("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    private final boolean R(int i7) throws IOException {
        int i8 = this.f15024j;
        int i9 = i8 + i7;
        int i10 = this.f15022h;
        if (i9 <= i10) {
            throw new IllegalStateException(com.google.android.libraries.navigation.internal.b.b.j(i7, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i11 = this.f15040c;
        int i12 = this.f15026l;
        if (i7 > (i11 - i12) - i8 || i12 + i8 + i7 > this.f15027m) {
            return false;
        }
        if (i8 > 0) {
            if (i10 > i8) {
                byte[] bArr = this.f15021g;
                System.arraycopy(bArr, i8, bArr, 0, i10 - i8);
            }
            i12 = this.f15026l + i8;
            this.f15026l = i12;
            i10 = this.f15022h - i8;
            this.f15022h = i10;
            this.f15024j = 0;
        }
        int iG = G(this.f15020f, this.f15021g, i10, Math.min(4096 - i10, (this.f15040c - i12) - i10));
        if (iG == 0 || iG < -1 || iG > 4096) {
            throw new IllegalStateException(String.valueOf(this.f15020f.getClass()) + "#read(byte[]) returned invalid result: " + iG + "\nThe InputStream implementation is buggy.");
        }
        if (iG <= 0) {
            return false;
        }
        this.f15022h += iG;
        P();
        if (this.f15022h >= i7) {
            return true;
        }
        return R(i7);
    }

    private final byte[] S(int i7) throws IOException {
        if (i7 == 0) {
            return ca.f15143b;
        }
        int i8 = this.f15026l;
        int i9 = this.f15024j;
        int i10 = i8 + i9 + i7;
        if (i10 - this.f15040c > 0) {
            throw new cc("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i11 = this.f15027m;
        if (i10 > i11) {
            B((i11 - i8) - i9);
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i12 = this.f15022h - i9;
        int i13 = i7 - i12;
        if (i13 >= 4096) {
            try {
                if (i13 > this.f15020f.available()) {
                    return null;
                }
            } catch (cc e7) {
                e7.a();
                throw e7;
            }
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(this.f15021g, this.f15024j, bArr, 0, i12);
        this.f15026l += this.f15022h;
        this.f15024j = 0;
        this.f15022h = 0;
        while (i12 < i7) {
            int iG = G(this.f15020f, bArr, i12, i7 - i12);
            if (iG == -1) {
                throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f15026l += iG;
            i12 += iG;
        }
        return bArr;
    }

    private final byte[] T(int i7) throws IOException {
        byte[] bArrS = S(i7);
        if (bArrS != null) {
            return bArrS;
        }
        int i8 = this.f15024j;
        int i9 = this.f15022h;
        int i10 = i9 - i8;
        this.f15026l += i9;
        this.f15024j = 0;
        this.f15022h = 0;
        List<byte[]> listO = O(i7 - i10);
        byte[] bArr = new byte[i7];
        System.arraycopy(this.f15021g, i8, bArr, 0, i10);
        for (byte[] bArr2 : listO) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i10, length);
            i10 += length;
        }
        return bArr;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final void A(int i7) {
        this.f15027m = i7;
        P();
    }

    public final void B(int i7) throws IOException {
        int i8 = this.f15022h;
        int i9 = this.f15024j;
        int i10 = i8 - i9;
        if (i7 <= i10 && i7 >= 0) {
            this.f15024j = i9 + i7;
            return;
        }
        if (i7 < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f15026l;
        int i12 = i11 + i9;
        int i13 = this.f15027m;
        if (i12 + i7 > i13) {
            B((i13 - i11) - i9);
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f15026l = i12;
        this.f15022h = 0;
        this.f15024j = 0;
        while (i10 < i7) {
            try {
                long j7 = i7 - i10;
                try {
                    long jSkip = this.f15020f.skip(j7);
                    if (jSkip < 0 || jSkip > j7) {
                        throw new IllegalStateException(String.valueOf(this.f15020f.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i10 += (int) jSkip;
                    }
                } catch (cc e7) {
                    e7.a();
                    throw e7;
                }
            } catch (Throwable th) {
                this.f15026l += i10;
                P();
                throw th;
            }
        }
        this.f15026l += i10;
        P();
        if (i10 >= i7) {
            return;
        }
        int i14 = this.f15022h;
        int i15 = i14 - this.f15024j;
        this.f15024j = i14;
        Q(1);
        while (true) {
            int i16 = i7 - i15;
            int i17 = this.f15022h;
            if (i16 <= i17) {
                this.f15024j = i16;
                return;
            } else {
                i15 += i17;
                this.f15024j = i17;
                Q(1);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final boolean C() throws IOException {
        return this.f15024j == this.f15022h && !R(1);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final boolean D() throws IOException {
        return r() != 0;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final boolean E(int i7) throws IOException {
        int iB = eu.b(i7);
        int i8 = 0;
        if (iB == 0) {
            if (this.f15022h - this.f15024j < 10) {
                while (i8 < 10) {
                    if (a() < 0) {
                        i8++;
                    }
                }
                throw new cc("CodedInputStream encountered a malformed varint.");
            }
            while (i8 < 10) {
                byte[] bArr = this.f15021g;
                int i9 = this.f15024j;
                this.f15024j = i9 + 1;
                if (bArr[i9] < 0) {
                    i8++;
                }
            }
            throw new cc("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (iB == 1) {
            B(8);
            return true;
        }
        if (iB == 2) {
            B(j());
            return true;
        }
        if (iB == 3) {
            N();
            z(eu.c(eu.a(i7), 4));
            return true;
        }
        if (iB == 4) {
            return false;
        }
        if (iB != 5) {
            throw new cb();
        }
        B(4);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final byte[] F() throws IOException {
        int iJ = j();
        int i7 = this.f15022h;
        int i8 = this.f15024j;
        if (iJ > i7 - i8 || iJ <= 0) {
            if (iJ >= 0) {
                return T(iJ);
            }
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f15021g, i8, i8 + iJ);
        this.f15024j += iJ;
        return bArrCopyOfRange;
    }

    public final byte a() throws IOException {
        if (this.f15024j == this.f15022h) {
            Q(1);
        }
        byte[] bArr = this.f15021g;
        int i7 = this.f15024j;
        this.f15024j = i7 + 1;
        return bArr[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final double b() throws IOException {
        return Double.longBitsToDouble(q());
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final float c() throws IOException {
        return Float.intBitsToFloat(i());
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int d() {
        return this.f15026l + this.f15024j;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int e(int i7) throws cc {
        if (i7 < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i8 = i7 + this.f15026l + this.f15024j;
        if (i8 < 0) {
            throw new cc("Failed to parse the message.");
        }
        int i9 = this.f15027m;
        if (i8 > i9) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f15027m = i8;
        P();
        return i9;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int f() throws IOException {
        return j();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int g() throws IOException {
        return i();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int h() throws IOException {
        return j();
    }

    public final int i() throws IOException {
        int i7 = this.f15024j;
        if (this.f15022h - i7 < 4) {
            Q(4);
            i7 = this.f15024j;
        }
        byte[] bArr = this.f15021g;
        this.f15024j = i7 + 4;
        int i8 = bArr[i7] & 255;
        int i9 = bArr[i7 + 1] & 255;
        int i10 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i9 << 8) | i8 | (i10 << 16);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int j() throws IOException {
        int i7;
        int i8 = this.f15024j;
        int i9 = this.f15022h;
        if (i9 != i8) {
            byte[] bArr = this.f15021g;
            int i10 = i8 + 1;
            byte b7 = bArr[i8];
            if (b7 >= 0) {
                this.f15024j = i10;
                return b7;
            }
            if (i9 - i10 >= 9) {
                int i11 = i8 + 2;
                int i12 = (bArr[i10] << 7) ^ b7;
                if (i12 < 0) {
                    i7 = i12 ^ (-128);
                } else {
                    int i13 = i8 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        i7 = i14 ^ 16256;
                    } else {
                        int i15 = i8 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            i7 = (-2080896) ^ i16;
                        } else {
                            i13 = i8 + 5;
                            byte b8 = bArr[i15];
                            int i17 = (i16 ^ (b8 << 28)) ^ 266354560;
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
                this.f15024j = i11;
                return i7;
            }
        }
        return (int) s();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int k() throws IOException {
        return i();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int l() throws IOException {
        return ac.H(j());
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int m() throws IOException {
        if (C()) {
            this.f15025k = 0;
            return 0;
        }
        int iJ = j();
        this.f15025k = iJ;
        if (eu.a(iJ) != 0) {
            return iJ;
        }
        throw new cc("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int n() throws IOException {
        return j();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final long o() throws IOException {
        return q();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final long p() throws IOException {
        return r();
    }

    public final long q() throws IOException {
        int i7 = this.f15024j;
        if (this.f15022h - i7 < 8) {
            Q(8);
            i7 = this.f15024j;
        }
        byte[] bArr = this.f15021g;
        this.f15024j = i7 + 8;
        long j7 = bArr[i7];
        long j8 = (((long) bArr[i7 + 1]) & 255) << 8;
        long j9 = bArr[i7 + 2];
        long j10 = bArr[i7 + 3];
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (j7 & 255) | j8 | ((j9 & 255) << 16) | ((j10 & 255) << 24) | ((bArr[i7 + 4] & 255) << 32) | ((bArr[i7 + 5] & 255) << 40) | ((bArr[i7 + 6] & 255) << 48);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final long r() throws IOException {
        long j7;
        long j8;
        int i7 = this.f15024j;
        int i8 = this.f15022h;
        if (i8 != i7) {
            byte[] bArr = this.f15021g;
            int i9 = i7 + 1;
            byte b7 = bArr[i7];
            if (b7 >= 0) {
                this.f15024j = i9;
                return b7;
            }
            if (i8 - i9 >= 9) {
                int i10 = i7 + 2;
                int i11 = (bArr[i9] << 7) ^ b7;
                if (i11 < 0) {
                    j7 = i11 ^ (-128);
                } else {
                    int i12 = i7 + 3;
                    int i13 = (bArr[i10] << 14) ^ i11;
                    if (i13 >= 0) {
                        j7 = i13 ^ 16256;
                    } else {
                        int i14 = i7 + 4;
                        int i15 = i13 ^ (bArr[i12] << 21);
                        if (i15 < 0) {
                            long j9 = (-2080896) ^ i15;
                            i10 = i14;
                            j7 = j9;
                        } else {
                            i12 = i7 + 5;
                            long j10 = (((long) bArr[i14]) << 28) ^ ((long) i15);
                            if (j10 >= 0) {
                                j7 = j10 ^ 266354560;
                            } else {
                                i10 = i7 + 6;
                                long j11 = (((long) bArr[i12]) << 35) ^ j10;
                                if (j11 < 0) {
                                    j8 = -34093383808L;
                                } else {
                                    int i16 = i7 + 7;
                                    long j12 = j11 ^ (((long) bArr[i10]) << 42);
                                    if (j12 >= 0) {
                                        j7 = j12 ^ 4363953127296L;
                                    } else {
                                        i10 = i7 + 8;
                                        j11 = j12 ^ (((long) bArr[i16]) << 49);
                                        if (j11 < 0) {
                                            j8 = -558586000294016L;
                                        } else {
                                            i16 = i7 + 9;
                                            long j13 = (j11 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j13 < 0) {
                                                i10 = i7 + 10;
                                                if (bArr[i16] >= 0) {
                                                    j7 = j13;
                                                }
                                            } else {
                                                j7 = j13;
                                            }
                                        }
                                    }
                                    i10 = i16;
                                }
                                j7 = j11 ^ j8;
                            }
                        }
                    }
                    i10 = i12;
                }
                this.f15024j = i10;
                return j7;
            }
        }
        return s();
    }

    final long s() throws IOException {
        long j7 = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            byte bA = a();
            j7 |= ((long) (bA & Ascii.DEL)) << i7;
            if ((bA & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                return j7;
            }
        }
        throw new cc("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final long t() throws IOException {
        return q();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final long u() throws IOException {
        return ac.I(r());
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final long v() throws IOException {
        return r();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final x w() throws IOException {
        int iJ = j();
        int i7 = this.f15022h;
        int i8 = this.f15024j;
        if (iJ <= i7 - i8 && iJ > 0) {
            x xVarU = x.u(this.f15021g, i8, iJ);
            this.f15024j += iJ;
            return xVarU;
        }
        if (iJ == 0) {
            return x.f15339b;
        }
        if (iJ < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrS = S(iJ);
        if (bArrS != null) {
            return x.t(bArrS);
        }
        int i9 = this.f15024j;
        int i10 = this.f15022h;
        int i11 = i10 - i9;
        this.f15026l += i10;
        this.f15024j = 0;
        this.f15022h = 0;
        List<byte[]> listO = O(iJ - i11);
        byte[] bArr = new byte[iJ];
        System.arraycopy(this.f15021g, i9, bArr, 0, i11);
        for (byte[] bArr2 : listO) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i11, length);
            i11 += length;
        }
        return new v(bArr);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final String x() throws IOException {
        int iJ = j();
        if (iJ > 0) {
            int i7 = this.f15022h;
            int i8 = this.f15024j;
            if (iJ <= i7 - i8) {
                String str = new String(this.f15021g, i8, iJ, ca.f15142a);
                this.f15024j += iJ;
                return str;
            }
        }
        if (iJ == 0) {
            return "";
        }
        if (iJ < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iJ > this.f15022h) {
            return new String(T(iJ), ca.f15142a);
        }
        Q(iJ);
        String str2 = new String(this.f15021g, this.f15024j, iJ, ca.f15142a);
        this.f15024j += iJ;
        return str2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final String y() throws IOException {
        byte[] bArrT;
        int iJ = j();
        int i7 = this.f15024j;
        int i8 = this.f15022h;
        if (iJ <= i8 - i7 && iJ > 0) {
            bArrT = this.f15021g;
            this.f15024j = i7 + iJ;
        } else {
            if (iJ == 0) {
                return "";
            }
            if (iJ < 0) {
                throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i7 = 0;
            if (iJ <= i8) {
                Q(iJ);
                bArrT = this.f15021g;
                this.f15024j = iJ;
            } else {
                bArrT = T(iJ);
            }
        }
        return er.h(bArrT, i7, iJ);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final void z(int i7) throws cc {
        if (this.f15025k != i7) {
            throw new cc("Protocol message end-group tag did not match expected tag.");
        }
    }
}
