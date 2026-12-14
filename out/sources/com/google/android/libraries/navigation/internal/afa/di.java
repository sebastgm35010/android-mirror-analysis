package com.google.android.libraries.navigation.internal.afa;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f19189a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f19190b = new int[0];

    public static void a(int[] iArr, int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.b(iArr.length, i7, i8);
    }

    public static void b(int[] iArr, int i7, int i8, dt dtVar, int[] iArr2) {
        int i9 = i8 - i7;
        if (i9 >= 16) {
            if (iArr2 == null) {
                iArr2 = Arrays.copyOf(iArr, i8);
            }
            int i10 = (i7 + i8) >>> 1;
            b(iArr2, i7, i10, dtVar, iArr);
            b(iArr2, i10, i8, dtVar, iArr);
            if (dtVar.a(iArr2[i10 - 1], iArr2[i10]) <= 0) {
                System.arraycopy(iArr2, i7, iArr, i7, i9);
                return;
            }
            int i11 = i7;
            int i12 = i10;
            while (i7 < i8) {
                if (i12 >= i8 || (i11 < i10 && dtVar.a(iArr2[i11], iArr2[i12]) <= 0)) {
                    iArr[i7] = iArr2[i11];
                    i11++;
                } else {
                    iArr[i7] = iArr2[i12];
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
            int i15 = iArr[i14];
            int i16 = iArr[i13];
            int i17 = i14;
            while (dtVar.a(i15, i16) < 0) {
                iArr[i17] = i16;
                int i18 = i17 - 1;
                if (i7 == i18) {
                    i17 = i18;
                    break;
                } else {
                    int i19 = iArr[i17 - 2];
                    i17 = i18;
                    i16 = i19;
                }
            }
            iArr[i17] = i15;
            i13 = i14;
        }
    }

    public static void c(int[] iArr, int i7, int i8) {
        int iH;
        int iH2;
        int i9 = i8 - i7;
        if (i9 < 16) {
            int i10 = i8 - 1;
            while (i7 < i10) {
                int i11 = i7 + 1;
                int i12 = i7;
                for (int i13 = i11; i13 < i8; i13++) {
                    if (iArr[i13] < iArr[i12]) {
                        i12 = i13;
                    }
                }
                if (i12 != i7) {
                    int i14 = iArr[i7];
                    iArr[i7] = iArr[i12];
                    iArr[i12] = i14;
                }
                i7 = i11;
            }
            return;
        }
        int i15 = i8 - 1;
        int iH3 = (i9 >> 1) + i7;
        if (i9 > 128) {
            int i16 = i9 >> 3;
            int i17 = i16 + i16;
            iH = h(iArr, i7, i7 + i16, i7 + i17);
            iH3 = h(iArr, iH3 - i16, iH3, iH3 + i16);
            iH2 = h(iArr, i15 - i17, i15 - i16, i15);
        } else {
            iH = i7;
            iH2 = i15;
        }
        int i18 = iArr[h(iArr, iH, iH3, iH2)];
        int i19 = i7;
        int i20 = i19;
        int i21 = i15;
        while (true) {
            if (i19 <= i15) {
                int iCompare = Integer.compare(iArr[i19], i18);
                if (iCompare <= 0) {
                    if (iCompare == 0) {
                        d(iArr, i20, i19);
                        i20++;
                    }
                    i19++;
                }
            }
            while (i15 >= i19) {
                int iCompare2 = Integer.compare(iArr[i15], i18);
                if (iCompare2 < 0) {
                    break;
                }
                if (iCompare2 == 0) {
                    d(iArr, i15, i21);
                    i21--;
                }
                i15--;
            }
            if (i19 > i15) {
                break;
            }
            d(iArr, i19, i15);
            i19++;
            i15--;
        }
        int i22 = i20 - i7;
        int i23 = i19 - i20;
        int iMin = Math.min(i22, i23);
        e(iArr, i7, i19 - iMin, iMin);
        int i24 = i21 - i15;
        int iMin2 = Math.min(i24, (i8 - i21) - 1);
        e(iArr, i19, i8 - iMin2, iMin2);
        if (i23 > 1) {
            c(iArr, i7, i23 + i7);
        }
        if (i24 > 1) {
            c(iArr, i8 - i24, i8);
        }
    }

    public static void d(int[] iArr, int i7, int i8) {
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
    }

    public static void e(int[] iArr, int i7, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            d(iArr, i7, i8);
            i7++;
            i8++;
        }
    }

    public static void f(int[] iArr, int i7, dt dtVar) {
        b(iArr, 0, i7, dtVar, null);
    }

    public static void g(int[] iArr, int i7) {
        int i8;
        int i9;
        int i10 = 0;
        if (i7 < 2000) {
            c(iArr, 0, i7);
            return;
        }
        int[] iArr2 = new int[766];
        int[] iArr3 = new int[766];
        int[] iArr4 = new int[766];
        iArr2[0] = 0;
        iArr3[0] = i7;
        iArr4[0] = 0;
        int i11 = 256;
        int[] iArr5 = new int[256];
        int[] iArr6 = new int[256];
        int i12 = 1;
        while (i12 > 0) {
            i12--;
            int i13 = iArr2[i12];
            int i14 = iArr3[i12];
            int i15 = iArr4[i12];
            int i16 = i15 % 4;
            int i17 = i16 == 0 ? 128 : i10;
            int i18 = 3 - i16;
            int i19 = i14 + i13;
            int i20 = i19;
            while (true) {
                i8 = i18 * 8;
                int i21 = i20 - 1;
                if (i20 == i13) {
                    break;
                }
                int i22 = ((iArr[i21] >>> i8) & 255) ^ i17;
                iArr5[i22] = iArr5[i22] + 1;
                i20 = i21;
            }
            int i23 = i13;
            int i24 = -1;
            for (int i25 = i10; i25 < i11; i25++) {
                int i26 = iArr5[i25];
                if (i26 != 0) {
                    i24 = i25;
                }
                i23 += i26;
                iArr6[i25] = i23;
            }
            int i27 = i19 - iArr5[i24];
            while (i13 <= i27) {
                int i28 = iArr[i13];
                int i29 = ((i28 >>> i8) & 255) ^ i17;
                if (i13 < i27) {
                    while (true) {
                        int i30 = iArr6[i29] - 1;
                        iArr6[i29] = i30;
                        if (i30 <= i13) {
                            break;
                        }
                        int i31 = iArr[i30];
                        iArr[i30] = i28;
                        i28 = i31;
                        i29 = ((i31 >>> i8) & 255) ^ i17;
                    }
                    iArr[i13] = i28;
                }
                if (i15 < 3 && (i9 = iArr5[i29]) > 1) {
                    if (i9 < 1024) {
                        c(iArr, i13, i9 + i13);
                    } else {
                        iArr2[i12] = i13;
                        iArr3[i12] = i9;
                        iArr4[i12] = i15 + 1;
                        i12++;
                    }
                }
                i13 += iArr5[i29];
                i10 = 0;
                iArr5[i29] = 0;
                i11 = 256;
            }
        }
    }

    private static int h(int[] iArr, int i7, int i8, int i9) {
        int i10 = iArr[i7];
        int i11 = iArr[i8];
        int iCompare = Integer.compare(i10, i11);
        int i12 = iArr[i9];
        int iCompare2 = Integer.compare(i10, i12);
        int iCompare3 = Integer.compare(i11, i12);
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
