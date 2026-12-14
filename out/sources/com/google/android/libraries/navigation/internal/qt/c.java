package com.google.android.libraries.navigation.internal.qt;

import android.opengl.Matrix;
import com.google.android.libraries.navigation.internal.qw.f;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f33885a = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33886b = true;

    public final void a() {
        this.f33886b = false;
    }

    public final void b(d dVar, float f7) {
        float[] fArr = dVar.f33887a;
        float f8 = fArr[0];
        float f9 = fArr[1];
        float f10 = fArr[2];
        float[] fArr2 = f.f33916a;
        float[] fArr3 = this.f33885a;
        synchronized (fArr2) {
            Matrix.setRotateM(fArr2, 0, f7, f8, f9, f10);
            f.d(fArr3, fArr3, fArr2);
        }
        this.f33886b = false;
    }

    public final void c(float f7, float f8, float f9) {
        Matrix.scaleM(this.f33885a, 0, f7, f8, f9);
        this.f33886b = false;
    }

    public final void d(c cVar) {
        System.arraycopy(cVar.f33885a, 0, this.f33885a, 0, 16);
        this.f33886b = cVar.f33886b;
    }

    public final void e() {
        f.f(this.f33885a);
        this.f33886b = true;
    }

    public final void f(float f7, float f8, float f9) {
        float[] fArr = this.f33885a;
        fArr[12] = f7;
        fArr[13] = f8;
        fArr[14] = f9;
        this.f33886b = false;
    }

    public final void g(float f7, float f8, float f9) {
        f.g(this.f33885a, f7, f8, f9);
        this.f33886b = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < 16; i7++) {
            sb.append(this.f33885a[i7] + "  ");
            if (i7 % 4 == 3) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
