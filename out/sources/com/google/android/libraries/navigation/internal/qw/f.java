package com.google.android.libraries.navigation.internal.qw;

import android.opengl.Matrix;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f33916a = new float[16];

    public static float a(float f7, float f8, float f9) {
        return (float) Math.sqrt((f7 * f7) + (f8 * f8) + (f9 * f9));
    }

    public static void b(float[] fArr, float[] fArr2) {
        Matrix.invertM(fArr, 0, fArr2, 0);
    }

    public static void c(float[] fArr, float[] fArr2, float[] fArr3) {
        if (fArr != fArr3) {
            d(fArr, fArr2, fArr3);
            return;
        }
        if (fArr == fArr2) {
            float[] fArr4 = f33916a;
            synchronized (fArr4) {
                d(fArr4, fArr2, fArr3);
                System.arraycopy(fArr4, 0, fArr, 0, 16);
            }
            return;
        }
        for (int i7 = 0; i7 < 4; i7++) {
            int i8 = i7 * 4;
            float f7 = fArr[i8];
            float f8 = fArr[i8 + 1];
            float f9 = fArr[i8 + 2];
            float f10 = fArr[i8 + 3];
            for (int i9 = 0; i9 < 4; i9++) {
                fArr[i8 + i9] = (fArr2[i9] * f7) + (fArr2[i9 + 4] * f8) + (fArr2[i9 + 8] * f9) + (fArr2[i9 + 12] * f10);
            }
        }
    }

    public static void d(float[] fArr, float[] fArr2, float[] fArr3) {
        for (int i7 = 0; i7 < 4; i7++) {
            float f7 = fArr2[i7];
            float f8 = fArr2[i7 + 4];
            float f9 = fArr2[i7 + 8];
            float f10 = fArr2[i7 + 12];
            for (int i8 = 0; i8 < 4; i8++) {
                int i9 = i8 * 4;
                fArr[i9 + i7] = (fArr3[i9] * f7) + (fArr3[i9 + 1] * f8) + (fArr3[i9 + 2] * f9) + (fArr3[i9 + 3] * f10);
            }
        }
    }

    public static void e(float[] fArr, int i7, float[] fArr2, float[] fArr3) {
        float f7 = fArr2[0];
        float f8 = fArr3[0];
        float f9 = f7 * f8;
        float f10 = fArr2[4];
        float f11 = fArr3[1];
        float f12 = f10 * f11;
        float f13 = fArr2[8];
        float f14 = fArr3[2];
        float f15 = f13 * f14;
        float f16 = fArr2[12];
        float f17 = fArr3[3];
        float f18 = fArr2[1] * f8;
        float f19 = fArr2[5] * f11;
        float f20 = fArr2[9] * f14;
        float f21 = fArr2[13] * f17;
        float f22 = fArr2[2] * f8;
        float f23 = fArr2[6] * f11;
        float f24 = fArr2[10] * f14;
        float f25 = fArr2[14] * f17;
        float f26 = fArr2[3] * f8;
        float f27 = fArr2[7] * f11;
        float f28 = fArr2[11] * f14;
        float f29 = fArr2[15] * f17;
        fArr[i7] = f9 + f12 + f15 + (f16 * f17);
        fArr[i7 + 1] = f18 + f19 + f20 + f21;
        fArr[i7 + 2] = f22 + f23 + f24 + f25;
        fArr[i7 + 3] = f26 + f27 + f28 + f29;
    }

    public static void f(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }

    public static void g(float[] fArr, float f7, float f8, float f9) {
        Matrix.translateM(fArr, 0, f7, f8, f9);
    }
}
