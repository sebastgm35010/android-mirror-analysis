package com.google.android.material.color;

/* JADX INFO: loaded from: classes5.dex */
final class Blend {
    private static final float HARMONIZE_MAX_DEGREES = 15.0f;
    private static final float HARMONIZE_PERCENTAGE = 0.5f;

    private Blend() {
    }

    public static int blendCam16Ucs(int i7, int i8, float f7) {
        Cam16 cam16FromInt = Cam16.fromInt(i7);
        Cam16 cam16FromInt2 = Cam16.fromInt(i8);
        float jStar = cam16FromInt.getJStar();
        float aStar = cam16FromInt.getAStar();
        float bStar = cam16FromInt.getBStar();
        return Cam16.fromUcs(jStar + ((cam16FromInt2.getJStar() - jStar) * f7), aStar + ((cam16FromInt2.getAStar() - aStar) * f7), bStar + ((cam16FromInt2.getBStar() - bStar) * f7)).getInt();
    }

    public static int blendHctHue(int i7, int i8, float f7) {
        return Hct.from(Cam16.fromInt(blendCam16Ucs(i7, i8, f7)).getHue(), Cam16.fromInt(i7).getChroma(), ColorUtils.lstarFromInt(i7)).toInt();
    }

    public static int harmonize(int i7, int i8) {
        Hct hctFromInt = Hct.fromInt(i7);
        Hct hctFromInt2 = Hct.fromInt(i8);
        return Hct.from(MathUtils.sanitizeDegrees(hctFromInt.getHue() + (Math.min(MathUtils.differenceDegrees(hctFromInt.getHue(), hctFromInt2.getHue()) * 0.5f, HARMONIZE_MAX_DEGREES) * rotationDirection(hctFromInt.getHue(), hctFromInt2.getHue()))), hctFromInt.getChroma(), hctFromInt.getTone()).toInt();
    }

    private static float rotationDirection(float f7, float f8) {
        float f9 = f8 - f7;
        float f10 = f9 + 360.0f;
        float f11 = f9 - 360.0f;
        float fAbs = Math.abs(f9);
        float fAbs2 = Math.abs(f10);
        float fAbs3 = Math.abs(f11);
        if (fAbs <= fAbs2 && fAbs <= fAbs3) {
            return ((double) f9) >= 0.0d ? 1.0f : -1.0f;
        }
        if (fAbs2 > fAbs || fAbs2 > fAbs3) {
            return ((double) f11) >= 0.0d ? 1.0f : -1.0f;
        }
        return ((double) f10) >= 0.0d ? 1.0f : -1.0f;
    }
}
