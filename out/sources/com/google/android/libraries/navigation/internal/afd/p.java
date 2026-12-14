package com.google.android.libraries.navigation.internal.afd;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final short[] f20155a = new short[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final short[] f20156b = new short[0];

    public static void a(short[] sArr, int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.b(sArr.length, i7, i8);
    }

    public static void b(short[] sArr, int i7, int i8, x xVar, short[] sArr2) {
        int i9 = i8 - i7;
        if (i9 >= 16) {
            if (sArr2 == null) {
                sArr2 = Arrays.copyOf(sArr, i8);
            }
            int i10 = (i7 + i8) >>> 1;
            b(sArr2, i7, i10, xVar, sArr);
            b(sArr2, i10, i8, xVar, sArr);
            if (xVar.b(sArr2[i10 - 1], sArr2[i10]) <= 0) {
                System.arraycopy(sArr2, i7, sArr, i7, i9);
                return;
            }
            int i11 = i7;
            int i12 = i10;
            while (i7 < i8) {
                if (i12 >= i8 || (i11 < i10 && xVar.b(sArr2[i11], sArr2[i12]) <= 0)) {
                    sArr[i7] = sArr2[i11];
                    i11++;
                } else {
                    sArr[i7] = sArr2[i12];
                    i12++;
                }
                i7++;
            }
            return;
        }
        int i13 = i7;
        while (true) {
            int i14 = i13 + 1;
            if (i14 >= i8) {
                return;
            }
            short s6 = sArr[i14];
            short s7 = sArr[i13];
            int i15 = i14;
            while (xVar.b(s6, s7) < 0) {
                sArr[i15] = s7;
                int i16 = i15 - 1;
                if (i7 == i16) {
                    i15 = i16;
                    break;
                } else {
                    short s8 = sArr[i15 - 2];
                    i15 = i16;
                    s7 = s8;
                }
            }
            sArr[i15] = s6;
            i13 = i14;
        }
    }

    public static void c(short[] sArr, int i7, int i8) {
        int iH;
        int iH2;
        int i9 = i8 - i7;
        if (i9 < 16) {
            int i10 = i8 - 1;
            while (i7 < i10) {
                int i11 = i7 + 1;
                int i12 = i7;
                for (int i13 = i11; i13 < i8; i13++) {
                    if (sArr[i13] < sArr[i12]) {
                        i12 = i13;
                    }
                }
                if (i12 != i7) {
                    short s6 = sArr[i7];
                    sArr[i7] = sArr[i12];
                    sArr[i12] = s6;
                }
                i7 = i11;
            }
            return;
        }
        int i14 = i8 - 1;
        int iH3 = (i9 >> 1) + i7;
        if (i9 > 128) {
            int i15 = i9 >> 3;
            int i16 = i15 + i15;
            iH = h(sArr, i7, i7 + i15, i7 + i16);
            iH3 = h(sArr, iH3 - i15, iH3, iH3 + i15);
            iH2 = h(sArr, i14 - i16, i14 - i15, i14);
        } else {
            iH = i7;
            iH2 = i14;
        }
        short s7 = sArr[h(sArr, iH, iH3, iH2)];
        int i17 = i7;
        int i18 = i17;
        int i19 = i14;
        while (true) {
            if (i17 <= i14) {
                int iCompare = Short.compare(sArr[i17], s7);
                if (iCompare <= 0) {
                    if (iCompare == 0) {
                        d(sArr, i18, i17);
                        i18++;
                    }
                    i17++;
                }
            }
            while (i14 >= i17) {
                int iCompare2 = Short.compare(sArr[i14], s7);
                if (iCompare2 < 0) {
                    break;
                }
                if (iCompare2 == 0) {
                    d(sArr, i14, i19);
                    i19--;
                }
                i14--;
            }
            if (i17 > i14) {
                break;
            }
            d(sArr, i17, i14);
            i17++;
            i14--;
        }
        int i20 = i18 - i7;
        int i21 = i17 - i18;
        int iMin = Math.min(i20, i21);
        e(sArr, i7, i17 - iMin, iMin);
        int i22 = i19 - i14;
        int iMin2 = Math.min(i22, (i8 - i19) - 1);
        e(sArr, i17, i8 - iMin2, iMin2);
        if (i21 > 1) {
            c(sArr, i7, i21 + i7);
        }
        if (i22 > 1) {
            c(sArr, i8 - i22, i8);
        }
    }

    public static void d(short[] sArr, int i7, int i8) {
        short s6 = sArr[i7];
        sArr[i7] = sArr[i8];
        sArr[i8] = s6;
    }

    public static void e(short[] sArr, int i7, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            d(sArr, i7, i8);
            i7++;
            i8++;
        }
    }

    public static void f(short[] sArr, int i7, x xVar) {
        b(sArr, 0, i7, xVar, null);
    }

    public static void g(short[] sArr, int i7) {
        int i8;
        char c7;
        int i9;
        int i10 = 0;
        if (i7 < 1000) {
            c(sArr, 0, i7);
            return;
        }
        if (i7 < 1024) {
            c(sArr, 0, i7);
            return;
        }
        int i11 = 256;
        int[] iArr = new int[256];
        int[] iArr2 = new int[256];
        int[] iArr3 = new int[256];
        iArr[0] = 0;
        iArr2[0] = i7;
        iArr3[0] = 0;
        int[] iArr4 = new int[256];
        int[] iArr5 = new int[256];
        int i12 = 1;
        while (i12 > 0) {
            i12--;
            int i13 = iArr[i12];
            int i14 = iArr2[i12];
            int i15 = iArr3[i12];
            int i16 = i15 % 2;
            int i17 = i16 == 0 ? 128 : i10;
            int i18 = 1 - i16;
            int i19 = i14 + i13;
            int i20 = i19;
            while (true) {
                i8 = i18 * 8;
                int i21 = i20 - 1;
                if (i20 == i13) {
                    break;
                }
                int i22 = ((sArr[i21] >>> i8) & 255) ^ i17;
                iArr4[i22] = iArr4[i22] + 1;
                i20 = i21;
            }
            int i23 = -1;
            int i24 = i13;
            for (int i25 = 0; i25 < i11; i25++) {
                int i26 = iArr4[i25];
                if (i26 != 0) {
                    i23 = i25;
                }
                i24 += i26;
                iArr5[i25] = i24;
            }
            int i27 = i19 - iArr4[i23];
            while (i13 <= i27) {
                short s6 = sArr[i13];
                int i28 = ((s6 >>> i8) & 255) ^ i17;
                if (i13 < i27) {
                    while (true) {
                        int i29 = iArr5[i28] - 1;
                        iArr5[i28] = i29;
                        if (i29 <= i13) {
                            break;
                        }
                        short s7 = sArr[i29];
                        sArr[i29] = s6;
                        s6 = s7;
                        i28 = ((s7 >>> i8) & 255) ^ i17;
                    }
                    sArr[i13] = s6;
                }
                if (i15 > 0 || (i9 = iArr4[i28]) <= 1) {
                    c7 = 1024;
                } else {
                    c7 = 1024;
                    if (i9 < 1024) {
                        c(sArr, i13, i9 + i13);
                    } else {
                        iArr[i12] = i13;
                        iArr2[i12] = i9;
                        iArr3[i12] = i15 + 1;
                        i12++;
                    }
                }
                i13 += iArr4[i28];
                iArr4[i28] = 0;
                i11 = 256;
            }
            i10 = 0;
        }
    }

    private static int h(short[] sArr, int i7, int i8, int i9) {
        short s6 = sArr[i7];
        short s7 = sArr[i8];
        int iCompare = Short.compare(s6, s7);
        short s8 = sArr[i9];
        int iCompare2 = Short.compare(s6, s8);
        int iCompare3 = Short.compare(s7, s8);
        if (iCompare < 0) {
            if (iCompare3 >= 0) {
                return iCompare2 >= 0 ? i7 : i9;
            }
        } else if (iCompare3 <= 0) {
            return iCompare2 <= 0 ? i7 : i9;
        }
        return i8;
    }
}
