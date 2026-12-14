package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Oscillator {
    public static final int BOUNCE = 6;
    public static final int COS_WAVE = 5;
    public static final int CUSTOM = 7;
    public static final int REVERSE_SAW_WAVE = 4;
    public static final int SAW_WAVE = 3;
    public static final int SIN_WAVE = 0;
    public static final int SQUARE_WAVE = 1;
    public static String TAG = "Oscillator";
    public static final int TRIANGLE_WAVE = 2;
    double[] mArea;
    MonotonicCurveFit mCustomCurve;
    String mCustomType;
    int mType;
    float[] mPeriod = new float[0];
    double[] mPosition = new double[0];
    double PI2 = 6.283185307179586d;
    private boolean mNormalized = false;

    public void addPoint(double d7, float f7) {
        int length = this.mPeriod.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d7);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.mPosition = Arrays.copyOf(this.mPosition, length);
        this.mPeriod = Arrays.copyOf(this.mPeriod, length);
        this.mArea = new double[length];
        double[] dArr = this.mPosition;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.mPosition[iBinarySearch] = d7;
        this.mPeriod[iBinarySearch] = f7;
        this.mNormalized = false;
    }

    double getDP(double d7) {
        if (d7 <= 0.0d) {
            d7 = 1.0E-5d;
        } else if (d7 >= 1.0d) {
            d7 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d7);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i7 = -iBinarySearch;
        int i8 = i7 - 1;
        float[] fArr = this.mPeriod;
        float f7 = fArr[i8];
        int i9 = i7 - 2;
        float f8 = fArr[i9];
        double[] dArr = this.mPosition;
        double d8 = dArr[i8];
        double d9 = dArr[i9];
        double d10 = ((double) (f7 - f8)) / (d8 - d9);
        return (d7 * d10) + (((double) f8) - (d10 * d9));
    }

    double getP(double d7) {
        if (d7 < 0.0d) {
            d7 = 0.0d;
        } else if (d7 > 1.0d) {
            d7 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d7);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i7 = -iBinarySearch;
        int i8 = i7 - 1;
        float[] fArr = this.mPeriod;
        float f7 = fArr[i8];
        int i9 = i7 - 2;
        float f8 = fArr[i9];
        double[] dArr = this.mPosition;
        double d8 = dArr[i8];
        double d9 = dArr[i9];
        double d10 = ((double) (f7 - f8)) / (d8 - d9);
        return this.mArea[i9] + ((((double) f8) - (d10 * d9)) * (d7 - d9)) + ((d10 * ((d7 * d7) - (d9 * d9))) / 2.0d);
    }

    public double getSlope(double d7, double d8, double d9) {
        double p6 = d8 + getP(d7);
        double dp = getDP(d7) + d9;
        switch (this.mType) {
            case 1:
                return 0.0d;
            case 2:
                return dp * 4.0d * Math.signum((((p6 * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return dp * 2.0d;
            case 4:
                return (-dp) * 2.0d;
            case 5:
                double d10 = this.PI2;
                return (-d10) * dp * Math.sin(d10 * p6);
            case 6:
                return dp * 4.0d * ((((p6 * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.mCustomCurve.getSlope(p6 % 1.0d, 0);
            default:
                double d11 = this.PI2;
                return dp * d11 * Math.cos(d11 * p6);
        }
    }

    public double getValue(double d7, double d8) {
        double dAbs;
        double p6 = getP(d7) + d8;
        switch (this.mType) {
            case 1:
                return Math.signum(0.5d - (p6 % 1.0d));
            case 2:
                dAbs = Math.abs((((p6 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((p6 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((p6 * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.PI2 * (d8 + p6));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((p6 * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.mCustomCurve.getPos(p6 % 1.0d, 0);
            default:
                return Math.sin(this.PI2 * p6);
        }
        return 1.0d - dAbs;
    }

    public void normalize() {
        double d7 = 0.0d;
        int i7 = 0;
        while (true) {
            float[] fArr = this.mPeriod;
            if (i7 >= fArr.length) {
                break;
            }
            d7 += (double) fArr[i7];
            i7++;
        }
        double d8 = 0.0d;
        int i8 = 1;
        while (true) {
            float[] fArr2 = this.mPeriod;
            if (i8 >= fArr2.length) {
                break;
            }
            int i9 = i8 - 1;
            float f7 = (fArr2[i9] + fArr2[i8]) / 2.0f;
            double[] dArr = this.mPosition;
            d8 += (dArr[i8] - dArr[i9]) * ((double) f7);
            i8++;
        }
        int i10 = 0;
        while (true) {
            float[] fArr3 = this.mPeriod;
            if (i10 >= fArr3.length) {
                break;
            }
            fArr3[i10] = (float) (((double) fArr3[i10]) * (d7 / d8));
            i10++;
        }
        this.mArea[0] = 0.0d;
        int i11 = 1;
        while (true) {
            float[] fArr4 = this.mPeriod;
            if (i11 >= fArr4.length) {
                this.mNormalized = true;
                return;
            }
            int i12 = i11 - 1;
            float f8 = (fArr4[i12] + fArr4[i11]) / 2.0f;
            double[] dArr2 = this.mPosition;
            double d9 = dArr2[i11] - dArr2[i12];
            double[] dArr3 = this.mArea;
            dArr3[i11] = dArr3[i12] + (d9 * ((double) f8));
            i11++;
        }
    }

    public void setType(int i7, String str) {
        this.mType = i7;
        this.mCustomType = str;
        if (str != null) {
            this.mCustomCurve = MonotonicCurveFit.buildWave(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.mPosition) + " period=" + Arrays.toString(this.mPeriod);
    }
}
