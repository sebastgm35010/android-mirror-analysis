package com.google.android.libraries.navigation.internal.dm;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f22940b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f22939a = new float[10];

    public final double a() {
        int i7;
        int i8;
        int i9 = this.f22940b;
        double d7 = 0.0d;
        if (i9 != 0) {
            int i10 = 0;
            double d8 = 0.0d;
            if (i9 != 0) {
                int i11 = 0;
                while (true) {
                    i8 = this.f22940b;
                    if (i11 >= i8) {
                        break;
                    }
                    d8 += (double) this.f22939a[i11];
                    i11++;
                }
                d8 /= (double) i8;
            }
            while (true) {
                i7 = this.f22940b;
                if (i10 >= i7) {
                    break;
                }
                double d9 = ((double) this.f22939a[i10]) - d8;
                d7 += d9 * d9;
                i10++;
            }
            d7 /= (double) i7;
        }
        return Math.sqrt(d7);
    }

    public final float b(int i7) {
        if (this.f22940b <= i7) {
            return Float.NaN;
        }
        return this.f22939a[i7];
    }

    public final void c(float f7) {
        if (Float.isNaN(f7)) {
            return;
        }
        int i7 = this.f22940b;
        if (i7 == 10) {
            float[] fArr = this.f22939a;
            System.arraycopy(fArr, 1, fArr, 0, 9);
            this.f22939a[this.f22940b - 1] = f7;
        } else {
            float[] fArr2 = this.f22939a;
            this.f22940b = i7 + 1;
            fArr2[i7] = f7;
        }
    }

    public final void d() {
        this.f22940b = 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < this.f22940b; i7++) {
            sb.append(this.f22939a[i7] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        return sb.toString();
    }
}
