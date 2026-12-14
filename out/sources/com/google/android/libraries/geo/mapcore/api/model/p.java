package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f3760a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.api.model.p");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f3761b = Math.log(2.0d);

    public static double a(r rVar, r rVar2) {
        double d7 = rVar2.f3766b;
        double d8 = rVar2.f3765a;
        double d9 = rVar.f3766b;
        double radians = Math.toRadians(rVar.f3765a);
        double radians2 = Math.toRadians(d9);
        double radians3 = Math.toRadians(d8);
        double dAbs = Math.abs(radians2 - Math.toRadians(d7));
        double dSin = Math.sin(radians);
        double dCos = Math.cos(radians);
        double dSin2 = Math.sin(radians3);
        double dCos2 = Math.cos(radians3);
        double dCos3 = Math.cos(dAbs);
        return Math.atan2(Math.hypot(Math.sin(dAbs) * dCos2, (dCos * dSin2) - ((dSin * dCos2) * dCos3)), (dSin * dSin2) + (dCos * dCos2 * dCos3)) * 6371010.0d;
    }

    public static double b(double d7, double d8, double d9, int i7) {
        double radians = Math.toRadians(d9) / 2.0d;
        double radians2 = Math.toRadians(d8);
        return ((((1.0d / Math.tan(radians)) * (6.283185307179586d / (Math.pow(2.0d, d7) * 256.0d))) * ((double) i7)) / 2.0d) * 6371010.0d * Math.cos(radians2);
    }
}
