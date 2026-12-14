package com.google.android.libraries.geo.mapcore.api.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f3682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double f3683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double f3684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f3685d;

    public b(double d7) {
        this.f3685d = d7;
        this.f3684c = d7;
        this.f3683b = d7;
        this.f3682a = d7;
    }

    public static double a(double d7, double d8, double d9, double d10) {
        return (((((-d7) * 5.0d) / 6.0d) + (d8 * 3.0d)) - ((d9 * 3.0d) / 2.0d)) + (d10 / 3.0d);
    }

    public static double b(double d7, double d8, double d9, double d10) {
        return (((d7 / 3.0d) - ((d8 * 3.0d) / 2.0d)) + (d9 * 3.0d)) - ((d10 * 5.0d) / 6.0d);
    }

    public static double d(double d7, double d8, double d9, double d10, double d11) {
        double dMin = Math.min(1.0d, Math.max(0.0d, d7));
        double d12 = 1.0d - dMin;
        double d13 = d11 - d10;
        return (d12 * d12 * 3.0d * (d9 - d8)) + (6.0d * d12 * dMin * (d10 - d9)) + (dMin * dMin * 3.0d * d13);
    }

    public static double f(double d7, double d8, double d9, double d10, double d11) {
        if (d7 > 1.0d) {
            return d11 + (d(1.0d, d8, d9, d10, d11) * ((-1.0d) + d7));
        }
        if (d7 < 0.0d) {
            return (d(0.0d, d8, d9, d10, d11) * d7) + d8;
        }
        double d12 = 1.0d - d7;
        double d13 = d12 * d12;
        double d14 = d7 * d7;
        return (d13 * d12 * d8) + (d13 * 3.0d * d7 * d9) + (d12 * 3.0d * d14 * d10) + (d14 * d7 * d11);
    }

    public final double c(double d7) {
        return d(d7, this.f3682a, this.f3683b, this.f3684c, this.f3685d);
    }

    public final double e(double d7) {
        return f(d7, this.f3682a, this.f3683b, this.f3684c, this.f3685d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f3682a == bVar.f3682a && this.f3683b == bVar.f3683b && this.f3684c == bVar.f3684c && this.f3685d == bVar.f3685d) {
                return true;
            }
        }
        return false;
    }

    public final void g(double d7, double d8, double d9) {
        double dE = e(d7);
        while (dE < (-180.0d) + d8) {
            d8 -= 360.0d;
        }
        double d10 = d8;
        while (dE > 180.0d + d10) {
            d10 += 360.0d;
        }
        h(d7, d10, d9);
    }

    public final void h(double d7, double d8, double d9) {
        i(e(d7), c(d7), d8, d9);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.f3682a), Double.valueOf(this.f3683b), Double.valueOf(this.f3684c), Double.valueOf(this.f3685d)});
    }

    public final void i(double d7, double d8, double d9, double d10) {
        this.f3682a = d7;
        this.f3685d = d9;
        this.f3683b = d7 + (d8 / 3.0d);
        this.f3684c = d9 - (d10 / 3.0d);
    }
}
