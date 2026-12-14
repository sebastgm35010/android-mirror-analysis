package com.google.android.libraries.navigation.internal.aau;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.libraries.navigation.internal.aad.ac;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f8358a = Math.log(2.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f8359b = o(360.0d);

    public static double a(double d7) {
        return Math.min(1.0d, Math.max(0.0d, d7));
    }

    public static double b(int i7) {
        return c(i7 % f8359b);
    }

    public static double c(int i7) {
        return ((double) i7) * 1.0E-6d;
    }

    public static double d(int i7, int i8, double d7) {
        return t(false, i7, i8, 90.0d);
    }

    public static double e(double d7) {
        return d7 * 57.295780181884766d;
    }

    public static double f(double d7) {
        return d7 * 0.01745329238474369d;
    }

    public static float g(float f7, float f8) {
        float fL = l(f7 - f8);
        return fL < 180.0f ? fL : fL - 360.0f;
    }

    public static float h(float f7) {
        return i(f7, 0.0f, 1.0f);
    }

    public static float i(float f7, float f8, float f9) {
        return Math.min(f9, Math.max(f8, f7));
    }

    public static float j(float f7) {
        if (Float.isNaN(f7)) {
            throw new ArithmeticException("Tilt value is NaN.");
        }
        return i(f7, -90.0f, 90.0f);
    }

    public static float k(float f7) {
        return (float) (Math.log(f7) / f8358a);
    }

    public static float l(float f7) {
        return f7 - (((float) Math.floor(f7 / 360.0f)) * 360.0f);
    }

    public static float m(float f7) {
        return f7 * 0.017453292f;
    }

    public static int n(float f7) {
        return ((int) Math.floor((f7 + 22.5f) / 45.0f)) & 7;
    }

    public static int o(double d7) {
        return (int) Math.round(d7 * 1000000.0d);
    }

    public static ThreadLocal p() {
        return new ac(16);
    }

    public static ThreadLocal q() {
        return new ac(4);
    }

    public static boolean r(@Nullable StreetViewPanoramaCamera streetViewPanoramaCamera) {
        return (streetViewPanoramaCamera == null || Float.isNaN(streetViewPanoramaCamera.zoom) || Float.isNaN(streetViewPanoramaCamera.tilt) || Float.isNaN(streetViewPanoramaCamera.bearing)) ? false : true;
    }

    public static double s(int i7, int i8) {
        return t(true, i7, i8, 90.0d);
    }

    private static double t(boolean z6, int i7, int i8, double d7) {
        if (z6 == (i7 >= i8)) {
            return 90.0d;
        }
        double d8 = i8;
        double d9 = i7;
        double dAtan = Math.atan((z6 ? d9 / d8 : d8 / d9) * Math.tan(0.7853981573134661d)) * 57.295780181884766d;
        return dAtan + dAtan;
    }
}
