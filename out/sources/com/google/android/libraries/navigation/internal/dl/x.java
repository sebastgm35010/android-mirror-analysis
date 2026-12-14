package com.google.android.libraries.navigation.internal.dl;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f22879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22881d;

    public x() {
        this.f22878a = 0.0f;
        this.f22879b = 0.0f;
        this.f22880c = 0.0f;
        this.f22881d = 1.0f;
    }

    public final float a(x xVar) {
        float f7 = this.f22878a * xVar.f22878a;
        float f8 = this.f22879b * xVar.f22879b;
        return f7 + f8 + (this.f22880c * xVar.f22880c) + (this.f22881d * xVar.f22881d);
    }

    public final void b(float[] fArr) {
        float f7 = this.f22878a;
        float f8 = f7 + f7;
        float f9 = this.f22879b;
        float f10 = f9 + f9;
        float f11 = this.f22880c;
        float f12 = f11 + f11;
        float f13 = this.f22881d;
        float f14 = f13 * f8;
        float f15 = f13 * f10;
        float f16 = f13 * f12;
        float f17 = f8 * f7;
        float f18 = f7 * f10;
        float f19 = f7 * f12;
        float f20 = f10 * f9;
        float f21 = f9 * f12;
        float f22 = f11 * f12;
        fArr[0] = 1.0f - (f20 + f22);
        fArr[1] = f18 - f16;
        fArr[2] = f19 + f15;
        fArr[3] = f18 + f16;
        fArr[4] = 1.0f - (f22 + f17);
        fArr[5] = f21 - f14;
        fArr[6] = f19 - f15;
        fArr[7] = f21 + f14;
        fArr[8] = 1.0f - (f17 + f20);
    }

    public final void c(float[] fArr, float f7) {
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = fArr[2];
        float fSqrt = (float) Math.sqrt((f8 * f8) + (f9 * f9) + (f10 * f10));
        float f11 = f7 * fSqrt;
        float fSin = ((double) fSqrt) > 1.0E-10d ? ((float) Math.sin(f11 / 2.0f)) / fSqrt : 0.0f;
        this.f22878a = f8 * fSin;
        this.f22879b = f9 * fSin;
        this.f22880c = f10 * fSin;
        this.f22881d = (float) Math.cos(f11 / 2.0f);
    }

    public final void d(float[] fArr) {
        float f7 = fArr[0];
        float f8 = fArr[4];
        float f9 = fArr[8];
        float f10 = f7 + f8 + f9;
        if (f10 > 1.0E-6f) {
            double dSqrt = Math.sqrt(f10 + 1.0f);
            float f11 = (float) (dSqrt + dSqrt);
            this.f22881d = 0.25f * f11;
            this.f22878a = (fArr[7] - fArr[5]) / f11;
            this.f22879b = (fArr[2] - fArr[6]) / f11;
            this.f22880c = (fArr[3] - fArr[1]) / f11;
            return;
        }
        if (f7 > f8 && f7 > f9) {
            double dSqrt2 = Math.sqrt(((f7 + 1.0f) - f8) - f9);
            float f12 = (float) (dSqrt2 + dSqrt2);
            this.f22881d = (fArr[7] - fArr[5]) / f12;
            this.f22878a = 0.25f * f12;
            this.f22879b = (fArr[3] + fArr[1]) / f12;
            this.f22880c = (fArr[2] + fArr[6]) / f12;
            return;
        }
        if (f8 > f9) {
            double dSqrt3 = Math.sqrt(((f8 + 1.0f) - f7) - f9);
            float f13 = (float) (dSqrt3 + dSqrt3);
            this.f22881d = (fArr[2] - fArr[6]) / f13;
            this.f22878a = (fArr[3] + fArr[1]) / f13;
            this.f22879b = 0.25f * f13;
            this.f22880c = (fArr[7] + fArr[5]) / f13;
            return;
        }
        double dSqrt4 = Math.sqrt(((f9 + 1.0f) - f7) - f8);
        float f14 = (float) (dSqrt4 + dSqrt4);
        this.f22881d = (fArr[3] - fArr[1]) / f14;
        this.f22878a = (fArr[2] + fArr[6]) / f14;
        this.f22879b = (fArr[7] + fArr[5]) / f14;
        this.f22880c = f14 * 0.25f;
    }

    public final void e(x xVar, x xVar2) {
        float f7 = xVar.f22881d;
        float f8 = xVar2.f22878a;
        float f9 = xVar.f22878a;
        float f10 = xVar2.f22881d;
        float f11 = xVar.f22879b;
        float f12 = xVar2.f22880c;
        float f13 = f11 * f12;
        float f14 = xVar.f22880c;
        float f15 = xVar2.f22879b;
        float f16 = f14 * f15;
        float f17 = f11 * f10;
        float f18 = f14 * f8;
        float f19 = f11 * f8;
        float f20 = f14 * f10;
        this.f22878a = (((f7 * f8) + (f9 * f10)) + f13) - f16;
        this.f22879b = ((f7 * f15) - (f9 * f12)) + f17 + f18;
        this.f22880c = (((f7 * f12) + (f9 * f15)) - f19) + f20;
        this.f22881d = (((f7 * f10) - (f9 * f8)) - (f11 * f15)) - (f14 * f12);
    }

    public final void f(x xVar) {
        float fA = xVar.a(xVar);
        float fSqrt = Math.abs(1.0f - fA) < 2.0E-4f ? (fA + 1.0f) / 2.0f : (float) Math.sqrt(fA);
        if (fSqrt == 0.0f) {
            h(0.0f, 0.0f, 0.0f, 1.0f);
            return;
        }
        float f7 = 1.0f / fSqrt;
        this.f22878a = xVar.f22878a * f7;
        this.f22879b = xVar.f22879b * f7;
        this.f22880c = xVar.f22880c * f7;
        this.f22881d = xVar.f22881d * f7;
    }

    public final void g() {
        this.f22878a = 0.0f;
        this.f22879b = 0.0f;
        this.f22880c = 0.0f;
        this.f22881d = 1.0f;
    }

    public final void h(float f7, float f8, float f9, float f10) {
        this.f22878a = f7;
        this.f22879b = f8;
        this.f22880c = f9;
        this.f22881d = f10;
    }

    public final void i(x xVar) {
        this.f22878a = xVar.f22878a;
        this.f22879b = xVar.f22879b;
        this.f22880c = xVar.f22880c;
        this.f22881d = xVar.f22881d;
    }

    public final String toString() {
        return String.format(Locale.US, "[%f, %f, %f, %f]", Float.valueOf(this.f22878a), Float.valueOf(this.f22879b), Float.valueOf(this.f22880c), Float.valueOf(this.f22881d));
    }

    public x(float f7, float f8, float f9, float f10) {
        this.f22878a = f7;
        this.f22879b = f8;
        this.f22880c = f9;
        this.f22881d = f10;
    }
}
