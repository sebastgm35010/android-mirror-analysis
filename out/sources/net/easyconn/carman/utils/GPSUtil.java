package net.easyconn.carman.utils;

/* JADX INFO: loaded from: classes8.dex */
public class GPSUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static double f57700a = 6378245.0d;
    public static double ee = 0.006693421622965943d;
    public static double pi = 3.141592653589793d;
    public static double x_pi = 52.35987755982988d;

    public static double[] bd09_To_Gcj02(double d7, double d8) {
        double d9 = d8 - 0.0065d;
        double d10 = d7 - 0.006d;
        double dSqrt = Math.sqrt((d9 * d9) + (d10 * d10)) - (Math.sin(x_pi * d10) * 2.0E-5d);
        double dAtan2 = Math.atan2(d10, d9) - (Math.cos(d9 * x_pi) * 3.0E-6d);
        return new double[]{dSqrt * Math.sin(dAtan2), Math.cos(dAtan2) * dSqrt};
    }

    public static double[] bd09_To_gps84(double d7, double d8) {
        double[] dArrBd09_To_Gcj02 = bd09_To_Gcj02(d7, d8);
        double[] dArrGcj02_To_Gps84 = gcj02_To_Gps84(dArrBd09_To_Gcj02[0], dArrBd09_To_Gcj02[1]);
        dArrGcj02_To_Gps84[0] = retain6(dArrGcj02_To_Gps84[0]);
        dArrGcj02_To_Gps84[1] = retain6(dArrGcj02_To_Gps84[1]);
        return dArrGcj02_To_Gps84;
    }

    public static double[] gcj02_To_Bd09(double d7, double d8) {
        double dSqrt = Math.sqrt((d8 * d8) + (d7 * d7)) + (Math.sin(x_pi * d7) * 2.0E-5d);
        double dAtan2 = Math.atan2(d7, d8) + (Math.cos(d8 * x_pi) * 3.0E-6d);
        return new double[]{(dSqrt * Math.sin(dAtan2)) + 0.006d, (Math.cos(dAtan2) * dSqrt) + 0.0065d};
    }

    public static double[] gcj02_To_Gps84(double d7, double d8) {
        double[] dArrTransform = transform(d7, d8);
        return new double[]{(d7 * 2.0d) - dArrTransform[0], (d8 * 2.0d) - dArrTransform[1]};
    }

    public static double[] gps84_To_Gcj02(double d7, double d8) {
        if (outOfChina(d7, d8)) {
            return new double[]{d7, d8};
        }
        double d9 = d8 - 105.0d;
        double d10 = d7 - 35.0d;
        double dTransformLat = transformLat(d9, d10);
        double dTransformLon = transformLon(d9, d10);
        double d11 = (d7 / 180.0d) * pi;
        double dSin = Math.sin(d11);
        double d12 = 1.0d - ((ee * dSin) * dSin);
        double dSqrt = Math.sqrt(d12);
        double d13 = f57700a;
        return new double[]{d7 + ((dTransformLat * 180.0d) / ((((1.0d - ee) * d13) / (d12 * dSqrt)) * pi)), d8 + ((dTransformLon * 180.0d) / (((d13 / dSqrt) * Math.cos(d11)) * pi))};
    }

    public static double[] gps84_To_bd09(double d7, double d8) {
        double[] dArrGps84_To_Gcj02 = gps84_To_Gcj02(d7, d8);
        return gcj02_To_Bd09(dArrGps84_To_Gcj02[0], dArrGps84_To_Gcj02[1]);
    }

    public static boolean outOfChina(double d7, double d8) {
        return d8 < 72.004d || d8 > 137.8347d || d7 < 0.8293d || d7 > 55.8271d;
    }

    private static double retain6(double d7) {
        return Double.valueOf(String.format("%.6f", Double.valueOf(d7))).doubleValue();
    }

    public static double[] transform(double d7, double d8) {
        if (outOfChina(d7, d8)) {
            return new double[]{d7, d8};
        }
        double d9 = d8 - 105.0d;
        double d10 = d7 - 35.0d;
        double dTransformLat = transformLat(d9, d10);
        double dTransformLon = transformLon(d9, d10);
        double d11 = (d7 / 180.0d) * pi;
        double dSin = Math.sin(d11);
        double d12 = 1.0d - ((ee * dSin) * dSin);
        double dSqrt = Math.sqrt(d12);
        double d13 = f57700a;
        return new double[]{d7 + ((dTransformLat * 180.0d) / ((((1.0d - ee) * d13) / (d12 * dSqrt)) * pi)), d8 + ((dTransformLon * 180.0d) / (((d13 / dSqrt) * Math.cos(d11)) * pi))};
    }

    public static double transformLat(double d7, double d8) {
        double d9 = d7 * 2.0d;
        return (-100.0d) + d9 + (d8 * 3.0d) + (d8 * 0.2d * d8) + (0.1d * d7 * d8) + (Math.sqrt(Math.abs(d7)) * 0.2d) + ((((Math.sin((d7 * 6.0d) * pi) * 20.0d) + (Math.sin(d9 * pi) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(pi * d8) * 20.0d) + (Math.sin((d8 / 3.0d) * pi) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d8 / 12.0d) * pi) * 160.0d) + (Math.sin((d8 * pi) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    public static double transformLon(double d7, double d8) {
        double d9 = d7 * 0.1d;
        return d7 + 300.0d + (d8 * 2.0d) + (d9 * d7) + (d9 * d8) + (Math.sqrt(Math.abs(d7)) * 0.1d) + ((((Math.sin((6.0d * d7) * pi) * 20.0d) + (Math.sin((d7 * 2.0d) * pi) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(pi * d7) * 20.0d) + (Math.sin((d7 / 3.0d) * pi) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d7 / 12.0d) * pi) * 150.0d) + (Math.sin((d7 / 30.0d) * pi) * 300.0d)) * 2.0d) / 3.0d);
    }
}
