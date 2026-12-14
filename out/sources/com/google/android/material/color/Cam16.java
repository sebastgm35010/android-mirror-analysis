package com.google.android.material.color;

/* JADX INFO: loaded from: classes5.dex */
final class Cam16 {
    private final float astar;
    private final float bstar;
    private final float chroma;
    private final float hue;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f42842j;
    private final float jstar;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f42843m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f42844q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f42845s;
    static final float[][] XYZ_TO_CAM16RGB = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    static final float[][] CAM16RGB_TO_XYZ = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    private Cam16(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        this.hue = f7;
        this.chroma = f8;
        this.f42842j = f9;
        this.f42844q = f10;
        this.f42843m = f11;
        this.f42845s = f12;
        this.jstar = f13;
        this.astar = f14;
        this.bstar = f15;
    }

    public static Cam16 fromInt(int i7) {
        return fromIntInViewingConditions(i7, ViewingConditions.DEFAULT);
    }

    static Cam16 fromIntInViewingConditions(int i7, ViewingConditions viewingConditions) {
        float fLinearized = ColorUtils.linearized(((16711680 & i7) >> 16) / 255.0f) * 100.0f;
        float fLinearized2 = ColorUtils.linearized(((65280 & i7) >> 8) / 255.0f) * 100.0f;
        float fLinearized3 = ColorUtils.linearized((i7 & 255) / 255.0f) * 100.0f;
        float f7 = (0.41233894f * fLinearized) + (0.35762063f * fLinearized2) + (0.18051042f * fLinearized3);
        float f8 = (0.2126f * fLinearized) + (0.7152f * fLinearized2) + (0.0722f * fLinearized3);
        float f9 = (fLinearized * 0.01932141f) + (fLinearized2 * 0.11916382f) + (fLinearized3 * 0.9503448f);
        float[][] fArr = XYZ_TO_CAM16RGB;
        float[] fArr2 = fArr[0];
        float f10 = (fArr2[0] * f7) + (fArr2[1] * f8) + (fArr2[2] * f9);
        float[] fArr3 = fArr[1];
        float f11 = (fArr3[0] * f7) + (fArr3[1] * f8) + (fArr3[2] * f9);
        float[] fArr4 = fArr[2];
        float f12 = (f7 * fArr4[0]) + (f8 * fArr4[1]) + (f9 * fArr4[2]);
        float f13 = viewingConditions.getRgbD()[0] * f10;
        float f14 = viewingConditions.getRgbD()[1] * f11;
        float f15 = viewingConditions.getRgbD()[2] * f12;
        float fPow = (float) Math.pow(((double) (viewingConditions.getFl() * Math.abs(f13))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (viewingConditions.getFl() * Math.abs(f14))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (viewingConditions.getFl() * Math.abs(f15))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f13) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f14) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f15) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d7 = fSignum3;
        float f16 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d7)) / 11.0f;
        float f17 = ((float) (((double) (fSignum + fSignum2)) - (d7 * 2.0d))) / 9.0f;
        float f18 = fSignum2 * 20.0f;
        float f19 = (((fSignum * 20.0f) + f18) + (21.0f * fSignum3)) / 20.0f;
        float f20 = (((fSignum * 40.0f) + f18) + fSignum3) / 20.0f;
        double d8 = f17;
        double d9 = f16;
        float fAtan2 = (((float) Math.atan2(d8, d9)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f21 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f20 * viewingConditions.getNbb()) / viewingConditions.getAw(), viewingConditions.getC() * viewingConditions.getZ())) * 100.0f;
        float c7 = (4.0f / viewingConditions.getC()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (viewingConditions.getAw() + 4.0f) * viewingConditions.getFlRoot();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, viewingConditions.getN()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(Math.toRadians(((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * viewingConditions.getNc()) * viewingConditions.getNcb()) * ((float) Math.hypot(d9, d8))) / (f19 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float flRoot = fSqrt * viewingConditions.getFlRoot();
        float fSqrt2 = ((float) Math.sqrt((fPow5 * viewingConditions.getC()) / (viewingConditions.getAw() + 4.0f))) * 50.0f;
        float f22 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog1p = ((float) Math.log1p(0.0228f * flRoot)) * 43.85965f;
        double d10 = f21;
        return new Cam16(fAtan2, fSqrt, fPow4, c7, flRoot, fSqrt2, f22, fLog1p * ((float) Math.cos(d10)), fLog1p * ((float) Math.sin(d10)));
    }

    static Cam16 fromJch(float f7, float f8, float f9) {
        return fromJchInViewingConditions(f7, f8, f9, ViewingConditions.DEFAULT);
    }

    private static Cam16 fromJchInViewingConditions(float f7, float f8, float f9, ViewingConditions viewingConditions) {
        double d7 = ((double) f7) / 100.0d;
        float c7 = (4.0f / viewingConditions.getC()) * ((float) Math.sqrt(d7)) * (viewingConditions.getAw() + 4.0f) * viewingConditions.getFlRoot();
        float flRoot = f8 * viewingConditions.getFlRoot();
        float fSqrt = ((float) Math.sqrt(((f8 / ((float) Math.sqrt(d7))) * viewingConditions.getC()) / (viewingConditions.getAw() + 4.0f))) * 50.0f;
        float f10 = (1.7f * f7) / ((0.007f * f7) + 1.0f);
        float fLog1p = ((float) Math.log1p(((double) flRoot) * 0.0228d)) * 43.85965f;
        double d8 = (3.1415927f * f9) / 180.0f;
        return new Cam16(f9, f8, f7, c7, flRoot, fSqrt, f10, fLog1p * ((float) Math.cos(d8)), fLog1p * ((float) Math.sin(d8)));
    }

    public static Cam16 fromUcs(float f7, float f8, float f9) {
        return fromUcsInViewingConditions(f7, f8, f9, ViewingConditions.DEFAULT);
    }

    public static Cam16 fromUcsInViewingConditions(float f7, float f8, float f9, ViewingConditions viewingConditions) {
        double d7 = f8;
        double d8 = f9;
        double dExpm1 = (Math.expm1(Math.hypot(d7, d8) * 0.02280000038444996d) / 0.02280000038444996d) / ((double) viewingConditions.getFlRoot());
        double dAtan2 = Math.atan2(d8, d7) * 57.29577951308232d;
        if (dAtan2 < 0.0d) {
            dAtan2 += 360.0d;
        }
        return fromJchInViewingConditions(f7 / (1.0f - ((f7 - 100.0f) * 0.007f)), (float) dExpm1, (float) dAtan2, viewingConditions);
    }

    float distance(Cam16 cam16) {
        float jStar = getJStar() - cam16.getJStar();
        float aStar = getAStar() - cam16.getAStar();
        float bStar = getBStar() - cam16.getBStar();
        return (float) (Math.pow(Math.sqrt((jStar * jStar) + (aStar * aStar) + (bStar * bStar)), 0.63d) * 1.41d);
    }

    public float getAStar() {
        return this.astar;
    }

    public float getBStar() {
        return this.bstar;
    }

    public float getChroma() {
        return this.chroma;
    }

    public float getHue() {
        return this.hue;
    }

    public int getInt() {
        return viewed(ViewingConditions.DEFAULT);
    }

    public float getJ() {
        return this.f42842j;
    }

    public float getJStar() {
        return this.jstar;
    }

    public float getM() {
        return this.f42843m;
    }

    public float getQ() {
        return this.f42844q;
    }

    public float getS() {
        return this.f42845s;
    }

    int viewed(ViewingConditions viewingConditions) {
        float fPow = (float) Math.pow(((double) ((((double) getChroma()) == 0.0d || ((double) getJ()) == 0.0d) ? 0.0f : getChroma() / ((float) Math.sqrt(((double) getJ()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, viewingConditions.getN()), 0.73d), 1.1111111111111112d);
        double hue = (getHue() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + hue) + 3.8d)) * 0.25f;
        float aw = viewingConditions.getAw() * ((float) Math.pow(((double) getJ()) / 100.0d, (1.0d / ((double) viewingConditions.getC())) / ((double) viewingConditions.getZ())));
        float nc = fCos * 3846.1538f * viewingConditions.getNc() * viewingConditions.getNcb();
        float nbb = aw / viewingConditions.getNbb();
        float fSin = (float) Math.sin(hue);
        float fCos2 = (float) Math.cos(hue);
        float f7 = (((0.305f + nbb) * 23.0f) * fPow) / (((nc * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f8 = fCos2 * f7;
        float f9 = f7 * fSin;
        float f10 = nbb * 460.0f;
        float f11 = (((451.0f * f8) + f10) + (288.0f * f9)) / 1403.0f;
        float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
        float f13 = ((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f11) * (100.0f / viewingConditions.getFl()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f11)) * 27.13d) / (400.0d - ((double) Math.abs(f11)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f12) * (100.0f / viewingConditions.getFl()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f12)) * 27.13d) / (400.0d - ((double) Math.abs(f12)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f13) * (100.0f / viewingConditions.getFl()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13)))), 2.380952380952381d));
        float f14 = fSignum / viewingConditions.getRgbD()[0];
        float f15 = fSignum2 / viewingConditions.getRgbD()[1];
        float f16 = fSignum3 / viewingConditions.getRgbD()[2];
        float[][] fArr = CAM16RGB_TO_XYZ;
        float[] fArr2 = fArr[0];
        float f17 = (fArr2[0] * f14) + (fArr2[1] * f15) + (fArr2[2] * f16);
        float[] fArr3 = fArr[1];
        float f18 = (fArr3[0] * f14) + (fArr3[1] * f15) + (fArr3[2] * f16);
        float[] fArr4 = fArr[2];
        return ColorUtils.intFromXyzComponents(f17, f18, (f14 * fArr4[0]) + (f15 * fArr4[1]) + (f16 * fArr4[2]));
    }
}
