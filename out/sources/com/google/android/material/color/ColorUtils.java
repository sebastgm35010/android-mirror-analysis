package com.google.android.material.color;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class ColorUtils {
    private static final float[] WHITE_POINT_D65 = {95.047f, 100.0f, 108.883f};

    private ColorUtils() {
    }

    public static int blueFromInt(int i7) {
        return i7 & 255;
    }

    public static float delinearized(float f7) {
        return f7 <= 0.0031308f ? f7 * 12.92f : (((float) Math.pow(f7, 0.4166666567325592d)) * 1.055f) - 0.055f;
    }

    public static int greenFromInt(int i7) {
        return (i7 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
    }

    public static String hexFromInt(int i7) {
        int iRedFromInt = redFromInt(i7);
        int iBlueFromInt = blueFromInt(i7);
        return String.format("#%02x%02x%02x", Integer.valueOf(iRedFromInt), Integer.valueOf(greenFromInt(i7)), Integer.valueOf(iBlueFromInt));
    }

    public static int intFromLab(double d7, double d8, double d9) {
        double d10 = (d7 + 16.0d) / 116.0d;
        double d11 = (d8 / 500.0d) + d10;
        double d12 = d10 - (d9 / 200.0d);
        double d13 = d11 * d11 * d11;
        if (d13 <= 0.008856451679035631d) {
            d13 = ((d11 * 116.0d) - 16.0d) / 903.2962962962963d;
        }
        double d14 = d7 > 8.0d ? d10 * d10 * d10 : d7 / 903.2962962962963d;
        double d15 = d12 * d12 * d12;
        if (d15 <= 0.008856451679035631d) {
            d15 = ((d12 * 116.0d) - 16.0d) / 903.2962962962963d;
        }
        float[] fArr = WHITE_POINT_D65;
        return intFromXyzComponents((float) (d13 * ((double) fArr[0])), (float) (d14 * ((double) fArr[1])), (float) (d15 * ((double) fArr[2])));
    }

    public static int intFromLstar(float f7) {
        float f8 = (f7 + 16.0f) / 116.0f;
        float f9 = f8 * f8 * f8;
        boolean z6 = f9 > 0.008856452f;
        float f10 = f7 > 8.0f ? f9 : f7 / 903.2963f;
        float f11 = z6 ? f9 : ((f8 * 116.0f) - 16.0f) / 903.2963f;
        if (!z6) {
            f9 = ((f8 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = WHITE_POINT_D65;
        return intFromXyz(new float[]{f11 * fArr[0], f10 * fArr[1], f9 * fArr[2]});
    }

    public static int intFromRgb(int i7, int i8, int i9) {
        return ((i7 & 255) << 16) | ViewCompat.MEASURED_STATE_MASK | ((i8 & 255) << 8) | (i9 & 255);
    }

    public static int intFromXyz(float[] fArr) {
        return intFromXyzComponents(fArr[0], fArr[1], fArr[2]);
    }

    public static int intFromXyzComponents(float f7, float f8, float f9) {
        float f10 = f7 / 100.0f;
        float f11 = f8 / 100.0f;
        float f12 = f9 / 100.0f;
        float f13 = (3.2406f * f10) + ((-1.5372f) * f11) + ((-0.4986f) * f12);
        float f14 = ((-0.9689f) * f10) + (1.8758f * f11) + (0.0415f * f12);
        float f15 = (f10 * 0.0557f) + (f11 * (-0.204f)) + (f12 * 1.057f);
        return intFromRgb(Math.max(Math.min(255, Math.round(delinearized(f13) * 255.0f)), 0), Math.max(Math.min(255, Math.round(delinearized(f14) * 255.0f)), 0), Math.max(Math.min(255, Math.round(delinearized(f15) * 255.0f)), 0));
    }

    public static double[] labFromInt(int i7) {
        float[] fArrXyzFromInt = xyzFromInt(i7);
        float f7 = fArrXyzFromInt[1];
        float[] fArr = WHITE_POINT_D65;
        double d7 = f7 / fArr[1];
        double dCbrt = d7 > 0.008856451679035631d ? Math.cbrt(d7) : ((d7 * 903.2962962962963d) + 16.0d) / 116.0d;
        double d8 = fArrXyzFromInt[0] / fArr[0];
        double dCbrt2 = d8 > 0.008856451679035631d ? Math.cbrt(d8) : ((d8 * 903.2962962962963d) + 16.0d) / 116.0d;
        double d9 = fArrXyzFromInt[2] / fArr[2];
        return new double[]{(116.0d * dCbrt) - 16.0d, (dCbrt2 - dCbrt) * 500.0d, (dCbrt - (d9 > 0.008856451679035631d ? Math.cbrt(d9) : ((d9 * 903.2962962962963d) + 16.0d) / 116.0d)) * 200.0d};
    }

    public static float linearized(float f7) {
        return f7 <= 0.04045f ? f7 / 12.92f : (float) Math.pow((f7 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float lstarFromInt(int i7) {
        return (float) labFromInt(i7)[0];
    }

    public static int redFromInt(int i7) {
        return (i7 & 16711680) >> 16;
    }

    public static final float[] whitePointD65() {
        return Arrays.copyOf(WHITE_POINT_D65, 3);
    }

    public static float[] xyzFromInt(int i7) {
        float fLinearized = linearized(redFromInt(i7) / 255.0f) * 100.0f;
        float fLinearized2 = linearized(greenFromInt(i7) / 255.0f) * 100.0f;
        float fLinearized3 = linearized(blueFromInt(i7) / 255.0f) * 100.0f;
        return new float[]{(0.41233894f * fLinearized) + (0.35762063f * fLinearized2) + (0.18051042f * fLinearized3), (0.2126f * fLinearized) + (0.7152f * fLinearized2) + (0.0722f * fLinearized3), (fLinearized * 0.01932141f) + (fLinearized2 * 0.11916382f) + (fLinearized3 * 0.9503448f)};
    }

    public static float yFromLstar(float f7) {
        return (f7 > 8.0f ? (float) Math.pow((((double) f7) + 16.0d) / 116.0d, 3.0d) : f7 / 903.2963f) * 100.0f;
    }
}
