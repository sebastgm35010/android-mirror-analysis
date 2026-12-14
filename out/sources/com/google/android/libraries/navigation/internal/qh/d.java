package com.google.android.libraries.navigation.internal.qh;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static float a(float[] fArr, float f7) {
        int i7 = 0;
        if (f7 <= fArr[0]) {
            return fArr[1];
        }
        int length = fArr.length;
        if (f7 >= fArr[length - 2]) {
            return fArr[length - 1];
        }
        while (true) {
            int length2 = fArr.length;
            if (i7 >= length2 - 2) {
                return fArr[length2 - 1];
            }
            float f8 = fArr[i7];
            float f9 = fArr[i7 + 1];
            int i8 = i7 + 2;
            float f10 = fArr[i8];
            float f11 = fArr[i7 + 3];
            if (f7 >= f8 && f7 <= f10) {
                return f9 + ((f11 - f9) * ((f7 - f8) / (f10 - f8)));
            }
            i7 = i8;
        }
    }

    public static float[] b(int[] iArr, float f7) {
        int length = iArr.length + 1;
        float[] fArr = new float[length + length];
        fArr[0] = 0.0f;
        fArr[1] = 1.0f;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            int i8 = i7 + i7;
            int i9 = i8 + 2;
            fArr[i9] = fArr[i8];
            int i10 = i8 + 1;
            int i11 = i8 + 3;
            fArr[i11] = fArr[i10];
            float f8 = iArr[i7];
            fArr[i9] = fArr[i9] + ((i7 & 1) == 0 ? f8 : f8 * f7);
            fArr[i11] = fArr[i11] + f8;
        }
        return fArr;
    }

    public static final int c(float f7, int i7, int i8) {
        return Math.round(i7 + (i8 * f7));
    }

    public static final int d(float f7, int i7, int i8) {
        return Math.round(i7 + (i8 * f7));
    }

    public static final float e(int i7, int i8, int i9, int i10) {
        return g(i7, i9, i8, i10);
    }

    public static final float f(int i7, int i8, int i9, int i10) {
        return g(i7, i9, i8, i10);
    }

    private static float g(int i7, int i8, int i9, int i10) {
        if (i10 >= i7) {
            return 1.0f;
        }
        float f7 = i8;
        float f8 = i9;
        return ((((float) Math.ceil((((((i7 - i10) + f7) / f7) * f7) + f8) / 4.0f)) * 4.0f) - f8) / f7;
    }
}
