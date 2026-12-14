package com.google.android.libraries.navigation.internal.qt;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float[] f33880d = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f33881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f33882b = new float[6];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f33883c = new float[6];

    public a() {
        float[] fArr = new float[6];
        this.f33881a = fArr;
        j(f33880d, fArr);
    }

    private static void j(float[] fArr, float[] fArr2) {
        fArr2[0] = fArr[0];
        fArr2[1] = fArr[1];
        fArr2[2] = fArr[2];
        fArr2[3] = fArr[3];
        fArr2[4] = fArr[4];
        fArr2[5] = fArr[5];
    }

    private static void k(float[] fArr, float[] fArr2, float[] fArr3) {
        float f7 = fArr[0] * fArr2[0];
        float f8 = fArr[1];
        float f9 = fArr2[3];
        fArr3[0] = f7 + (f8 * f9);
        float f10 = fArr[0];
        float f11 = fArr2[1] * f10;
        float f12 = fArr2[4];
        fArr3[1] = f11 + (f8 * f12);
        float f13 = f10 * fArr2[2];
        float f14 = fArr[1];
        float f15 = fArr2[5];
        fArr3[2] = f13 + (f14 * f15) + fArr[2];
        float f16 = fArr[3] * fArr2[0];
        float f17 = fArr[4];
        fArr3[3] = f16 + (f9 * f17);
        float f18 = fArr[3];
        fArr3[4] = (fArr2[1] * f18) + (f17 * f12);
        fArr3[5] = (f18 * fArr2[2]) + (fArr[4] * f15) + fArr[5];
    }

    private final void l() {
        j(this.f33881a, this.f33883c);
        k(this.f33882b, this.f33883c, this.f33881a);
    }

    private final void m(float f7, float f8) {
        float[] fArr = this.f33882b;
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = f7;
        fArr[3] = 0.0f;
        fArr[4] = 1.0f;
        fArr[5] = f8;
    }

    public final void a(float[] fArr, float[] fArr2) {
        int length;
        int length2 = fArr.length;
        if ((length2 & 1) != 0 || length2 != (length = fArr2.length)) {
            throw new IllegalArgumentException("Destination and source arrays must be of an even, equal length.");
        }
        int i7 = length >> 1;
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = i8 + i8;
            float f7 = fArr2[i9];
            int i10 = i9 + 1;
            float f8 = fArr2[i10];
            float[] fArr3 = this.f33881a;
            fArr[i9] = (fArr3[0] * f7) + (fArr3[1] * f8) + fArr3[2];
            fArr[i10] = (f7 * fArr3[3]) + (f8 * fArr3[4]) + fArr3[5];
        }
    }

    public final void b(float f7) {
        if (f7 != 0.0f) {
            double d7 = f7;
            float fSin = (float) Math.sin(d7);
            float fCos = (float) Math.cos(d7);
            float[] fArr = this.f33882b;
            fArr[0] = fCos;
            fArr[1] = -fSin;
            fArr[2] = 0.0f;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[5] = 0.0f;
            l();
        }
    }

    public final void c(float f7, float f8) {
        i(f7, f8);
        l();
    }

    public final void d(float f7, float f8) {
        m(f7, f8);
        l();
    }

    public final void e() {
        j(this.f33881a, this.f33883c);
        k(this.f33883c, this.f33882b, this.f33881a);
    }

    public final void f(float f7, float f8) {
        m(f7, f8);
        e();
    }

    public final void g(a aVar) {
        j(aVar.f33881a, this.f33881a);
    }

    public final void h() {
        j(f33880d, this.f33881a);
    }

    public final void i(float f7, float f8) {
        float[] fArr = this.f33882b;
        fArr[0] = f7;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = f8;
        fArr[5] = 0.0f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < 6; i7 += 3) {
            sb.append(this.f33881a[i7]);
            sb.append(SearchAddress.SEPARATOR);
            sb.append(this.f33881a[i7 + 1]);
            sb.append(SearchAddress.SEPARATOR);
            sb.append(this.f33881a[i7 + 2]);
            sb.append("\n");
        }
        return sb.toString();
    }
}
