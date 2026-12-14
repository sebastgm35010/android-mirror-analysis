package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class cb {
    static int a(int i7, int i8) {
        return i7 & (~i8);
    }

    static int b(int i7, int i8, int i9) {
        return (i7 & (~i9)) | (i8 & i9);
    }

    static int c(int i7) {
        return (i7 < 32 ? 4 : 2) * (i7 + 1);
    }

    static int d(Object obj, Object obj2, int i7, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iB = ed.b(obj);
        int i8 = iB & i7;
        int iE = e(obj3, i8);
        if (iE == 0) {
            return -1;
        }
        int iA = a(iB, i7);
        int i9 = -1;
        while (true) {
            int i10 = iE - 1;
            int i11 = iArr[i10];
            int i12 = i11 & i7;
            if (a(i11, i7) == iA && com.google.android.libraries.navigation.internal.ya.am.a(obj, objArr[i10]) && (objArr2 == null || com.google.android.libraries.navigation.internal.ya.am.a(obj2, objArr2[i10]))) {
                if (i9 == -1) {
                    i(obj3, i8, i12);
                } else {
                    iArr[i9] = b(iArr[i9], i12, i7);
                }
                return i10;
            }
            if (i12 == 0) {
                return -1;
            }
            i9 = i10;
            iE = i12;
        }
    }

    static int e(Object obj, int i7) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i7] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i7] : ((int[]) obj)[i7];
    }

    static int f(int i7) {
        return Math.max(4, ed.c(i7 + 1));
    }

    static Object g(int i7) {
        if (i7 < 2 || i7 > 1073741824 || Integer.highestOneBit(i7) != i7) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i7, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i7 <= 256) {
            return new byte[i7];
        }
        return i7 <= 65536 ? new short[i7] : new int[i7];
    }

    static void h(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    static void i(Object obj, int i7, int i8) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i7] = (byte) i8;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i7] = (short) i8;
        } else {
            ((int[]) obj)[i7] = i8;
        }
    }
}
