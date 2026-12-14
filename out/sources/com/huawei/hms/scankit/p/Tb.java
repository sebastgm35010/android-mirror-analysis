package com.huawei.hms.scankit.p;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class Tb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44223a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static int a(int i7, boolean z6) {
        return ((z6 ? 88 : 112) + (i7 * 16)) * i7;
    }

    private static C0650x b(C0650x c0650x, int i7, int i8) {
        int iD = c0650x.d() / i8;
        com.huawei.hms.scankit.aiscan.common.v vVar = new com.huawei.hms.scankit.aiscan.common.v(a(i8));
        int i9 = i7 / i8;
        int[] iArrA = a(c0650x, i8, i9);
        vVar.a(iArrA, i9 - iD);
        C0650x c0650x2 = new C0650x();
        c0650x2.a(0, i7 % i8);
        for (int i10 : iArrA) {
            c0650x2.a(i10, i8);
        }
        return c0650x2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Rb a(byte[] bArr, int i7, int i8) {
        C0650x c0650xA;
        int i9;
        boolean z6;
        int iAbs;
        int iA;
        int i10;
        C0650x c0650xA2 = new Ub(bArr).a();
        int iD = ((c0650xA2.d() * i7) / 100) + 11;
        int iD2 = c0650xA2.d() + iD;
        int i11 = 4;
        int i12 = 0;
        if (i8 != 0) {
            boolean z7 = i8 < 0;
            iAbs = Math.abs(i8);
            if (iAbs > (z7 ? 4 : 32)) {
                throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Illegal value %s for layers", Integer.valueOf(i8)));
            }
            iA = a(iAbs, z7);
            i9 = f44223a[iAbs];
            int i13 = iA - (iA % i9);
            c0650xA = a(c0650xA2, i9);
            z6 = z7;
            if (c0650xA.d() + iD > i13) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z7) {
                z6 = z7;
                if (c0650xA.d() > i9 * 64) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            }
        } else {
            C0650x c0650xA3 = null;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                if (i14 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z8 = i14 <= 3 ? 1 : i12;
                int i16 = z8 != 0 ? i14 + 1 : i14;
                int iA2 = a(i16, z8);
                if (iD2 <= iA2) {
                    if (c0650xA3 == null || i15 != f44223a[i16]) {
                        int i17 = f44223a[i16];
                        i15 = i17;
                        c0650xA3 = a(c0650xA2, i17);
                    }
                    int i18 = iA2 - (iA2 % i15);
                    if ((z8 == 0 || c0650xA3.d() <= i15 * 64) && c0650xA3.d() + iD <= i18) {
                        c0650xA = c0650xA3;
                        i9 = i15;
                        z6 = z8;
                        iAbs = i16;
                        iA = iA2;
                        break;
                    }
                }
                i14++;
                i11 = 4;
                i12 = 0;
            }
        }
        C0650x c0650xB = b(c0650xA, iA, i9);
        int iD3 = c0650xA.d() / i9;
        C0650x c0650xA4 = a(z6, iAbs, iD3);
        int i19 = (z6 ? 11 : 14) + (iAbs * 4);
        int[] iArr = new int[i19];
        int i20 = 2;
        if (z6) {
            for (int i21 = i12; i21 < i19; i21++) {
                iArr[i21] = i21;
            }
            i10 = i19;
        } else {
            int i22 = i19 / 2;
            i10 = i19 + 1 + (((i22 - 1) / 15) * 2);
            int i23 = i10 / 2;
            for (int i24 = i12; i24 < i22; i24++) {
                int i25 = (i24 / 15) + i24;
                iArr[(i22 - i24) - 1] = (i23 - i25) - 1;
                iArr[i22 + i24] = i25 + i23 + 1;
            }
        }
        C0654y c0654y = new C0654y(i10);
        int i26 = i12;
        int i27 = i26;
        while (i26 < iAbs) {
            int i28 = ((iAbs - i26) * i11) + (z6 ? 9 : 12);
            int i29 = i12;
            while (i29 < i28) {
                int i30 = i29 * 2;
                while (i12 < i20) {
                    if (c0650xB.a(i27 + i30 + i12)) {
                        int i31 = i26 * 2;
                        c0654y.c(iArr[i31 + i12], iArr[i31 + i29]);
                    }
                    if (c0650xB.a((i28 * 2) + i27 + i30 + i12)) {
                        int i32 = i26 * 2;
                        c0654y.c(iArr[i32 + i29], iArr[((i19 - 1) - i32) - i12]);
                    }
                    if (c0650xB.a((i28 * 4) + i27 + i30 + i12)) {
                        int i33 = (i19 - 1) - (i26 * 2);
                        c0654y.c(iArr[i33 - i12], iArr[i33 - i29]);
                    }
                    if (c0650xB.a((i28 * 6) + i27 + i30 + i12)) {
                        int i34 = i26 * 2;
                        c0654y.c(iArr[((i19 - 1) - i34) - i29], iArr[i34 + i12]);
                    }
                    i12++;
                    i20 = 2;
                }
                i29++;
                i12 = 0;
                i20 = 2;
            }
            i27 += i28 * 8;
            i26++;
            i11 = 4;
            i12 = 0;
            i20 = 2;
        }
        a(c0654y, z6, i10, c0650xA4);
        if (z6) {
            a(c0654y, i10 / 2, 5);
        } else {
            int i35 = i10 / 2;
            a(c0654y, i35, 7);
            int i36 = 0;
            int i37 = 0;
            while (i36 < (i19 / 2) - 1) {
                for (int i38 = i35 & 1; i38 < i10; i38 += 2) {
                    int i39 = i35 - i37;
                    c0654y.c(i39, i38);
                    int i40 = i35 + i37;
                    c0654y.c(i40, i38);
                    c0654y.c(i38, i39);
                    c0654y.c(i38, i40);
                }
                i36 += 15;
                i37 += 16;
            }
        }
        Rb rb = new Rb();
        rb.a(z6);
        rb.c(i10);
        rb.b(iAbs);
        rb.a(iD3);
        rb.a(c0654y);
        return rb;
    }

    private static void a(C0654y c0654y, int i7, int i8) {
        for (int i9 = 0; i9 < i8; i9 += 2) {
            int i10 = i7 - i9;
            int i11 = i10;
            while (true) {
                int i12 = i7 + i9;
                if (i11 <= i12) {
                    c0654y.c(i11, i10);
                    c0654y.c(i11, i12);
                    c0654y.c(i10, i11);
                    c0654y.c(i12, i11);
                    i11++;
                }
            }
        }
        int i13 = i7 - i8;
        c0654y.c(i13, i13);
        int i14 = i13 + 1;
        c0654y.c(i14, i13);
        c0654y.c(i13, i14);
        int i15 = i7 + i8;
        c0654y.c(i15, i13);
        c0654y.c(i15, i14);
        c0654y.c(i15, i15 - 1);
    }

    static C0650x a(boolean z6, int i7, int i8) {
        C0650x c0650x = new C0650x();
        if (z6) {
            c0650x.a(i7 - 1, 2);
            c0650x.a(i8 - 1, 6);
            return b(c0650x, 28, 4);
        }
        c0650x.a(i7 - 1, 5);
        c0650x.a(i8 - 1, 11);
        return b(c0650x, 40, 4);
    }

    private static void a(C0654y c0654y, boolean z6, int i7, C0650x c0650x) {
        int i8 = i7 / 2;
        int i9 = 0;
        if (z6) {
            while (i9 < 7) {
                int i10 = (i8 - 3) + i9;
                if (c0650x.a(i9)) {
                    c0654y.c(i10, i8 - 5);
                }
                if (c0650x.a(i9 + 7)) {
                    c0654y.c(i8 + 5, i10);
                }
                if (c0650x.a(20 - i9)) {
                    c0654y.c(i10, i8 + 5);
                }
                if (c0650x.a(27 - i9)) {
                    c0654y.c(i8 - 5, i10);
                }
                i9++;
            }
            return;
        }
        while (i9 < 10) {
            int i11 = (i8 - 5) + i9 + (i9 / 5);
            if (c0650x.a(i9)) {
                c0654y.c(i11, i8 - 7);
            }
            if (c0650x.a(i9 + 10)) {
                c0654y.c(i8 + 7, i11);
            }
            if (c0650x.a(29 - i9)) {
                c0654y.c(i11, i8 + 7);
            }
            if (c0650x.a(39 - i9)) {
                c0654y.c(i8 - 7, i11);
            }
            i9++;
        }
    }

    private static int[] a(C0650x c0650x, int i7, int i8) {
        int[] iArr = new int[i8];
        int iD = c0650x.d() / i7;
        for (int i9 = 0; i9 < iD; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                i10 |= c0650x.a((i9 * i7) + i11) ? 1 << ((i7 - i11) - 1) : 0;
            }
            iArr[i9] = i10;
        }
        return iArr;
    }

    private static com.huawei.hms.scankit.aiscan.common.h a(int i7) {
        if (i7 == 4) {
            return com.huawei.hms.scankit.aiscan.common.h.f43743d;
        }
        if (i7 == 6) {
            return com.huawei.hms.scankit.aiscan.common.h.f43742c;
        }
        if (i7 == 8) {
            return com.huawei.hms.scankit.aiscan.common.h.f43746g;
        }
        if (i7 == 10) {
            return com.huawei.hms.scankit.aiscan.common.h.f43741b;
        }
        if (i7 == 12) {
            return com.huawei.hms.scankit.aiscan.common.h.f43740a;
        }
        throw new IllegalArgumentException("Unsupported word size " + i7);
    }

    static C0650x a(C0650x c0650x, int i7) {
        C0650x c0650x2 = new C0650x();
        int iD = c0650x.d();
        int i8 = (1 << i7) - 2;
        int i9 = 0;
        while (i9 < iD) {
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                int i12 = i9 + i11;
                if (i12 >= iD || c0650x.a(i12)) {
                    i10 |= 1 << ((i7 - 1) - i11);
                }
            }
            int i13 = i10 & i8;
            if (i13 == i8) {
                c0650x2.a(i13, i7);
            } else {
                if (i13 == 0) {
                    c0650x2.a(i10 | 1, i7);
                } else {
                    c0650x2.a(i10, i7);
                }
                i9 += i7;
            }
            i9--;
            i9 += i7;
        }
        return c0650x2;
    }
}
