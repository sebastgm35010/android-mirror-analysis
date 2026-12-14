package com.google.android.libraries.navigation.internal.di;

/* JADX INFO: loaded from: classes4.dex */
public final class ap {
    public static float a(double d7, double d8, double d9, double d10) {
        double radians = Math.toRadians(d7);
        double radians2 = Math.toRadians(d8);
        double radians3 = Math.toRadians(d9);
        double dAbs = Math.abs(radians2 - Math.toRadians(d10));
        double dSin = Math.sin(radians);
        double dCos = Math.cos(radians);
        double dSin2 = Math.sin(radians3);
        double dCos2 = Math.cos(radians3);
        double dCos3 = Math.cos(dAbs);
        return (float) (Math.atan2(Math.hypot(Math.sin(dAbs) * dCos2, (dCos * dSin2) - ((dSin * dCos2) * dCos3)), (dSin * dSin2) + (dCos * dCos2 * dCos3)) * 6371010.0d);
    }

    @Deprecated
    public static boolean b(long j7, long j8) {
        return j7 + aq.f22633q < j8;
    }

    public static boolean c(aq aqVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        return d(aqVar, aq.f22633q, bVar);
    }

    public static boolean d(aq aqVar, long j7, com.google.android.libraries.navigation.internal.mb.b bVar) {
        return aqVar.k() + j7 < bVar.c();
    }
}
