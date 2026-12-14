package com.google.android.libraries.navigation.internal.ot;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f30197c = new float[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f30195a = m(16, new float[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30198d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30196b = 0;

    private final int k(float f7, bg bgVar) {
        int i7;
        l();
        int i8 = this.f30196b;
        int i9 = 0;
        while (true) {
            i7 = i9 + 1;
            if (i9 >= i8 - 2 || this.f30197c[i7] >= f7) {
                break;
            }
            i9 = i7;
        }
        float[] fArr = this.f30197c;
        float f8 = fArr[i7];
        float f9 = fArr[i9];
        float f10 = f8 - f9;
        float f11 = f7 - f9;
        float[] fArr2 = this.f30195a;
        int i10 = i9 + i9;
        float f12 = fArr2[i10];
        float f13 = fArr2[i10 + 1];
        float f14 = f11 / f10;
        bgVar.p(((fArr2[i10 + 2] - f12) * f14) + f12, (f14 * (fArr2[i10 + 3] - f13)) + f13);
        return i9;
    }

    private final void l() {
        if (this.f30198d) {
            return;
        }
        int length = this.f30197c.length;
        int i7 = this.f30196b;
        if (length < i7) {
            this.f30197c = new float[i7];
        }
        this.f30197c[0] = 0.0f;
        for (int i8 = 1; i8 < this.f30196b; i8++) {
            int i9 = i8 - 1;
            float[] fArr = this.f30195a;
            int i10 = i9 + i9;
            float f7 = fArr[i10];
            float f8 = fArr[i10 + 1];
            float f9 = fArr[i10 + 2];
            float f10 = fArr[i10 + 3] - f8;
            float[] fArr2 = this.f30197c;
            fArr2[i8] = fArr2[i9] + ((float) Math.hypot(f9 - f7, f10));
        }
        this.f30198d = true;
    }

    private static float[] m(int i7, float[] fArr) {
        int length = fArr.length;
        int i8 = length >> 1;
        if (i8 >= i7) {
            return fArr;
        }
        int iMax = Math.max(i8 + i8, i7);
        float[] fArr2 = new float[iMax + iMax];
        if (length == 0) {
            return fArr2;
        }
        System.arraycopy(fArr, 0, fArr2, 0, length);
        return fArr2;
    }

    public final float a() {
        if (this.f30196b < 2) {
            return 0.0f;
        }
        l();
        return this.f30197c[this.f30196b - 1];
    }

    public final float b(int i7) {
        ar.p(i7, this.f30196b - 1);
        l();
        float[] fArr = this.f30197c;
        return fArr[i7 + 1] - fArr[i7];
    }

    public final void c(float f7, float f8) {
        f(this.f30196b + 1);
        float[] fArr = this.f30195a;
        int i7 = this.f30196b;
        int i8 = i7 + i7;
        fArr[i8] = f7;
        fArr[i8 + 1] = f8;
        this.f30196b = i7 + 1;
        e();
    }

    public final void d() {
        this.f30196b = 0;
        e();
    }

    public final void e() {
        this.f30198d = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f30196b != aVar.f30196b) {
            return false;
        }
        int i7 = 0;
        while (true) {
            int i8 = this.f30196b;
            if (i7 >= i8 + i8) {
                return true;
            }
            if (this.f30195a[i7] != aVar.f30195a[i7]) {
                return false;
            }
            i7++;
        }
    }

    public final void f(int i7) {
        this.f30195a = m(i7, this.f30195a);
    }

    public final void g(bg bgVar, bg bgVar2, bg bgVar3, float f7, float f8) {
        if (this.f30196b < 2 || f8 <= f7) {
            return;
        }
        int iK = k(f7, bgVar);
        int iK2 = k(f8, bgVar2);
        i(iK2, bgVar3);
        if (!bgVar3.equals(bgVar2)) {
            iK2++;
        }
        float[] fArr = this.f30195a;
        fArr[0] = bgVar.f3713b;
        fArr[1] = bgVar.f3714c;
        int i7 = iK + 1;
        int i8 = 1;
        while (true) {
            int i9 = i8 + 1;
            int i10 = i8 + i8;
            if (i7 >= iK2) {
                float[] fArr2 = this.f30195a;
                fArr2[i10] = bgVar2.f3713b;
                fArr2[i10 + 1] = bgVar2.f3714c;
                this.f30196b = i9;
                e();
                return;
            }
            float[] fArr3 = this.f30195a;
            int i11 = i7 + i7;
            fArr3[i10] = fArr3[i11];
            fArr3[i10 + 1] = fArr3[i11 + 1];
            i7++;
            i8 = i9;
        }
    }

    public final void h(int i7, bg bgVar) {
        ar.p(i7, this.f30196b - 1);
        float[] fArr = this.f30195a;
        int i8 = i7 + i7;
        bgVar.p(fArr[i8 + 2] - fArr[i8], fArr[i8 + 3] - fArr[i8 + 1]);
    }

    public final int hashCode() {
        int i7 = 0;
        int i8 = 1;
        while (true) {
            int i9 = this.f30196b;
            if (i7 >= i9 + i9) {
                return i8;
            }
            int iFloatToIntBits = Float.floatToIntBits(this.f30195a[i7]);
            i8 = (i8 * 31) + (iFloatToIntBits ^ (iFloatToIntBits >>> 16));
            i7++;
        }
    }

    public final void i(int i7, bg bgVar) {
        float[] fArr = this.f30195a;
        int i8 = i7 + i7;
        bgVar.p(fArr[i8], fArr[i8 + 1]);
    }

    public final void j(float f7, bg bgVar) {
        int i7 = this.f30196b;
        if (i7 < 2) {
            return;
        }
        if (f7 <= 0.0f) {
            i(0, bgVar);
        } else if (f7 >= 1.0f) {
            i(i7 - 1, bgVar);
        } else {
            k(f7 * a(), bgVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int i7 = 0; i7 < this.f30196b; i7++) {
            float[] fArr = this.f30195a;
            int i8 = i7 + i7;
            float f7 = fArr[i8];
            float f8 = fArr[i8 + 1];
            sb.append("(");
            sb.append(f7);
            sb.append(",");
            sb.append(f8);
            sb.append(")");
            if (i7 < this.f30196b - 1) {
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
