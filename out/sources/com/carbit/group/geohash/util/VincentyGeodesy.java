package com.carbit.group.geohash.util;

import androidx.annotation.NonNull;
import com.carbit.group.geohash.WGS84Point;

/* JADX INFO: loaded from: classes3.dex */
public class VincentyGeodesy {
    public static final double EPSILON = 1.0E-12d;
    public static final double degToRad = 0.0174532925199433d;
    static final double equatorRadius = 6378137.0d;
    static final double equatorRadiusSquared = 4.0680631590769E13d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final double f1923f = 0.0033528106647474805d;
    static final double poleRadius = 6356752.3142d;
    static final double poleRadiusSquared = 4.0408299984087055E13d;

    public static double distanceInMeters(@NonNull WGS84Point wGS84Point, @NonNull WGS84Point wGS84Point2) {
        double dSqrt;
        double d7;
        double dAtan2;
        double d8;
        double d9;
        double d10;
        double d11;
        double longitude = (wGS84Point2.getLongitude() - wGS84Point.getLongitude()) * 0.0174532925199433d;
        double dAtan = Math.atan(Math.tan(wGS84Point.getLatitude() * 0.0174532925199433d) * 0.9966471893352525d);
        double dAtan3 = Math.atan(0.9966471893352525d * Math.tan(wGS84Point2.getLatitude() * 0.0174532925199433d));
        double dSin = Math.sin(dAtan);
        double dCos = Math.cos(dAtan);
        double dSin2 = Math.sin(dAtan3);
        double dCos2 = Math.cos(dAtan3);
        double d12 = 20.0d;
        double d13 = longitude;
        while (true) {
            double dSin3 = Math.sin(d13);
            double dCos3 = Math.cos(d13);
            double d14 = dCos2 * dSin3;
            double d15 = (dCos * dSin2) - ((dSin * dCos2) * dCos3);
            double d16 = d12;
            dSqrt = Math.sqrt((d14 * d14) + (d15 * d15));
            if (dSqrt != 0.0d) {
                double d17 = dCos * dCos2;
                double d18 = dCos2;
                d7 = (dSin * dSin2) + (dCos3 * d17);
                dAtan2 = Math.atan2(dSqrt, d7);
                double d19 = (d17 * dSin3) / dSqrt;
                d8 = 1.0d - (d19 * d19);
                d9 = d7 - (((dSin * 2.0d) * dSin2) / d8);
                if (Double.isNaN(d9)) {
                    d9 = 0.0d;
                }
                double d20 = 2.0955066654671753E-4d * d8 * (((4.0d - (3.0d * d8)) * f1923f) + 4.0d);
                d10 = ((2.0d * d9) * d9) - 1.0d;
                double d21 = longitude + ((1.0d - d20) * f1923f * d19 * (dAtan2 + (d20 * dSqrt * (d9 + (d20 * d7 * d10)))));
                if (Math.abs(d21 - d13) <= 1.0E-12d) {
                    d11 = d16;
                    break;
                }
                d11 = d16 - 1.0d;
                if (d11 <= 0.0d) {
                    break;
                }
                d12 = d11;
                dCos2 = d18;
                d13 = d21;
            } else {
                return 0.0d;
            }
        }
        if (d11 == 0.0d) {
            return Double.NaN;
        }
        double d22 = (d8 * 2.723316066819453E11d) / poleRadiusSquared;
        double d23 = (d22 / 1024.0d) * ((d22 * (((74.0d - (47.0d * d22)) * d22) - 128.0d)) + 256.0d);
        return poleRadius * (((d22 / 16384.0d) * (((((320.0d - (175.0d * d22)) * d22) - 768.0d) * d22) + 4096.0d)) + 1.0d) * (dAtan2 - ((d23 * dSqrt) * (d9 + ((d23 / 4.0d) * ((d7 * d10) - ((((d23 / 6.0d) * d9) * (((dSqrt * 4.0d) * dSqrt) - 3.0d)) * (((4.0d * d9) * d9) - 3.0d)))))));
    }

    public static WGS84Point moveInDirection(@NonNull WGS84Point wGS84Point, double d7, double d8) {
        double dSin = 0.0d;
        if (d7 < 0.0d || d7 > 360.0d) {
            throw new IllegalArgumentException("direction must be in (0,360)");
        }
        double d9 = d7 * 0.0174532925199433d;
        double dSin2 = Math.sin(d9);
        double dCos = Math.cos(d9);
        double dTan = Math.tan(wGS84Point.getLatitude() * 0.0174532925199433d) * 0.9966471893352525d;
        double dSqrt = 1.0d / Math.sqrt((dTan * dTan) + 1.0d);
        double d10 = dTan * dSqrt;
        double dAtan2 = Math.atan2(dTan, dCos);
        double d11 = dSqrt * dSin2;
        double d12 = d11 * d11;
        double d13 = 1.0d - d12;
        double d14 = (2.723316066819453E11d * d13) / poleRadiusSquared;
        double d15 = (d14 / 1024.0d) * ((d14 * (((74.0d - (47.0d * d14)) * d14) - 128.0d)) + 256.0d);
        double d16 = d8 / ((((d14 / 16384.0d) * (((((320.0d - (175.0d * d14)) * d14) - 768.0d) * d14) + 4096.0d)) + 1.0d) * poleRadius);
        double dCos2 = 0.0d;
        double d17 = d16;
        double d18 = 6.283185307179586d;
        double dCos3 = 0.0d;
        while (Math.abs(d17 - d18) > 1.0E-12d) {
            dCos2 = Math.cos((dAtan2 * 2.0d) + d17);
            dSin = Math.sin(d17);
            dCos3 = Math.cos(d17);
            d18 = d17;
            d17 = d16 + (d15 * dSin * (dCos2 + ((d15 / 4.0d) * (((((2.0d * dCos2) * dCos2) - 1.0d) * dCos3) - ((((d15 / 6.0d) * dCos2) * (((dSin * 4.0d) * dSin) - 3.0d)) * (((4.0d * dCos2) * dCos2) - 3.0d))))));
        }
        double d19 = d10 * dSin;
        double d20 = dSqrt * dCos3;
        double d21 = d19 - (d20 * dCos);
        double dAtan3 = Math.atan2((d10 * dCos3) + (dSqrt * dSin * dCos), 0.9966471893352525d * Math.sqrt(d12 + (d21 * d21)));
        double dAtan4 = Math.atan2(dSin2 * dSin, d20 - (d19 * dCos));
        double d22 = 2.0955066654671753E-4d * d13 * (((4.0d - (d13 * 3.0d)) * f1923f) + 4.0d);
        double d23 = dAtan3 / 0.0174532925199433d;
        double longitude = wGS84Point.getLongitude() + ((dAtan4 - ((((1.0d - d22) * f1923f) * d11) * (d17 + ((dSin * d22) * (dCos2 + ((d22 * dCos3) * (((2.0d * dCos2) * dCos2) - 1.0d))))))) / 0.0174532925199433d);
        if (longitude > 180.0d) {
            longitude = 360.0d - longitude;
        }
        if (longitude < -180.0d) {
            longitude += 360.0d;
        }
        return new WGS84Point(d23, longitude);
    }
}
