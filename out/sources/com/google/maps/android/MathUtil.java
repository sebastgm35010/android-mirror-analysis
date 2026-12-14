package com.google.maps.android;

/* JADX INFO: loaded from: classes5.dex */
class MathUtil {
    static final double EARTH_RADIUS = 6371009.0d;

    MathUtil() {
    }

    static double arcHav(double d7) {
        return Math.asin(Math.sqrt(d7)) * 2.0d;
    }

    static double clamp(double d7, double d8, double d9) {
        if (d7 < d8) {
            return d8;
        }
        return d7 > d9 ? d9 : d7;
    }

    static double hav(double d7) {
        double dSin = Math.sin(d7 * 0.5d);
        return dSin * dSin;
    }

    static double havDistance(double d7, double d8, double d9) {
        return hav(d7 - d8) + (hav(d9) * Math.cos(d7) * Math.cos(d8));
    }

    static double havFromSin(double d7) {
        double d8 = d7 * d7;
        return (d8 / (Math.sqrt(1.0d - d8) + 1.0d)) * 0.5d;
    }

    static double inverseMercator(double d7) {
        return (Math.atan(Math.exp(d7)) * 2.0d) - 1.5707963267948966d;
    }

    static double mercator(double d7) {
        return Math.log(Math.tan((d7 * 0.5d) + 0.7853981633974483d));
    }

    static double mod(double d7, double d8) {
        return ((d7 % d8) + d8) % d8;
    }

    static double sinFromHav(double d7) {
        return Math.sqrt(d7 * (1.0d - d7)) * 2.0d;
    }

    static double sinSumFromHav(double d7, double d8) {
        double dSqrt = Math.sqrt((1.0d - d7) * d7);
        double dSqrt2 = Math.sqrt((1.0d - d8) * d8);
        return ((dSqrt + dSqrt2) - (((dSqrt * d8) + (dSqrt2 * d7)) * 2.0d)) * 2.0d;
    }

    static double wrap(double d7, double d8, double d9) {
        return (d7 < d8 || d7 >= d9) ? mod(d7 - d8, d9 - d8) + d8 : d7;
    }
}
