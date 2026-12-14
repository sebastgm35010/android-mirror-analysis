package com.google.android.libraries.navigation.internal.adh;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class ab extends ac {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ByteBuffer f15028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f15029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f15030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f15031i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f15032j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15033k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f15035m = Integer.MAX_VALUE;

    public ab(ByteBuffer byteBuffer) {
        this.f15028f = byteBuffer;
        long jG = em.g(byteBuffer);
        this.f15029g = jG;
        this.f15030h = ((long) byteBuffer.limit()) + jG;
        long jPosition = jG + ((long) byteBuffer.position());
        this.f15031i = jPosition;
        this.f15032j = jPosition;
    }

    private final int G(long j7) {
        return (int) (j7 - this.f15029g);
    }

    private final int O() {
        return (int) (this.f15030h - this.f15031i);
    }

    private final void P() {
        long j7 = this.f15030h + ((long) this.f15033k);
        this.f15030h = j7;
        int i7 = (int) (j7 - this.f15032j);
        int i8 = this.f15035m;
        if (i7 <= i8) {
            this.f15033k = 0;
            return;
        }
        int i9 = i7 - i8;
        this.f15033k = i9;
        this.f15030h = j7 - ((long) i9);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final void A(int i7) {
        this.f15035m = i7;
        P();
    }

    public final void B(int i7) throws IOException {
        if (i7 >= 0 && i7 <= O()) {
            this.f15031i += (long) i7;
        } else {
            if (i7 >= 0) {
                throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final boolean C() throws IOException {
        return this.f15031i == this.f15030h;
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
            if (O() < 10) {
                while (i8 < 10) {
                    if (a() < 0) {
                        i8++;
                    }
                }
                throw new cc("CodedInputStream encountered a malformed varint.");
            }
            while (i8 < 10) {
                long j7 = this.f15031i;
                this.f15031i = 1 + j7;
                if (em.a(j7) < 0) {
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

    /* JADX WARN: Bottom block not found for handler: all -> 0x0042 */
    @Override // com.google.android.libraries.navigation.internal.adh.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] F() throws java.io.IOException {
        /*
            r11 = this;
            int r0 = r11.j()
            java.lang.String r1 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            if (r0 < 0) goto L55
            int r2 = r11.O()
            if (r0 > r2) goto L55
            byte[] r2 = new byte[r0]
            long r3 = r11.f15031i
            long r5 = (long) r0
            long r7 = r3 + r5
            java.nio.ByteBuffer r0 = r11.f15028f
            int r9 = r0.position()
            int r10 = r0.limit()
            int r3 = r11.G(r3)     // Catch: java.lang.Throwable -> L42 java.lang.IllegalArgumentException -> L44
            r0.position(r3)     // Catch: java.lang.Throwable -> L42 java.lang.IllegalArgumentException -> L44
            int r3 = r11.G(r7)     // Catch: java.lang.Throwable -> L42 java.lang.IllegalArgumentException -> L44
            r0.limit(r3)     // Catch: java.lang.Throwable -> L42 java.lang.IllegalArgumentException -> L44
            java.nio.ByteBuffer r3 = r11.f15028f     // Catch: java.lang.Throwable -> L42 java.lang.IllegalArgumentException -> L44
            java.nio.ByteBuffer r1 = r3.slice()     // Catch: java.lang.Throwable -> L42 java.lang.IllegalArgumentException -> L44
            r0.position(r9)
            r0.limit(r10)
            r1.get(r2)
            long r0 = r11.f15031i
            long r0 = r0 + r5
            r11.f15031i = r0
            goto L5b
        L42:
            r1 = move-exception
            goto L4e
        L44:
            r2 = move-exception
            com.google.android.libraries.navigation.internal.adh.cc r3 = new com.google.android.libraries.navigation.internal.adh.cc     // Catch: java.lang.Throwable -> L42
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L42
            r3.initCause(r2)     // Catch: java.lang.Throwable -> L42
            throw r3     // Catch: java.lang.Throwable -> L42
        L4e:
            r0.position(r9)
            r0.limit(r10)
            throw r1
        L55:
            if (r0 > 0) goto L64
            if (r0 != 0) goto L5c
            byte[] r2 = com.google.android.libraries.navigation.internal.adh.ca.f15143b
        L5b:
            return r2
        L5c:
            com.google.android.libraries.navigation.internal.adh.cc r0 = new com.google.android.libraries.navigation.internal.adh.cc
            java.lang.String r1 = "CodedInputStream encountered an embedded string or message which claimed to have negative size."
            r0.<init>(r1)
            throw r0
        L64:
            com.google.android.libraries.navigation.internal.adh.cc r0 = new com.google.android.libraries.navigation.internal.adh.cc
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.adh.ab.F():byte[]");
    }

    public final byte a() throws IOException {
        long j7 = this.f15031i;
        if (j7 == this.f15030h) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f15031i = 1 + j7;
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
        return (int) (this.f15031i - this.f15032j);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final int e(int i7) throws cc {
        if (i7 < 0) {
            throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iD = i7 + d();
        int i8 = this.f15035m;
        if (iD > i8) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f15035m = iD;
        P();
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
        long j7 = this.f15031i;
        if (this.f15030h - j7 < 4) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f15031i = 4 + j7;
        int iA = em.a(j7) & 255;
        int iA2 = em.a(1 + j7) & 255;
        int iA3 = em.a(2 + j7) & 255;
        return ((em.a(j7 + 3) & 255) << 24) | (iA2 << 8) | iA | (iA3 << 16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (com.google.android.libraries.navigation.internal.adh.em.a(r3) >= 0) goto L33;
     */
    @Override // com.google.android.libraries.navigation.internal.adh.ac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int j() throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.f15031i
            long r2 = r9.f15030h
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L92
        La:
            r2 = 1
            long r2 = r2 + r0
            byte r4 = com.google.android.libraries.navigation.internal.adh.em.a(r0)
            if (r4 < 0) goto L16
            r9.f15031i = r2
            return r4
        L16:
            long r5 = r9.f15030h
            long r5 = r5 - r2
            r7 = 9
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L92
            r5 = 2
            long r5 = r5 + r0
            byte r2 = com.google.android.libraries.navigation.internal.adh.em.a(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r4
            if (r2 >= 0) goto L2e
            r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L8f
        L2e:
            r3 = 3
            long r3 = r3 + r0
            byte r5 = com.google.android.libraries.navigation.internal.adh.em.a(r5)
            int r5 = r5 << 14
            r2 = r2 ^ r5
            if (r2 < 0) goto L3e
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L3c:
            r5 = r3
            goto L8f
        L3e:
            r5 = 4
            long r5 = r5 + r0
            byte r3 = com.google.android.libraries.navigation.internal.adh.em.a(r3)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L4f
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L8f
        L4f:
            r3 = 5
            long r3 = r3 + r0
            byte r5 = com.google.android.libraries.navigation.internal.adh.em.a(r5)
            int r6 = r5 << 28
            r2 = r2 ^ r6
            r6 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r6
            if (r5 >= 0) goto L8d
            r5 = 6
            long r5 = r5 + r0
            byte r3 = com.google.android.libraries.navigation.internal.adh.em.a(r3)
            if (r3 >= 0) goto L8b
            r3 = 7
            long r3 = r3 + r0
            byte r5 = com.google.android.libraries.navigation.internal.adh.em.a(r5)
            if (r5 >= 0) goto L8d
            r5 = 8
            long r5 = r5 + r0
            byte r3 = com.google.android.libraries.navigation.internal.adh.em.a(r3)
            if (r3 >= 0) goto L8b
            long r3 = r0 + r7
            byte r5 = com.google.android.libraries.navigation.internal.adh.em.a(r5)
            if (r5 >= 0) goto L8d
            r5 = 10
            long r5 = r5 + r0
            byte r0 = com.google.android.libraries.navigation.internal.adh.em.a(r3)
            if (r0 < 0) goto L92
        L8b:
            r0 = r2
            goto L8f
        L8d:
            r0 = r2
            goto L3c
        L8f:
            r9.f15031i = r5
            return r0
        L92:
            long r0 = r9.s()
            int r0 = (int) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.adh.ab.j():int");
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
            this.f15034l = 0;
            return 0;
        }
        int iJ = j();
        this.f15034l = iJ;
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
        long j7 = this.f15031i;
        if (this.f15030h - j7 < 8) {
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f15031i = 8 + j7;
        long jA = em.a(j7);
        long jA2 = em.a(1 + j7);
        long jA3 = em.a(2 + j7);
        long jA4 = em.a(3 + j7);
        long jA5 = em.a(4 + j7);
        return ((((long) em.a(j7 + 7)) & 255) << 56) | (jA & 255) | ((jA2 & 255) << 8) | ((jA3 & 255) << 16) | ((jA4 & 255) << 24) | ((jA5 & 255) << 32) | ((em.a(5 + j7) & 255) << 40) | ((em.a(6 + j7) & 255) << 48);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final long r() throws IOException {
        long j7;
        long j8;
        int i7;
        long j9 = this.f15031i;
        if (this.f15030h != j9) {
            long j10 = 1 + j9;
            byte bA = em.a(j9);
            if (bA >= 0) {
                this.f15031i = j10;
                return bA;
            }
            if (this.f15030h - j10 >= 9) {
                long j11 = 2 + j9;
                int iA = (em.a(j10) << 7) ^ bA;
                if (iA >= 0) {
                    long j12 = 3 + j9;
                    int iA2 = iA ^ (em.a(j11) << 14);
                    if (iA2 < 0) {
                        j11 = 4 + j9;
                        int iA3 = iA2 ^ (em.a(j12) << 21);
                        if (iA3 < 0) {
                            i7 = (-2080896) ^ iA3;
                        } else {
                            j12 = 5 + j9;
                            long jA = (((long) em.a(j11)) << 28) ^ ((long) iA3);
                            if (jA >= 0) {
                                j7 = 266354560 ^ jA;
                            } else {
                                long j13 = 6 + j9;
                                long jA2 = (((long) em.a(j12)) << 35) ^ jA;
                                if (jA2 < 0) {
                                    j8 = -34093383808L;
                                } else {
                                    j11 = j9 + 7;
                                    long jA3 = jA2 ^ (((long) em.a(j13)) << 42);
                                    if (jA3 >= 0) {
                                        j7 = 4363953127296L ^ jA3;
                                    } else {
                                        j13 = 8 + j9;
                                        jA2 = jA3 ^ (((long) em.a(j11)) << 49);
                                        if (jA2 < 0) {
                                            j8 = -558586000294016L;
                                        } else {
                                            j11 = j9 + 9;
                                            long jA4 = (jA2 ^ (((long) em.a(j13)) << 56)) ^ 71499008037633920L;
                                            if (jA4 < 0) {
                                                long j14 = j9 + 10;
                                                if (em.a(j11) >= 0) {
                                                    j11 = j14;
                                                }
                                            }
                                            j7 = jA4;
                                        }
                                    }
                                }
                                j7 = j8 ^ jA2;
                                j11 = j13;
                            }
                        }
                        this.f15031i = j11;
                        return j7;
                    }
                    j7 = iA2 ^ 16256;
                    j11 = j12;
                    this.f15031i = j11;
                    return j7;
                }
                i7 = iA ^ (-128);
                j7 = i7;
                this.f15031i = j11;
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
        if (iJ <= 0 || iJ > O()) {
            if (iJ == 0) {
                return x.f15339b;
            }
            if (iJ < 0) {
                throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[iJ];
        long j7 = iJ;
        em.m(this.f15031i, bArr, 0L, j7);
        this.f15031i += j7;
        return new v(bArr);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final String x() throws IOException {
        int iJ = j();
        if (iJ <= 0 || iJ > O()) {
            if (iJ == 0) {
                return "";
            }
            if (iJ < 0) {
                throw new cc("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new cc("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[iJ];
        long j7 = iJ;
        em.m(this.f15031i, bArr, 0L, j7);
        String str = new String(bArr, ca.f15142a);
        this.f15031i += j7;
        return str;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.ac
    public final String y() throws IOException {
        int iJ = j();
        if (iJ > 0 && iJ <= O()) {
            String strG = er.g(this.f15028f, G(this.f15031i), iJ);
            this.f15031i += (long) iJ;
            return strG;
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
        if (this.f15034l != i7) {
            throw new cc("Protocol message end-group tag did not match expected tag.");
        }
    }
}
