package com.google.android.libraries.navigation.internal.adh;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class z extends ac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Iterable f15348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Iterator f15349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteBuffer f15350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15352j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15354l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f15356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f15357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f15358p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f15359q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15353k = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15355m = 0;

    public z(Iterable iterable, int i7) {
        this.f15351i = i7;
        this.f15348f = iterable;
        this.f15349g = iterable.iterator();
        if (i7 != 0) {
            R();
            return;
        }
        this.f15350h = ca.f15144c;
        this.f15356n = 0L;
        this.f15357o = 0L;
        this.f15359q = 0L;
        this.f15358p = 0L;
    }

    private final int G() {
        return (int) ((((long) (this.f15351i - this.f15355m)) - this.f15356n) + this.f15357o);
    }

    private final long O() {
        return this.f15359q - this.f15356n;
    }

    private final void P() throws cc {
        if (!this.f15349g.hasNext()) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        R();
    }

    private final void Q() {
        int i7 = this.f15351i + this.f15352j;
        this.f15351i = i7;
        int i8 = this.f15353k;
        if (i7 <= i8) {
            this.f15352j = 0;
            return;
        }
        int i9 = i7 - i8;
        this.f15352j = i9;
        this.f15351i = i7 - i9;
    }

    private final void R() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f15349g.next();
        this.f15350h = byteBuffer;
        this.f15355m += (int) (this.f15356n - this.f15357o);
        long jPosition = byteBuffer.position();
        this.f15356n = jPosition;
        this.f15357o = jPosition;
        this.f15359q = this.f15350h.limit();
        long jG = em.g(this.f15350h);
        this.f15358p = jG;
        this.f15356n += jG;
        this.f15357o += jG;
        this.f15359q += jG;
    }

    private final void S(byte[] bArr, int i7) throws IOException {
        if (i7 > G()) {
            if (i7 > 0) {
                throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            return;
        }
        int i8 = i7;
        while (i8 > 0) {
            if (O() == 0) {
                P();
            }
            int iMin = Math.min(i8, (int) O());
            long j7 = iMin;
            em.m(this.f15356n, bArr, i7 - i8, j7);
            i8 -= iMin;
            this.f15356n += j7;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final void A(int i7) {
        this.f15353k = i7;
        Q();
    }

    public final void B(int i7) throws IOException {
        if (i7 >= 0) {
            if (i7 <= (((long) (this.f15351i - this.f15355m)) - this.f15356n) + this.f15357o) {
                while (i7 > 0) {
                    if (O() == 0) {
                        P();
                    }
                    int iMin = Math.min(i7, (int) O());
                    i7 -= iMin;
                    this.f15356n += (long) iMin;
                }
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
        return (((long) this.f15355m) + this.f15356n) - this.f15357o == ((long) this.f15351i);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final boolean D() throws IOException {
        return r() != 0;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final boolean E(int i7) throws IOException {
        int iB = eu.b(i7);
        if (iB == 0) {
            for (int i8 = 0; i8 < 10; i8++) {
                if (a() >= 0) {
                    return true;
                }
            }
            throw new cc("CodedInputStream encountered a malformed varint.");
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
        if (iJ >= 0) {
            long j7 = iJ;
            if (j7 <= O()) {
                byte[] bArr = new byte[iJ];
                em.m(this.f15356n, bArr, 0L, j7);
                this.f15356n += j7;
                return bArr;
            }
        }
        if (iJ >= 0 && iJ <= G()) {
            byte[] bArr2 = new byte[iJ];
            S(bArr2, iJ);
            return bArr2;
        }
        if (iJ > 0) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (iJ == 0) {
            return ca.f15143b;
        }
        throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final byte a() throws IOException {
        if (O() == 0) {
            P();
        }
        long j7 = this.f15356n;
        this.f15356n = 1 + j7;
        return em.a(j7);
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
        return (int) ((((long) this.f15355m) + this.f15356n) - this.f15357o);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int e(int i7) throws cc {
        if (i7 < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iD = i7 + d();
        int i8 = this.f15353k;
        if (iD > i8) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f15353k = iD;
        Q();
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
        if (O() < 4) {
            int iA = a() & 255;
            int iA2 = (a() & 255) << 8;
            return iA | iA2 | ((a() & 255) << 16) | ((a() & 255) << 24);
        }
        long j7 = this.f15356n;
        this.f15356n = 4 + j7;
        int iA3 = em.a(j7) & 255;
        int iA4 = (em.a(1 + j7) & 255) << 8;
        return ((em.a(j7 + 3) & 255) << 24) | iA3 | iA4 | ((em.a(2 + j7) & 255) << 16);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int j() throws IOException {
        int i7;
        long j7 = this.f15356n;
        if (this.f15359q != j7) {
            long j8 = j7 + 1;
            byte bA = em.a(j7);
            if (bA >= 0) {
                this.f15356n++;
                return bA;
            }
            if (this.f15359q - this.f15356n >= 10) {
                long j9 = 2 + j7;
                int iA = (em.a(j8) << 7) ^ bA;
                if (iA < 0) {
                    i7 = iA ^ (-128);
                } else {
                    long j10 = 3 + j7;
                    int iA2 = (em.a(j9) << 14) ^ iA;
                    if (iA2 >= 0) {
                        i7 = iA2 ^ 16256;
                    } else {
                        long j11 = 4 + j7;
                        int iA3 = iA2 ^ (em.a(j10) << 21);
                        if (iA3 < 0) {
                            i7 = (-2080896) ^ iA3;
                        } else {
                            j10 = 5 + j7;
                            byte bA2 = em.a(j11);
                            int i8 = (iA3 ^ (bA2 << 28)) ^ 266354560;
                            if (bA2 < 0) {
                                j11 = 6 + j7;
                                if (em.a(j10) < 0) {
                                    j10 = 7 + j7;
                                    if (em.a(j11) < 0) {
                                        j11 = 8 + j7;
                                        if (em.a(j10) < 0) {
                                            j10 = 9 + j7;
                                            if (em.a(j11) < 0) {
                                                long j12 = j7 + 10;
                                                if (em.a(j10) >= 0) {
                                                    i7 = i8;
                                                    j9 = j12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i8;
                            }
                            i7 = i8;
                        }
                        j9 = j11;
                    }
                    j9 = j10;
                }
                this.f15356n = j9;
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
            this.f15354l = 0;
            return 0;
        }
        int iJ = j();
        this.f15354l = iJ;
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
        long jA;
        long j7;
        if (O() >= 8) {
            long j8 = this.f15356n;
            this.f15356n = 8 + j8;
            long jA2 = ((long) em.a(j8)) & 255;
            long jA3 = (((long) em.a(1 + j8)) & 255) << 8;
            long jA4 = (((long) em.a(2 + j8)) & 255) << 16;
            long jA5 = (((long) em.a(3 + j8)) & 255) << 24;
            long jA6 = (((long) em.a(j8 + 4)) & 255) << 32;
            long jA7 = (((long) em.a(j8 + 5)) & 255) << 40;
            long jA8 = (((long) em.a(j8 + 6)) & 255) << 48;
            jA = (((long) em.a(j8 + 7)) & 255) << 56;
            j7 = jA2 | jA3 | jA4 | jA5 | jA6 | jA7 | jA8;
        } else {
            long jA9 = ((long) a()) & 255;
            long jA10 = (((long) a()) & 255) << 8;
            long jA11 = (((long) a()) & 255) << 16;
            long jA12 = (((long) a()) & 255) << 24;
            long jA13 = (((long) a()) & 255) << 32;
            long jA14 = (((long) a()) & 255) << 40;
            long jA15 = (((long) a()) & 255) << 48;
            jA = (((long) a()) & 255) << 56;
            j7 = jA9 | jA10 | jA11 | jA12 | jA13 | jA14 | jA15;
        }
        return j7 | jA;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final long r() throws IOException {
        long j7;
        long j8;
        long j9 = this.f15356n;
        if (this.f15359q != j9) {
            long j10 = j9 + 1;
            byte bA = em.a(j9);
            if (bA >= 0) {
                this.f15356n++;
                return bA;
            }
            if (this.f15359q - this.f15356n >= 10) {
                long j11 = 2 + j9;
                int iA = (em.a(j10) << 7) ^ bA;
                if (iA < 0) {
                    j7 = iA ^ (-128);
                } else {
                    long j12 = 3 + j9;
                    int iA2 = (em.a(j11) << 14) ^ iA;
                    if (iA2 >= 0) {
                        j7 = iA2 ^ 16256;
                    } else {
                        long j13 = 4 + j9;
                        int iA3 = iA2 ^ (em.a(j12) << 21);
                        if (iA3 < 0) {
                            j7 = (-2080896) ^ iA3;
                            j11 = j13;
                        } else {
                            j12 = 5 + j9;
                            long jA = (((long) em.a(j13)) << 28) ^ ((long) iA3);
                            if (jA >= 0) {
                                j7 = 266354560 ^ jA;
                            } else {
                                long j14 = 6 + j9;
                                long jA2 = jA ^ (((long) em.a(j12)) << 35);
                                if (jA2 < 0) {
                                    j8 = -34093383808L;
                                } else {
                                    long j15 = 7 + j9;
                                    long jA3 = jA2 ^ (((long) em.a(j14)) << 42);
                                    if (jA3 >= 0) {
                                        j7 = 4363953127296L ^ jA3;
                                    } else {
                                        j14 = 8 + j9;
                                        jA2 = jA3 ^ (((long) em.a(j15)) << 49);
                                        if (jA2 < 0) {
                                            j8 = -558586000294016L;
                                        } else {
                                            j15 = 9 + j9;
                                            long jA4 = (jA2 ^ (((long) em.a(j14)) << 56)) ^ 71499008037633920L;
                                            if (jA4 < 0) {
                                                long j16 = j9 + 10;
                                                if (em.a(j15) >= 0) {
                                                    j7 = jA4;
                                                    j11 = j16;
                                                }
                                            } else {
                                                j7 = jA4;
                                            }
                                        }
                                    }
                                    j11 = j15;
                                }
                                j7 = j8 ^ jA2;
                                j11 = j14;
                            }
                        }
                    }
                    j11 = j12;
                }
                this.f15356n = j11;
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
            long j7 = this.f15359q;
            long j8 = this.f15356n;
            long j9 = iJ;
            if (j9 <= j7 - j8) {
                byte[] bArr = new byte[iJ];
                em.m(j8, bArr, 0L, j9);
                this.f15356n += j9;
                return new v(bArr);
            }
        }
        if (iJ > 0 && iJ <= G()) {
            byte[] bArr2 = new byte[iJ];
            S(bArr2, iJ);
            return new v(bArr2);
        }
        if (iJ == 0) {
            return x.f15339b;
        }
        if (iJ < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final String x() throws IOException {
        int iJ = j();
        if (iJ > 0) {
            long j7 = this.f15359q;
            long j8 = this.f15356n;
            long j9 = iJ;
            if (j9 <= j7 - j8) {
                byte[] bArr = new byte[iJ];
                em.m(j8, bArr, 0L, j9);
                String str = new String(bArr, ca.f15142a);
                this.f15356n += j9;
                return str;
            }
        }
        if (iJ > 0 && iJ <= G()) {
            byte[] bArr2 = new byte[iJ];
            S(bArr2, iJ);
            return new String(bArr2, ca.f15142a);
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
            long j7 = this.f15359q;
            long j8 = this.f15356n;
            long j9 = iJ;
            if (j9 <= j7 - j8) {
                String strG = er.g(this.f15350h, (int) (j8 - this.f15357o), iJ);
                this.f15356n += j9;
                return strG;
            }
        }
        if (iJ >= 0 && iJ <= G()) {
            byte[] bArr = new byte[iJ];
            S(bArr, iJ);
            return er.h(bArr, 0, iJ);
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
        if (this.f15354l != i7) {
            throw new cc("Protocol message end-group tag did not match expected tag.");
        }
    }
}
