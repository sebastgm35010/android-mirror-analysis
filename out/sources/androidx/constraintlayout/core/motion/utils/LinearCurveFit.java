package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class LinearCurveFit extends CurveFit {
    private static final String TAG = "LinearCurveFit";
    private boolean mExtrapolate = true;
    double[] mSlopeTemp;
    private double[] mT;
    private double mTotalLength;
    private double[][] mY;

    public LinearCurveFit(double[] dArr, double[][] dArr2) {
        this.mTotalLength = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.mSlopeTemp = new double[length2];
        this.mT = dArr;
        this.mY = dArr2;
        if (length2 <= 2) {
            return;
        }
        int i7 = 0;
        double d7 = 0.0d;
        while (true) {
            double d8 = d7;
            if (i7 >= dArr.length) {
                this.mTotalLength = 0.0d;
                return;
            }
            double d9 = dArr2[i7][0];
            if (i7 > 0) {
                Math.hypot(d9 - d7, d9 - d8);
            }
            i7++;
            d7 = d9;
        }
    }

    private double getLength2D(double d7) {
        if (Double.isNaN(this.mTotalLength)) {
            return 0.0d;
        }
        double[] dArr = this.mT;
        int length = dArr.length;
        if (d7 <= dArr[0]) {
            return 0.0d;
        }
        int i7 = length - 1;
        if (d7 >= dArr[i7]) {
            return this.mTotalLength;
        }
        double dHypot = 0.0d;
        double d8 = 0.0d;
        double d9 = 0.0d;
        int i8 = 0;
        while (i8 < i7) {
            double[] dArr2 = this.mY[i8];
            double d10 = dArr2[0];
            double d11 = dArr2[1];
            if (i8 > 0) {
                dHypot += Math.hypot(d10 - d8, d11 - d9);
            }
            double[] dArr3 = this.mT;
            double d12 = dArr3[i8];
            if (d7 == d12) {
                return dHypot;
            }
            int i9 = i8 + 1;
            double d13 = dArr3[i9];
            if (d7 < d13) {
                double d14 = (d7 - d12) / (d13 - d12);
                double[][] dArr4 = this.mY;
                double[] dArr5 = dArr4[i8];
                double d15 = dArr5[0];
                double[] dArr6 = dArr4[i9];
                double d16 = 1.0d - d14;
                return dHypot + Math.hypot(d11 - ((dArr5[1] * d16) + (dArr6[1] * d14)), d10 - ((d15 * d16) + (dArr6[0] * d14)));
            }
            i8 = i9;
            d8 = d10;
            d9 = d11;
        }
        return 0.0d;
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
                double d12 = (d7 - d11) / (d10 - d11);
                while (i7 < length2) {
                    double[][] dArr4 = this.mY;
                    dArr[i7] = (dArr4[i12][i7] * (1.0d - d12)) + (dArr4[i14][i7] * d12);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double d7, double[] dArr) {
        double[] dArr2 = this.mT;
        int length = dArr2.length;
        int length2 = this.mY[0].length;
        double d8 = dArr2[0];
        if (d7 <= d8) {
            d7 = d8;
        } else {
            d8 = dArr2[length - 1];
            if (d7 >= d8) {
                d7 = d8;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            double[] dArr3 = this.mT;
            int i8 = i7 + 1;
            double d9 = dArr3[i8];
            if (d7 <= d9) {
                double d10 = d9 - dArr3[i7];
                for (int i9 = 0; i9 < length2; i9++) {
                    double[][] dArr4 = this.mY;
                    dArr[i9] = (dArr4[i8][i9] - dArr4[i7][i9]) / d10;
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

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double d7, int i7) {
        double[] dArr = this.mT;
        int length = dArr.length;
        int i8 = 0;
        double d8 = dArr[0];
        if (d7 < d8) {
            d7 = d8;
        } else {
            d8 = dArr[length - 1];
            if (d7 >= d8) {
                d7 = d8;
            }
        }
        while (i8 < length - 1) {
            double[] dArr2 = this.mT;
            int i9 = i8 + 1;
            double d9 = dArr2[i9];
            if (d7 <= d9) {
                double d10 = d9 - dArr2[i8];
                double[][] dArr3 = this.mY;
                return (dArr3[i9][i7] - dArr3[i8][i7]) / d10;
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
                double d12 = (d7 - d11) / (d10 - d11);
                while (i7 < length2) {
                    double[][] dArr3 = this.mY;
                    fArr[i7] = (float) ((dArr3[i12][i7] * (1.0d - d12)) + (dArr3[i14][i7] * d12));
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
                double d14 = (d7 - d12) / (d13 - d12);
                double[][] dArr3 = this.mY;
                return (dArr3[i8][i7] * (1.0d - d14)) + (dArr3[i11][i7] * d14);
            }
            i8 = i11;
        }
        return 0.0d;
    }
}
