package com.google.android.libraries.navigation.internal.di;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f22670c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.di.m");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final double f22671d = Math.sqrt(6.283185307179586d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final double f22672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final double f22673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final double f22674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final double f22675h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f22676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f22677b;

    static {
        double d7 = -Math.sqrt(3.141592653589793d);
        f22672e = d7;
        f22673f = (4.0d * d7) / (Math.sqrt(2.0d) * 3.141592653589793d);
        f22674g = 0.0413572909814d * d7;
        f22675h = d7 * (-3.32628259277E-4d);
    }

    public m(double d7, double d8) {
        if (d8 <= 0.0d || Double.isNaN(d8)) {
            ((com.google.android.libraries.navigation.internal.ye.h) f22670c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(168)).s("Gaussian sigmas must be positive: %g", Double.valueOf(d8));
        }
        this.f22676a = d7;
        this.f22677b = Math.max(1.0E-20d, d8);
    }

    public static double b(double d7, double d8) {
        double d9 = f22671d * d8;
        double d10 = d8 * d8;
        double d11 = d7 + 0.0d;
        return (1.0d / d9) * Math.exp(-((d11 * d11) / (d10 + d10)));
    }

    public final double a(double d7) {
        double d8 = (d7 - this.f22676a) / this.f22677b;
        if (d8 < -6.0d) {
            return 0.0d;
        }
        if (d8 > 6.0d) {
            return 1.0d;
        }
        double d9 = d8 * d8 * d8;
        return 1.0d / (Math.exp(((f22675h * ((d9 * d8) * d8)) + (f22674g * d9)) + (f22673f * d8)) + 1.0d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (Double.compare(this.f22676a, mVar.f22676a) == 0 && Double.compare(this.f22677b, mVar.f22677b) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.f22676a), Double.valueOf(this.f22677b)});
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.ya.al.a(m.class).a("mean", this.f22676a).a("sigma", this.f22677b).toString();
    }
}
