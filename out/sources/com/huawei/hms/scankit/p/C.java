package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: loaded from: classes5.dex */
final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0654y f43981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0654y f43982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K f43983c;

    C(C0654y c0654y) throws C0546a {
        int iB = c0654y.b();
        if (iB < 8 || iB > 144 || (iB & 1) != 0) {
            throw C0546a.a();
        }
        this.f43983c = b(c0654y);
        C0654y c0654yA = a(c0654y);
        this.f43981a = c0654yA;
        this.f43982b = new C0654y(c0654yA.d(), c0654yA.b());
    }

    private static K b(C0654y c0654y) throws C0546a {
        return K.a(c0654y.b(), c0654y.d());
    }

    private int c(int i7, int i8) {
        int i9 = i7 - 1;
        int i10 = (a(i9, 0, i7, i8) ? 1 : 0) << 1;
        int i11 = i8 - 1;
        if (a(i9, i11, i7, i8)) {
            i10 |= 1;
        }
        int i12 = i10 << 1;
        int i13 = i8 - 3;
        if (a(0, i13, i7, i8)) {
            i12 |= 1;
        }
        int i14 = i12 << 1;
        int i15 = i8 - 2;
        if (a(0, i15, i7, i8)) {
            i14 |= 1;
        }
        int i16 = i14 << 1;
        if (a(0, i11, i7, i8)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        if (a(1, i13, i7, i8)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        if (a(1, i15, i7, i8)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        return a(1, i11, i7, i8) ? i19 | 1 : i19;
    }

    private int d(int i7, int i8) {
        int i9 = (a(i7 + (-3), 0, i7, i8) ? 1 : 0) << 1;
        if (a(i7 - 2, 0, i7, i8)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (a(i7 - 1, 0, i7, i8)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (a(0, i8 - 2, i7, i8)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        int i13 = i8 - 1;
        if (a(0, i13, i7, i8)) {
            i12 |= 1;
        }
        int i14 = i12 << 1;
        if (a(1, i13, i7, i8)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (a(2, i13, i7, i8)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        return a(3, i13, i7, i8) ? i16 | 1 : i16;
    }

    K a() {
        return this.f43983c;
    }

    private int[] a(int i7, int i8, int i9, int i10, byte[] bArr, int i11) {
        while (true) {
            if (i7 < i8 && i9 >= 0 && !this.f43982b.b(i9, i7)) {
                bArr[i11] = (byte) b(i7, i9, i8, i10);
                i11++;
            }
            int i12 = i7 - 2;
            int i13 = i9 + 2;
            if (i12 < 0 || i13 >= i10) {
                break;
            }
            i7 = i12;
            i9 = i13;
        }
        int i14 = i7 - 1;
        int i15 = i9 + 5;
        while (true) {
            if (i14 >= 0 && i15 < i10 && !this.f43982b.b(i15, i14)) {
                bArr[i11] = (byte) b(i14, i15, i8, i10);
                i11++;
            }
            int i16 = i14 + 2;
            int i17 = i15 - 2;
            if (i16 >= i8 || i17 < 0) {
                break;
            }
            i14 = i16;
            i15 = i17;
        }
        return new int[]{i14 + 5, i15 - 1, i11};
    }

    byte[] b() throws C0546a {
        byte[] bArr = new byte[this.f43983c.f()];
        int iB = this.f43981a.b();
        int iD = this.f43981a.d();
        int i7 = 0;
        int i8 = 0;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        int i9 = 4;
        while (true) {
            if (i9 == iB && i7 == 0 && !z6) {
                bArr[i8] = (byte) a(iB, iD);
                i9 -= 2;
                i7 += 2;
                i8++;
                z6 = true;
            } else {
                int i10 = iB - 2;
                if (i9 == i10 && i7 == 0 && (iD & 3) != 0 && !z7) {
                    bArr[i8] = (byte) b(iB, iD);
                    i9 -= 2;
                    i7 += 2;
                    i8++;
                    z7 = true;
                } else if (i9 == iB + 4 && i7 == 2 && (iD & 7) == 0 && !z8) {
                    bArr[i8] = (byte) c(iB, iD);
                    i9 -= 2;
                    i7 += 2;
                    i8++;
                    z8 = true;
                } else if (i9 == i10 && i7 == 0 && (iD & 7) == 4 && !z9) {
                    bArr[i8] = (byte) d(iB, iD);
                    i9 -= 2;
                    i7 += 2;
                    i8++;
                    z9 = true;
                } else {
                    int[] iArrA = a(i9, iB, i7, iD, bArr, i8);
                    i9 = iArrA[0];
                    int i11 = iArrA[1];
                    i8 = iArrA[2];
                    i7 = i11;
                }
            }
            if (i9 >= iB && i7 >= iD) {
                break;
            }
        }
        if (i8 == this.f43983c.f()) {
            return bArr;
        }
        throw C0546a.a();
    }

    private boolean a(int i7, int i8, int i9, int i10) {
        if (i7 < 0) {
            i7 += i9;
            i8 += 4 - ((i9 + 4) & 7);
        }
        if (i8 < 0) {
            i8 += i10;
            i7 += 4 - ((i10 + 4) & 7);
        }
        this.f43982b.c(i8, i7);
        return this.f43981a.b(i8, i7);
    }

    private int a(int i7, int i8) {
        int i9 = i7 - 1;
        int i10 = (a(i9, 0, i7, i8) ? 1 : 0) << 1;
        if (a(i9, 1, i7, i8)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (a(i9, 2, i7, i8)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (a(0, i8 - 2, i7, i8)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        int i14 = i8 - 1;
        if (a(0, i14, i7, i8)) {
            i13 |= 1;
        }
        int i15 = i13 << 1;
        if (a(1, i14, i7, i8)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (a(2, i14, i7, i8)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        return a(3, i14, i7, i8) ? i17 | 1 : i17;
    }

    private C0654y a(C0654y c0654y) {
        int iE = this.f43983c.e();
        int iD = this.f43983c.d();
        if (c0654y.b() == iE) {
            int iB = this.f43983c.b();
            int iA = this.f43983c.a();
            int i7 = iE / iB;
            int i8 = iD / iA;
            C0654y c0654y2 = new C0654y(i8 * iA, i7 * iB);
            for (int i9 = 0; i9 < i7; i9++) {
                int i10 = i9 * iB;
                for (int i11 = 0; i11 < i8; i11++) {
                    int i12 = i11 * iA;
                    for (int i13 = 0; i13 < iB; i13++) {
                        int i14 = ((iB + 2) * i9) + 1 + i13;
                        int i15 = i10 + i13;
                        for (int i16 = 0; i16 < iA; i16++) {
                            if (c0654y.b(((iA + 2) * i11) + 1 + i16, i14)) {
                                c0654y2.c(i12 + i16, i15);
                            }
                        }
                    }
                }
            }
            return c0654y2;
        }
        throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
    }

    private int b(int i7, int i8, int i9, int i10) {
        int i11 = i7 - 2;
        int i12 = i8 - 2;
        int i13 = (a(i11, i12, i9, i10) ? 1 : 0) << 1;
        int i14 = i8 - 1;
        if (a(i11, i14, i9, i10)) {
            i13 |= 1;
        }
        int i15 = i13 << 1;
        int i16 = i7 - 1;
        if (a(i16, i12, i9, i10)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        if (a(i16, i14, i9, i10)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        if (a(i16, i8, i9, i10)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        if (a(i7, i12, i9, i10)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        if (a(i7, i14, i9, i10)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        return a(i7, i8, i9, i10) ? i21 | 1 : i21;
    }

    private int b(int i7, int i8) {
        int i9 = (a(i7 + (-3), 0, i7, i8) ? 1 : 0) << 1;
        if (a(i7 - 2, 0, i7, i8)) {
            i9 |= 1;
        }
        int i10 = i9 << 1;
        if (a(i7 - 1, 0, i7, i8)) {
            i10 |= 1;
        }
        int i11 = i10 << 1;
        if (a(0, i8 - 4, i7, i8)) {
            i11 |= 1;
        }
        int i12 = i11 << 1;
        if (a(0, i8 - 3, i7, i8)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (a(0, i8 - 2, i7, i8)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        int i15 = i8 - 1;
        if (a(0, i15, i7, i8)) {
            i14 |= 1;
        }
        int i16 = i14 << 1;
        return a(1, i15, i7, i8) ? i16 | 1 : i16;
    }
}
