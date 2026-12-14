package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class MonotonicCurveFit extends CurveFit {
    private static final String TAG = "MonotonicCurveFit";
    private boolean mExtrapolate = true;
    double[] mSlopeTemp;
    private double[] mT;
    private double[][] mTangent;
    private double[][] mY;

    public MonotonicCurveFit(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.mSlopeTemp = new double[length2];
        int i7 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i7, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i8 = 0; i8 < length2; i8++) {
            int i9 = 0;
            while (i9 < i7) {
                int i10 = i9 + 1;
                double d7 = dArr[i10] - dArr[i9];
                double[] dArr5 = dArr3[i9];
                double d8 = (dArr2[i10][i8] - dArr2[i9][i8]) / d7;
                dArr5[i8] = d8;
                if (i9 == 0) {
                    dArr4[i9][i8] = d8;
                } else {
                    dArr4[i9][i8] = (dArr3[i9 - 1][i8] + d8) * 0.5d;
                }
                i9 = i10;
            }
            dArr4[i7][i8] = dArr3[length - 2][i8];
        }
        for (int i11 = 0; i11 < i7; i11++) {
            for (int i12 = 0; i12 < length2; i12++) {
                double d9 = dArr3[i11][i12];
                if (d9 == 0.0d) {
                    dArr4[i11][i12] = 0.0d;
                    dArr4[i11 + 1][i12] = 0.0d;
                } else {
                    double d10 = dArr4[i11][i12] / d9;
                    int i13 = i11 + 1;
                    double d11 = dArr4[i13][i12] / d9;
                    double dHypot = Math.hypot(d10, d11);
                    if (dHypot > 9.0d) {
                        double d12 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i11];
                        double[] dArr7 = dArr3[i11];
                        dArr6[i12] = d10 * d12 * dArr7[i12];
                        dArr4[i13][i12] = d12 * d11 * dArr7[i12];
                    }
                }
            }
        }
        this.mT = dArr;
        this.mY = dArr2;
        this.mTangent = dArr4;
    }

    public static MonotonicCurveFit buildWave(String str) {
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i7 = 0;
        while (iIndexOf2 != -1) {
            dArr[i7] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i7++;
        }
        dArr[i7] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        return buildWave(Arrays.copyOf(dArr, i7 + 1));
    }

    private static double diff(double d7, double d8, double d9, double d10, double d11, double d12) {
        double d13 = d8 * d8;
        double d14 = d8 * 6.0d;
        double d15 = 3.0d * d7;
        return ((((((((((-6.0d) * d13) * d10) + (d14 * d10)) + ((6.0d * d13) * d9)) - (d14 * d9)) + ((d15 * d12) * d13)) + ((d15 * d11) * d13)) - (((2.0d * d7) * d12) * d8)) - (((4.0d * d7) * d11) * d8)) + (d7 * d11);
    }

    private static double interpolate(double d7, double d8, double d9, double d10, double d11, double d12) {
        double d13 = d8 * d8;
        double d14 = d13 * d8;
        double d15 = 3.0d * d13;
        double d16 = ((((((-2.0d) * d14) * d10) + (d15 * d10)) + ((d14 * 2.0d) * d9)) - (d15 * d9)) + d9;
        double d17 = d7 * d12;
        double d18 = d7 * d11;
        return ((((d16 + (d17 * d14)) + (d14 * d18)) - (d17 * d13)) - (((d7 * 2.0d) * d11) * d13)) + (d18 * d8);
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d7, double[] dArr) {
        double[] dArr2 = this.mT;
        int length = dArr2.length;
        int i7 = 0;
        int length2 = this.mY[0].length;
        if (this.mExtrapolate) {
            double d8 = dArr2[0];
            if (d7 <= d8) {
                getSlope(d8, this.mSlopeTemp);
                for (int i8 = 0; i8 < length2; i8++) {
                    dArr[i8] = this.mY[0][i8] + ((d7 - this.mT[0]) * this.mSlopeTemp[i8]);
                }
                return;
            }
            int i9 = length - 1;
            double d9 = dArr2[i9];
            if (d7 >= d9) {
                getSlope(d9, this.mSlopeTemp);
                while (i7 < length2) {
                    dArr[i7] = this.mY[i9][i7] + ((d7 - this.mT[i9]) * this.mSlopeTemp[i7]);
                    i7++;
                }
                return;
            }
        } else {
            if (d7 <= dArr2[0]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    dArr[i10] = this.mY[0][i10];
                }
                return;
            }
            int i11 = length - 1;
            if (d7 >= dArr2[i11]) {
                while (i7 < length2) {
                    dArr[i7] = this.mY[i11][i7];
                    i7++;
                }
                return;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            if (d7 == this.mT[i12]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    dArr[i13] = this.mY[i12][i13];
                }
            }
            double[] dArr3 = this.mT;
            int i14 = i12 + 1;
            double d10 = dArr3[i14];
            if (d7 < d10) {
                double d11 = dArr3[i12];
                double d12 = d10 - d11;
                double d13 = (d7 - d11) / d12;
                while (i7 < length2) {
                    double[][] dArr4 = this.mY;
                    double d14 = dArr4[i12][i7];
                    double d15 = dArr4[i14][i7];
                    double[][] dArr5 = this.mTangent;
                    dArr[i7] = interpolate(d12, d13, d14, d15, dArr5[i12][i7], dArr5[i14][i7]);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double d7, double[] dArr) {
        double[] dArr2 = this.mT;
        int length = dArr2.length;
        int length2 = this.mY[0].length;
        double d8 = dArr2[0];
        if (d7 > d8) {
            d8 = dArr2[length - 1];
            if (d7 < d8) {
                d8 = d7;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            double[] dArr3 = this.mT;
            int i8 = i7 + 1;
            double d9 = dArr3[i8];
            if (d8 <= d9) {
                double d10 = dArr3[i7];
                double d11 = d9 - d10;
                double d12 = (d8 - d10) / d11;
                for (int i9 = 0; i9 < length2; i9++) {
                    double[][] dArr4 = this.mY;
                    double d13 = dArr4[i7][i9];
                    double d14 = dArr4[i8][i9];
                    double[][] dArr5 = this.mTangent;
                    dArr[i9] = diff(d11, d12, d13, d14, dArr5[i7][i9], dArr5[i8][i9]) / d11;
                }
                return;
            }
            i7 = i8;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mT;
    }

    private static MonotonicCurveFit buildWave(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d7 = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            double d8 = dArr[i7];
            int i8 = i7 + length2;
            dArr2[i8][0] = d8;
            double d9 = ((double) i7) * d7;
            dArr3[i8] = d9;
            if (i7 > 0) {
                int i9 = (length2 * 2) + i7;
                dArr2[i9][0] = d8 + 1.0d;
                dArr3[i9] = d9 + 1.0d;
                int i10 = i7 - 1;
                dArr2[i10][0] = (d8 - 1.0d) - d7;
                dArr3[i10] = (d9 - 1.0d) - d7;
            }
        }
        return new MonotonicCurveFit(dArr3, dArr2);
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double d7, int i7) {
        double[] dArr = this.mT;
        int length = dArr.length;
        int i8 = 0;
        double d8 = dArr[0];
        if (d7 >= d8) {
            d8 = dArr[length - 1];
            if (d7 < d8) {
                d8 = d7;
            }
        }
        while (i8 < length - 1) {
            double[] dArr2 = this.mT;
            int i9 = i8 + 1;
            double d9 = dArr2[i9];
            if (d8 <= d9) {
                double d10 = dArr2[i8];
                double d11 = d9 - d10;
                double[][] dArr3 = this.mY;
                double d12 = dArr3[i8][i7];
                double d13 = dArr3[i9][i7];
                double[][] dArr4 = this.mTangent;
                return diff(d11, (d8 - d10) / d11, d12, d13, dArr4[i8][i7], dArr4[i9][i7]) / d11;
            }
            i8 = i9;
        }
        return 0.0d;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d7, float[] fArr) {
        double[] dArr = this.mT;
        int length = dArr.length;
        int i7 = 0;
        int length2 = this.mY[0].length;
        if (this.mExtrapolate) {
            double d8 = dArr[0];
            if (d7 <= d8) {
                getSlope(d8, this.mSlopeTemp);
                for (int i8 = 0; i8 < length2; i8++) {
                    fArr[i8] = (float) (this.mY[0][i8] + ((d7 - this.mT[0]) * this.mSlopeTemp[i8]));
                }
                return;
            }
            int i9 = length - 1;
            double d9 = dArr[i9];
            if (d7 >= d9) {
                getSlope(d9, this.mSlopeTemp);
                while (i7 < length2) {
                    fArr[i7] = (float) (this.mY[i9][i7] + ((d7 - this.mT[i9]) * this.mSlopeTemp[i7]));
                    i7++;
                }
                return;
            }
        } else {
            if (d7 <= dArr[0]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    fArr[i10] = (float) this.mY[0][i10];
                }
                return;
            }
            int i11 = length - 1;
            if (d7 >= dArr[i11]) {
                while (i7 < length2) {
                    fArr[i7] = (float) this.mY[i11][i7];
                    i7++;
                }
                return;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            if (d7 == this.mT[i12]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    fArr[i13] = (float) this.mY[i12][i13];
                }
            }
            double[] dArr2 = this.mT;
            int i14 = i12 + 1;
            double d10 = dArr2[i14];
            if (d7 < d10) {
                double d11 = dArr2[i12];
                double d12 = d10 - d11;
                double d13 = (d7 - d11) / d12;
                while (i7 < length2) {
                    double[][] dArr3 = this.mY;
                    double d14 = dArr3[i12][i7];
                    double d15 = dArr3[i14][i7];
                    double[][] dArr4 = this.mTangent;
                    fArr[i7] = (float) interpolate(d12, d13, d14, d15, dArr4[i12][i7], dArr4[i14][i7]);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getPos(double d7, int i7) {
        double d8;
        double d9;
        double slope;
        double[] dArr = this.mT;
        int length = dArr.length;
        int i8 = 0;
        if (this.mExtrapolate) {
            double d10 = dArr[0];
            if (d7 <= d10) {
                d8 = this.mY[0][i7];
                d9 = d7 - d10;
                slope = getSlope(d10, i7);
            } else {
                int i9 = length - 1;
                double d11 = dArr[i9];
                if (d7 >= d11) {
                    d8 = this.mY[i9][i7];
                    d9 = d7 - d11;
                    slope = getSlope(d11, i7);
                }
            }
            return d8 + (d9 * slope);
        }
        if (d7 <= dArr[0]) {
            return this.mY[0][i7];
        }
        int i10 = length - 1;
        if (d7 >= dArr[i10]) {
            return this.mY[i10][i7];
        }
        while (i8 < length - 1) {
            double[] dArr2 = this.mT;
            double d12 = dArr2[i8];
            if (d7 == d12) {
                return this.mY[i8][i7];
            }
            int i11 = i8 + 1;
            double d13 = dArr2[i11];
            if (d7 < d13) {
                double d14 = d13 - d12;
                double d15 = (d7 - d12) / d14;
                double[][] dArr3 = this.mY;
                double d16 = dArr3[i8][i7];
                double d17 = dArr3[i11][i7];
                double[][] dArr4 = this.mTangent;
                return interpolate(d14, d15, d16, d17, dArr4[i8][i7], dArr4[i11][i7]);
            }
            i8 = i11;
        }
        return 0.0d;
    }
}
