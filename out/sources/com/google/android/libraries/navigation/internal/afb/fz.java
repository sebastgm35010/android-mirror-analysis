package com.google.android.libraries.navigation.internal.afb;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class fz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f19550a = new long[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long[] f19551b = new long[0];

    public static void a(long[] jArr, int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.b(jArr.length, i7, i8);
    }

    public static void b(long[] jArr, int i7, int i8, gk gkVar, long[] jArr2) {
        int i9 = i8 - i7;
        if (i9 >= 16) {
            if (jArr2 == null) {
                jArr2 = Arrays.copyOf(jArr, i8);
            }
            int i10 = (i7 + i8) >>> 1;
            b(jArr2, i7, i10, gkVar, jArr);
            b(jArr2, i10, i8, gkVar, jArr);
            if (gkVar.a(jArr2[i10 - 1], jArr2[i10]) <= 0) {
                System.arraycopy(jArr2, i7, jArr, i7, i9);
                return;
            }
            int i11 = i7;
            int i12 = i10;
            while (i7 < i8) {
                if (i12 >= i8 || (i11 < i10 && gkVar.a(jArr2[i11], jArr2[i12]) <= 0)) {
                    jArr[i7] = jArr2[i11];
                    i11++;
                } else {
                    jArr[i7] = jArr2[i12];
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
            long j7 = jArr[i14];
            long j8 = jArr[i13];
            int i15 = i14;
            while (gkVar.a(j7, j8) < 0) {
                jArr[i15] = j8;
                int i16 = i15 - 1;
                if (i7 == i16) {
                    i15 = i16;
                    break;
                } else {
                    long j9 = jArr[i15 - 2];
                    i15 = i16;
                    j8 = j9;
                }
            }
            jArr[i15] = j7;
            i13 = i14;
        }
    }

    public static void c(long[] jArr, int i7, int i8) {
        int iH;
        int iH2;
        int i9 = i8 - i7;
        if (i9 < 16) {
            int i10 = i8 - 1;
            while (i7 < i10) {
                int i11 = i7 + 1;
                int i12 = i7;
                for (int i13 = i11; i13 < i8; i13++) {
                    if (jArr[i13] < jArr[i12]) {
                        i12 = i13;
                    }
                }
                if (i12 != i7) {
                    long j7 = jArr[i7];
                    jArr[i7] = jArr[i12];
                    jArr[i12] = j7;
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
            iH = h(jArr, i7, i7 + i15, i7 + i16);
            iH3 = h(jArr, iH3 - i15, iH3, iH3 + i15);
            iH2 = h(jArr, i14 - i16, i14 - i15, i14);
        } else {
            iH = i7;
            iH2 = i14;
        }
        long j8 = jArr[h(jArr, iH, iH3, iH2)];
        int i17 = i7;
        int i18 = i17;
        int i19 = i14;
        while (true) {
            if (i17 <= i14) {
                int iCompare = Long.compare(jArr[i17], j8);
                if (iCompare <= 0) {
                    if (iCompare == 0) {
                        d(jArr, i18, i17);
                        i18++;
                    }
                    i17++;
                }
            }
            while (i14 >= i17) {
                int iCompare2 = Long.compare(jArr[i14], j8);
                if (iCompare2 < 0) {
                    break;
                }
                if (iCompare2 == 0) {
                    d(jArr, i14, i19);
                    i19--;
                }
                i14--;
            }
            if (i17 > i14) {
                break;
            }
            d(jArr, i17, i14);
            i17++;
            i14--;
        }
        int i20 = i17 - i18;
        int iMin = Math.min(i18 - i7, i20);
        e(jArr, i7, i17 - iMin, iMin);
        int i21 = i19 - i14;
        int iMin2 = Math.min(i21, (i8 - i19) - 1);
        e(jArr, i17, i8 - iMin2, iMin2);
        if (i20 > 1) {
            c(jArr, i7, i20 + i7);
        }
        if (i21 > 1) {
            c(jArr, i8 - i21, i8);
        }
    }

    public static void d(long[] jArr, int i7, int i8) {
        long j7 = jArr[i7];
        jArr[i7] = jArr[i8];
        jArr[i8] = j7;
    }

    public static void e(long[] jArr, int i7, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            d(jArr, i7, i8);
            i7++;
            i8++;
        }
    }

    public static void f(long[] jArr, int i7, gk gkVar) {
        b(jArr, 0, i7, gkVar, null);
    }

    public static void g(long[] jArr, int i7) {
        int i8;
        int i9 = 0;
        if (i7 < 4000) {
            c(jArr, 0, i7);
            return;
        }
        int[] iArr = new int[1786];
        int[] iArr2 = new int[1786];
        int[] iArr3 = new int[1786];
        iArr[0] = 0;
        iArr2[0] = i7;
        iArr3[0] = 0;
        int i10 = 256;
        int[] iArr4 = new int[256];
        int[] iArr5 = new int[256];
        int i11 = 1;
        int i12 = 1;
        while (i12 > 0) {
            i12--;
            int i13 = iArr[i12];
            int i14 = iArr2[i12];
            int i15 = iArr3[i12];
            int i16 = i15 % 8;
            int i17 = i16 == 0 ? 128 : i9;
            int i18 = (7 - i16) * 8;
            int i19 = i14 + i13;
            int i20 = i19;
            while (true) {
                int i21 = i20 - 1;
                if (i20 == i13) {
                    break;
                }
                int i22 = (int) (((jArr[i21] >>> i18) & 255) ^ ((long) i17));
                iArr4[i22] = iArr4[i22] + i11;
                i20 = i21;
                iArr = iArr;
            }
            int[] iArr6 = iArr;
            int i23 = -1;
            int i24 = i13;
            for (int i25 = 0; i25 < i10; i25++) {
                int i26 = iArr4[i25];
                if (i26 != 0) {
                    i23 = i25;
                }
                i24 += i26;
                iArr5[i25] = i24;
            }
            int i27 = i19 - iArr4[i23];
            while (i13 <= i27) {
                int[] iArr7 = iArr3;
                long j7 = i17;
                long j8 = jArr[i13];
                int i28 = i12;
                int i29 = (int) (((j8 >>> i18) & 255) ^ j7);
                if (i13 < i27) {
                    while (true) {
                        int i30 = iArr5[i29] - 1;
                        iArr5[i29] = i30;
                        if (i30 <= i13) {
                            break;
                        }
                        long j9 = jArr[i30];
                        jArr[i30] = j8;
                        i29 = (int) (((j9 >>> i18) & 255) ^ j7);
                        j8 = j9;
                    }
                    jArr[i13] = j8;
                }
                if (i15 < 7) {
                    int i31 = iArr4[i29];
                    i8 = 1;
                    if (i31 > 1) {
                        if (i31 < 1024) {
                            c(jArr, i13, i31 + i13);
                        } else {
                            iArr6[i28] = i13;
                            iArr2[i28] = i31;
                            i12 = i28 + 1;
                            iArr7[i28] = i15 + 1;
                        }
                    }
                    i13 += iArr4[i29];
                    iArr4[i29] = 0;
                    i11 = i8;
                    iArr3 = iArr7;
                    i10 = 256;
                } else {
                    i8 = 1;
                }
                i12 = i28;
                i13 += iArr4[i29];
                iArr4[i29] = 0;
                i11 = i8;
                iArr3 = iArr7;
                i10 = 256;
            }
            i9 = 0;
            iArr = iArr6;
        }
    }

    private static int h(long[] jArr, int i7, int i8, int i9) {
        long j7 = jArr[i7];
        long j8 = jArr[i8];
        int iCompare = Long.compare(j7, j8);
        long j9 = jArr[i9];
        int iCompare2 = Long.compare(j7, j9);
        int iCompare3 = Long.compare(j8, j9);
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
