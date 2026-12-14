package com.google.android.libraries.navigation.internal.adh;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends ac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f15341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15346k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15347l = Integer.MAX_VALUE;

    public y(byte[] bArr, int i7, int i8) {
        this.f15341f = bArr;
        this.f15342g = i8 + i7;
        this.f15344i = i7;
        this.f15345j = i7;
    }

    private final void O() {
        int i7 = this.f15342g + this.f15343h;
        this.f15342g = i7;
        int i8 = i7 - this.f15345j;
        int i9 = this.f15347l;
        if (i8 <= i9) {
            this.f15343h = 0;
            return;
        }
        int i10 = i8 - i9;
        this.f15343h = i10;
        this.f15342g = i7 - i10;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final void A(int i7) {
        this.f15347l = i7;
        O();
    }

    public final void B(int i7) throws IOException {
        if (i7 >= 0) {
            int i8 = this.f15342g;
            int i9 = this.f15344i;
            if (i7 <= i8 - i9) {
                this.f15344i = i9 + i7;
                return;
            }
        }
        if (i7 >= 0) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final boolean C() throws IOException {
        return this.f15344i == this.f15342g;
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
            if (this.f15342g - this.f15344i < 10) {
                while (i8 < 10) {
                    if (a() < 0) {
                        i8++;
                    }
                }
                throw new cc("CodedInputStream encountered a malformed varint.");
            }
            while (i8 < 10) {
                byte[] bArr = this.f15341f;
                int i9 = this.f15344i;
                this.f15344i = i9 + 1;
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
        return G(j());
    }

    public final byte[] G(int i7) throws IOException {
        if (i7 > 0) {
            int i8 = this.f15342g;
            int i9 = this.f15344i;
            if (i7 <= i8 - i9) {
                int i10 = i7 + i9;
                this.f15344i = i10;
                return Arrays.copyOfRange(this.f15341f, i9, i10);
            }
        }
        if (i7 > 0) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i7 == 0) {
            return ca.f15143b;
        }
        throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final byte a() throws IOException {
        int i7 = this.f15344i;
        if (i7 == this.f15342g) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.f15341f;
        this.f15344i = i7 + 1;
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
        return this.f15344i - this.f15345j;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int e(int i7) throws cc {
        if (i7 < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iD = i7 + d();
        if (iD < 0) {
            throw new cc("Failed to parse the message.");
        }
        int i8 = this.f15347l;
        if (iD > i8) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f15347l = iD;
        O();
        return i8;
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
        int i7 = this.f15344i;
        if (this.f15342g - i7 < 4) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.f15341f;
        this.f15344i = i7 + 4;
        int i8 = bArr[i7] & 255;
        int i9 = bArr[i7 + 1] & 255;
        int i10 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i9 << 8) | i8 | (i10 << 16);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int j() throws IOException {
        int i7;
        int i8 = this.f15344i;
        int i9 = this.f15342g;
        if (i9 != i8) {
            byte[] bArr = this.f15341f;
            int i10 = i8 + 1;
            byte b7 = bArr[i8];
            if (b7 >= 0) {
                this.f15344i = i10;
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
                this.f15344i = i11;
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
            this.f15346k = 0;
            return 0;
        }
        int iJ = j();
        this.f15346k = iJ;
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
        int i7 = this.f15344i;
        if (this.f15342g - i7 < 8) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.f15341f;
        this.f15344i = i7 + 8;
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
        int i7 = this.f15344i;
        int i8 = this.f15342g;
        if (i8 != i7) {
            byte[] bArr = this.f15341f;
            int i9 = i7 + 1;
            byte b7 = bArr[i7];
            if (b7 >= 0) {
                this.f15344i = i9;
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
                this.f15344i = i10;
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
        if (iJ > 0) {
            int i7 = this.f15342g;
            int i8 = this.f15344i;
            if (iJ <= i7 - i8) {
                x xVarU = x.u(this.f15341f, i8, iJ);
                this.f15344i += iJ;
                return xVarU;
            }
        }
        return iJ == 0 ? x.f15339b : new v(G(iJ));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final String x() throws IOException {
        int iJ = j();
        if (iJ > 0) {
            int i7 = this.f15342g;
            int i8 = this.f15344i;
            if (iJ <= i7 - i8) {
                String str = new String(this.f15341f, i8, iJ, ca.f15142a);
                this.f15344i += iJ;
                return str;
            }
        }
        if (iJ == 0) {
            return "";
        }
        if (iJ < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final String y() throws IOException {
        int iJ = j();
        if (iJ > 0) {
            int i7 = this.f15342g;
            int i8 = this.f15344i;
            if (iJ <= i7 - i8) {
                String strH = er.h(this.f15341f, i8, iJ);
                this.f15344i += iJ;
                return strH;
            }
        }
        if (iJ == 0) {
            return "";
        }
        if (iJ <= 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final void z(int i7) throws cc {
        if (this.f15346k != i7) {
            throw new cc("Protocol message end-group tag did not match expected tag.");
        }
    }
}
