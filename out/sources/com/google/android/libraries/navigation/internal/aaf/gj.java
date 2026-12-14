package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
public final class gj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f6807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f6808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f6809c;

    public gj(double d7, double d8, double d9) {
        this.f6807a = d7;
        this.f6808b = d8;
        this.f6809c = d9;
    }

    public static gj b(LatLng latLng) {
        double radians = Math.toRadians(latLng.latitude);
        double radians2 = Math.toRadians(latLng.longitude);
        double dCos = Math.cos(radians);
        return new gj(Math.cos(radians2) * dCos, Math.sin(radians2) * dCos, Math.sin(radians));
    }

    public final LatLng a() {
        double d7 = this.f6807a;
        if (d7 == 0.0d && this.f6808b == 0.0d && this.f6809c == 0.0d) {
            throw new ArithmeticException();
        }
        double d8 = this.f6809c;
        double d9 = this.f6808b;
        return new LatLng(Math.toDegrees(Math.atan2(d8, Math.sqrt((d7 * d7) + (d9 * d9)))), Math.toDegrees((d9 == 0.0d && d7 == 0.0d) ? 0.0d : Math.atan2(d9, d7)));
    }

    public final gj c(double d7) {
        double d8 = this.f6809c;
        return new gj(d7 * this.f6807a, d7 * this.f6808b, d7 * d8);
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.aad.aj.f(this).a("x", this.f6807a).a("y", this.f6808b).a(com.umeng.analytics.pro.bc.aJ, this.f6809c).toString();
    }
}
