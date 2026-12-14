package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;

/* JADX INFO: loaded from: classes5.dex */
final class Nc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f44115a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f44116b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f44117c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f44118d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    static void a(Ic ic) {
        ic.a((byte) -1);
    }

    private static boolean b(int i7) {
        return i7 == -1;
    }

    private static void c(int i7, int i8, Ic ic) {
        for (int i9 = 0; i9 < 7; i9++) {
            int[] iArr = f44115a[i9];
            for (int i10 = 0; i10 < 7; i10++) {
                ic.a(i7 + i10, i8 + i9, iArr[i10]);
            }
        }
    }

    private static void d(Ic ic) {
        int i7 = 8;
        while (i7 < ic.c() - 8) {
            int i8 = i7 + 1;
            int i9 = i8 % 2;
            if (b(ic.a(i7, 6))) {
                ic.a(i7, 6, i9);
            }
            if (b(ic.a(6, i7))) {
                ic.a(6, i7, i9);
            }
            i7 = i8;
        }
    }

    static void a(C0650x c0650x, Pa pa, Ya ya, int i7, Ic ic) throws WriterException {
        a(ic);
        a(ya, ic);
        a(pa, i7, ic);
        b(ya, ic);
        a(c0650x, i7, ic);
    }

    static void b(Ya ya, Ic ic) throws WriterException {
        if (ya.e() < 7) {
            return;
        }
        C0650x c0650x = new C0650x();
        a(ya, c0650x);
        int i7 = 17;
        for (int i8 = 0; i8 < 6; i8++) {
            for (int i9 = 0; i9 < 3; i9++) {
                boolean zA = c0650x.a(i7);
                i7--;
                ic.a(i8, (ic.b() - 11) + i9, zA);
                ic.a((ic.b() - 11) + i9, i8, zA);
            }
        }
    }

    private static void c(Ic ic) throws WriterException {
        int length = f44115a[0].length;
        c(0, 0, ic);
        c(ic.c() - length, 0, ic);
        c(0, ic.c() - length, ic);
        a(0, 7, ic);
        a(ic.c() - 8, 7, ic);
        a(0, ic.c() - 8, ic);
        d(7, 0, ic);
        d(ic.b() - 8, 0, ic);
        d(7, ic.b() - 7, ic);
    }

    static void a(Ya ya, Ic ic) throws WriterException {
        c(ic);
        b(ic);
        c(ya, ic);
        d(ic);
    }

    private static void d(int i7, int i8, Ic ic) throws WriterException {
        for (int i9 = 0; i9 < 7; i9++) {
            int i10 = i8 + i9;
            if (b(ic.a(i7, i10))) {
                ic.a(i7, i10, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    private static void b(Ic ic) throws WriterException {
        if (ic.a(8, ic.b() - 8) != 0) {
            ic.a(8, ic.b() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    static void a(Pa pa, int i7, Ic ic) throws WriterException {
        C0650x c0650x = new C0650x();
        a(pa, i7, c0650x);
        for (int i8 = 0; i8 < c0650x.d(); i8++) {
            boolean zA = c0650x.a((c0650x.d() - 1) - i8);
            int[] iArr = f44118d[i8];
            ic.a(iArr[0], iArr[1], zA);
            if (i8 < 8) {
                ic.a((ic.c() - i8) - 1, 8, zA);
            } else {
                ic.a(8, (ic.b() - 7) + (i8 - 8), zA);
            }
        }
    }

    private static void b(int i7, int i8, Ic ic) {
        for (int i9 = 0; i9 < 5; i9++) {
            int[] iArr = f44116b[i9];
            for (int i10 = 0; i10 < 5; i10++) {
                ic.a(i7 + i10, i8 + i9, iArr[i10]);
            }
        }
    }

    private static void c(Ya ya, Ic ic) {
        if (ya.e() < 2) {
            return;
        }
        int iE = ya.e() - 1;
        int[][] iArr = f44117c;
        if (iE < iArr.length) {
            int[] iArr2 = iArr[iE];
            for (int i7 : iArr2) {
                if (i7 >= 0) {
                    for (int i8 : iArr2) {
                        if (i8 >= 0 && b(ic.a(i8, i7))) {
                            b(i8 - 2, i7 - 2, ic);
                        }
                    }
                }
            }
        }
    }

    static void a(C0650x c0650x, int i7, Ic ic) throws WriterException {
        boolean zA;
        int iC = ic.c() - 1;
        int iB = ic.b() - 1;
        int i8 = 0;
        int i9 = -1;
        while (iC > 0) {
            if (iC == 6) {
                iC--;
            }
            while (iB >= 0 && iB < ic.b()) {
                for (int i10 = 0; i10 < 2; i10++) {
                    int i11 = iC - i10;
                    if (b(ic.a(i11, iB))) {
                        if (i8 < c0650x.d()) {
                            zA = c0650x.a(i8);
                            i8++;
                        } else {
                            zA = false;
                        }
                        if (i7 != -1 && Mc.a(i7, i11, iB)) {
                            zA = !zA;
                        }
                        ic.a(i11, iB, zA);
                    }
                }
                iB += i9;
            }
            i9 = -i9;
            iB += i9;
            iC -= 2;
        }
        if (i8 == c0650x.d()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i8 + '/' + c0650x.d());
    }

    static int a(int i7) {
        return 32 - Integer.numberOfLeadingZeros(i7);
    }

    static int a(int i7, int i8) {
        if (i8 != 0) {
            int iA = a(i8);
            int iA2 = i7 << (iA - 1);
            while (a(iA2) >= iA) {
                iA2 ^= i8 << (a(iA2) - iA);
            }
            return iA2;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    static void a(Pa pa, int i7, C0650x c0650x) throws WriterException {
        if (Oc.a(i7)) {
            int iA = (pa.a() << 3) | i7;
            c0650x.a(iA, 5);
            c0650x.a(a(iA, 1335), 10);
            C0650x c0650x2 = new C0650x();
            c0650x2.a(21522, 15);
            c0650x.b(c0650x2);
            if (c0650x.d() == 15) {
                return;
            }
            throw new WriterException("should not happen but we got: " + c0650x.d());
        }
        throw new WriterException("Invalid mask pattern");
    }

    static void a(Ya ya, C0650x c0650x) throws WriterException {
        c0650x.a(ya.e(), 6);
        c0650x.a(a(ya.e(), 7973), 12);
        if (c0650x.d() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + c0650x.d());
    }

    private static void a(int i7, int i8, Ic ic) throws WriterException {
        for (int i9 = 0; i9 < 8; i9++) {
            int i10 = i7 + i9;
            if (b(ic.a(i10, i8))) {
                ic.a(i10, i8, 0);
            } else {
                throw new WriterException();
            }
        }
    }
}
