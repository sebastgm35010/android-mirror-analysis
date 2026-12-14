package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ArcCurveFit extends CurveFit {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    Arc[] mArcs;
    private boolean mExtrapolate = true;
    private final double[] mTime;

    private static class Arc {
        private static final double EPSILON = 0.001d;
        private static final String TAG = "Arc";
        private static double[] ourPercent = new double[91];
        boolean linear;
        double mArcDistance;
        double mArcVelocity;
        double mEllipseA;
        double mEllipseB;
        double mEllipseCenterX;
        double mEllipseCenterY;
        double[] mLut;
        double mOneOverDeltaTime;
        double mTime1;
        double mTime2;
        double mTmpCosAngle;
        double mTmpSinAngle;
        boolean mVertical;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

        Arc(int i7, double d7, double d8, double d9, double d10, double d11, double d12) {
            this.linear = false;
            this.mVertical = i7 == 1;
            this.mTime1 = d7;
            this.mTime2 = d8;
            this.mOneOverDeltaTime = 1.0d / (d8 - d7);
            if (3 == i7) {
                this.linear = true;
            }
            double d13 = d11 - d9;
            double d14 = d12 - d10;
            if (!this.linear && Math.abs(d13) >= EPSILON && Math.abs(d14) >= EPSILON) {
                this.mLut = new double[101];
                boolean z6 = this.mVertical;
                this.mEllipseA = d13 * ((double) (z6 ? -1 : 1));
                this.mEllipseB = d14 * ((double) (z6 ? 1 : -1));
                this.mEllipseCenterX = z6 ? d11 : d9;
                this.mEllipseCenterY = z6 ? d10 : d12;
                buildTable(d9, d10, d11, d12);
                this.mArcVelocity = this.mArcDistance * this.mOneOverDeltaTime;
                return;
            }
            this.linear = true;
            this.mX1 = d9;
            this.mX2 = d11;
            this.mY1 = d10;
            this.mY2 = d12;
            double dHypot = Math.hypot(d14, d13);
            this.mArcDistance = dHypot;
            this.mArcVelocity = dHypot * this.mOneOverDeltaTime;
            double d15 = this.mTime2;
            double d16 = this.mTime1;
            this.mEllipseCenterX = d13 / (d15 - d16);
            this.mEllipseCenterY = d14 / (d15 - d16);
        }

        private void buildTable(double d7, double d8, double d9, double d10) {
            double dHypot;
            double d11 = d9 - d7;
            double d12 = d8 - d10;
            int i7 = 0;
            double d13 = 0.0d;
            double d14 = 0.0d;
            double d15 = 0.0d;
            while (true) {
                double[] dArr = ourPercent;
                if (i7 >= dArr.length) {
                    break;
                }
                double d16 = d13;
                double radians = Math.toRadians((((double) i7) * 90.0d) / ((double) (dArr.length - 1)));
                double dSin = Math.sin(radians) * d11;
                double dCos = Math.cos(radians) * d12;
                if (i7 > 0) {
                    dHypot = Math.hypot(dSin - d14, dCos - d15) + d16;
                    ourPercent[i7] = dHypot;
                } else {
                    dHypot = d16;
                }
                i7++;
                d15 = dCos;
                d13 = dHypot;
                d14 = dSin;
            }
            double d17 = d13;
            this.mArcDistance = d17;
            int i8 = 0;
            while (true) {
                double[] dArr2 = ourPercent;
                if (i8 >= dArr2.length) {
                    break;
                }
                dArr2[i8] = dArr2[i8] / d17;
                i8++;
            }
            int i9 = 0;
            while (true) {
                double[] dArr3 = this.mLut;
                if (i9 >= dArr3.length) {
                    return;
                }
                double length = ((double) i9) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(ourPercent, length);
                if (iBinarySearch >= 0) {
                    this.mLut[i9] = ((double) iBinarySearch) / ((double) (ourPercent.length - 1));
                } else if (iBinarySearch == -1) {
                    this.mLut[i9] = 0.0d;
                } else {
                    int i10 = -iBinarySearch;
                    int i11 = i10 - 2;
                    double[] dArr4 = ourPercent;
                    double d18 = dArr4[i11];
                    this.mLut[i9] = (((double) i11) + ((length - d18) / (dArr4[i10 - 1] - d18))) / ((double) (dArr4.length - 1));
                }
                i9++;
            }
        }

        double getDX() {
            double d7 = this.mEllipseA * this.mTmpCosAngle;
            double dHypot = this.mArcVelocity / Math.hypot(d7, (-this.mEllipseB) * this.mTmpSinAngle);
            if (this.mVertical) {
                d7 = -d7;
            }
            return d7 * dHypot;
        }

        double getDY() {
            double d7 = this.mEllipseA * this.mTmpCosAngle;
            double d8 = (-this.mEllipseB) * this.mTmpSinAngle;
            double dHypot = this.mArcVelocity / Math.hypot(d7, d8);
            return this.mVertical ? (-d8) * dHypot : d8 * dHypot;
        }

        public double getLinearDX(double d7) {
            return this.mEllipseCenterX;
        }

        public double getLinearDY(double d7) {
            return this.mEllipseCenterY;
        }

        public double getLinearX(double d7) {
            double d8 = (d7 - this.mTime1) * this.mOneOverDeltaTime;
            double d9 = this.mX1;
            return d9 + (d8 * (this.mX2 - d9));
        }

        public double getLinearY(double d7) {
            double d8 = (d7 - this.mTime1) * this.mOneOverDeltaTime;
            double d9 = this.mY1;
            return d9 + (d8 * (this.mY2 - d9));
        }

        double getX() {
            return this.mEllipseCenterX + (this.mEllipseA * this.mTmpSinAngle);
        }

        double getY() {
            return this.mEllipseCenterY + (this.mEllipseB * this.mTmpCosAngle);
        }

        double lookup(double d7) {
            if (d7 <= 0.0d) {
                return 0.0d;
            }
            if (d7 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.mLut;
            double length = d7 * ((double) (dArr.length - 1));
            int i7 = (int) length;
            double d8 = length - ((double) i7);
            double d9 = dArr[i7];
            return d9 + (d8 * (dArr[i7 + 1] - d9));
        }

        void setPoint(double d7) {
            double dLookup = lookup((this.mVertical ? this.mTime2 - d7 : d7 - this.mTime1) * this.mOneOverDeltaTime) * 1.5707963267948966d;
            this.mTmpSinAngle = Math.sin(dLookup);
            this.mTmpCosAngle = Math.cos(dLookup);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    public ArcCurveFit(int[] iArr, double[] dArr, double[][] dArr2) {
        this.mTime = dArr;
        this.mArcs = new Arc[dArr.length - 1];
        int i7 = 1;
        int i8 = 1;
        int i9 = 0;
        while (true) {
            Arc[] arcArr = this.mArcs;
            if (i9 >= arcArr.length) {
                return;
            }
            int i10 = iArr[i9];
            if (i10 == 0) {
                i8 = 3;
            } else if (i10 == 1) {
                i7 = 1;
                i8 = i7;
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (i7 != 1) {
                            i7 = 1;
                        }
                        i8 = i7;
                    }
                }
                i7 = 2;
                i8 = i7;
            }
            double d7 = dArr[i9];
            int i11 = i9 + 1;
            double d8 = dArr[i11];
            double[] dArr3 = dArr2[i9];
            double d9 = dArr3[0];
            double d10 = dArr3[1];
            double[] dArr4 = dArr2[i11];
            arcArr[i9] = new Arc(i8, d7, d8, d9, d10, dArr4[0], dArr4[1]);
            i9 = i11;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d7, double[] dArr) {
        if (this.mExtrapolate) {
            Arc[] arcArr = this.mArcs;
            Arc arc = arcArr[0];
            double d8 = arc.mTime1;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (arc.linear) {
                    dArr[0] = arc.getLinearX(d8) + (this.mArcs[0].getLinearDX(d8) * d9);
                    dArr[1] = this.mArcs[0].getLinearY(d8) + (d9 * this.mArcs[0].getLinearDY(d8));
                    return;
                } else {
                    arc.setPoint(d8);
                    dArr[0] = this.mArcs[0].getX() + (this.mArcs[0].getDX() * d9);
                    dArr[1] = this.mArcs[0].getY() + (d9 * this.mArcs[0].getDY());
                    return;
                }
            }
            if (d7 > arcArr[arcArr.length - 1].mTime2) {
                double d10 = arcArr[arcArr.length - 1].mTime2;
                double d11 = d7 - d10;
                int length = arcArr.length - 1;
                Arc arc2 = arcArr[length];
                if (arc2.linear) {
                    dArr[0] = arc2.getLinearX(d10) + (this.mArcs[length].getLinearDX(d10) * d11);
                    dArr[1] = this.mArcs[length].getLinearY(d10) + (d11 * this.mArcs[length].getLinearDY(d10));
                    return;
                } else {
                    arc2.setPoint(d7);
                    dArr[0] = this.mArcs[length].getX() + (this.mArcs[length].getDX() * d11);
                    dArr[1] = this.mArcs[length].getY() + (d11 * this.mArcs[length].getDY());
                    return;
                }
            }
        } else {
            Arc[] arcArr2 = this.mArcs;
            double d12 = arcArr2[0].mTime1;
            if (d7 < d12) {
                d7 = d12;
            }
            if (d7 > arcArr2[arcArr2.length - 1].mTime2) {
                d7 = arcArr2[arcArr2.length - 1].mTime2;
            }
        }
        int i7 = 0;
        while (true) {
            Arc[] arcArr3 = this.mArcs;
            if (i7 >= arcArr3.length) {
                return;
            }
            Arc arc3 = arcArr3[i7];
            if (d7 <= arc3.mTime2) {
                if (arc3.linear) {
                    dArr[0] = arc3.getLinearX(d7);
                    dArr[1] = this.mArcs[i7].getLinearY(d7);
                    return;
                } else {
                    arc3.setPoint(d7);
                    dArr[0] = this.mArcs[i7].getX();
                    dArr[1] = this.mArcs[i7].getY();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getSlope(double d7, double[] dArr) {
        Arc[] arcArr = this.mArcs;
        double d8 = arcArr[0].mTime1;
        if (d7 < d8) {
            d7 = d8;
        } else if (d7 > arcArr[arcArr.length - 1].mTime2) {
            d7 = arcArr[arcArr.length - 1].mTime2;
        }
        int i7 = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i7 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i7];
            if (d7 <= arc.mTime2) {
                if (arc.linear) {
                    dArr[0] = arc.getLinearDX(d7);
                    dArr[1] = this.mArcs[i7].getLinearDY(d7);
                    return;
                } else {
                    arc.setPoint(d7);
                    dArr[0] = this.mArcs[i7].getDX();
                    dArr[1] = this.mArcs[i7].getDY();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mTime;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getSlope(double d7, int i7) {
        Arc[] arcArr = this.mArcs;
        int i8 = 0;
        double d8 = arcArr[0].mTime1;
        if (d7 < d8) {
            d7 = d8;
        }
        if (d7 > arcArr[arcArr.length - 1].mTime2) {
            d7 = arcArr[arcArr.length - 1].mTime2;
        }
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i8 >= arcArr2.length) {
                return Double.NaN;
            }
            Arc arc = arcArr2[i8];
            if (d7 <= arc.mTime2) {
                if (arc.linear) {
                    if (i7 == 0) {
                        return arc.getLinearDX(d7);
                    }
                    return arc.getLinearDY(d7);
                }
                arc.setPoint(d7);
                if (i7 == 0) {
                    return this.mArcs[i8].getDX();
                }
                return this.mArcs[i8].getDY();
            }
            i8++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public void getPos(double d7, float[] fArr) {
        if (this.mExtrapolate) {
            Arc[] arcArr = this.mArcs;
            Arc arc = arcArr[0];
            double d8 = arc.mTime1;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (arc.linear) {
                    fArr[0] = (float) (arc.getLinearX(d8) + (this.mArcs[0].getLinearDX(d8) * d9));
                    fArr[1] = (float) (this.mArcs[0].getLinearY(d8) + (d9 * this.mArcs[0].getLinearDY(d8)));
                    return;
                } else {
                    arc.setPoint(d8);
                    fArr[0] = (float) (this.mArcs[0].getX() + (this.mArcs[0].getDX() * d9));
                    fArr[1] = (float) (this.mArcs[0].getY() + (d9 * this.mArcs[0].getDY()));
                    return;
                }
            }
            if (d7 > arcArr[arcArr.length - 1].mTime2) {
                double d10 = arcArr[arcArr.length - 1].mTime2;
                double d11 = d7 - d10;
                int length = arcArr.length - 1;
                Arc arc2 = arcArr[length];
                if (arc2.linear) {
                    fArr[0] = (float) (arc2.getLinearX(d10) + (this.mArcs[length].getLinearDX(d10) * d11));
                    fArr[1] = (float) (this.mArcs[length].getLinearY(d10) + (d11 * this.mArcs[length].getLinearDY(d10)));
                    return;
                } else {
                    arc2.setPoint(d7);
                    fArr[0] = (float) this.mArcs[length].getX();
                    fArr[1] = (float) this.mArcs[length].getY();
                    return;
                }
            }
        } else {
            Arc[] arcArr2 = this.mArcs;
            double d12 = arcArr2[0].mTime1;
            if (d7 < d12) {
                d7 = d12;
            } else if (d7 > arcArr2[arcArr2.length - 1].mTime2) {
                d7 = arcArr2[arcArr2.length - 1].mTime2;
            }
        }
        int i7 = 0;
        while (true) {
            Arc[] arcArr3 = this.mArcs;
            if (i7 >= arcArr3.length) {
                return;
            }
            Arc arc3 = arcArr3[i7];
            if (d7 <= arc3.mTime2) {
                if (arc3.linear) {
                    fArr[0] = (float) arc3.getLinearX(d7);
                    fArr[1] = (float) this.mArcs[i7].getLinearY(d7);
                    return;
                } else {
                    arc3.setPoint(d7);
                    fArr[0] = (float) this.mArcs[i7].getX();
                    fArr[1] = (float) this.mArcs[i7].getY();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    public double getPos(double d7, int i7) {
        double linearY;
        double linearDY;
        double y6;
        double dy;
        double linearY2;
        double linearDY2;
        int i8 = 0;
        if (this.mExtrapolate) {
            Arc[] arcArr = this.mArcs;
            Arc arc = arcArr[0];
            double d8 = arc.mTime1;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (arc.linear) {
                    if (i7 == 0) {
                        linearY2 = arc.getLinearX(d8);
                        linearDY2 = this.mArcs[0].getLinearDX(d8);
                    } else {
                        linearY2 = arc.getLinearY(d8);
                        linearDY2 = this.mArcs[0].getLinearDY(d8);
                    }
                    return linearY2 + (d9 * linearDY2);
                }
                arc.setPoint(d8);
                if (i7 == 0) {
                    y6 = this.mArcs[0].getX();
                    dy = this.mArcs[0].getDX();
                } else {
                    y6 = this.mArcs[0].getY();
                    dy = this.mArcs[0].getDY();
                }
                return y6 + (d9 * dy);
            }
            if (d7 > arcArr[arcArr.length - 1].mTime2) {
                double d10 = arcArr[arcArr.length - 1].mTime2;
                double d11 = d7 - d10;
                int length = arcArr.length - 1;
                if (i7 == 0) {
                    linearY = arcArr[length].getLinearX(d10);
                    linearDY = this.mArcs[length].getLinearDX(d10);
                } else {
                    linearY = arcArr[length].getLinearY(d10);
                    linearDY = this.mArcs[length].getLinearDY(d10);
                }
                return linearY + (d11 * linearDY);
            }
        } else {
            Arc[] arcArr2 = this.mArcs;
            double d12 = arcArr2[0].mTime1;
            if (d7 < d12) {
                d7 = d12;
            } else if (d7 > arcArr2[arcArr2.length - 1].mTime2) {
                d7 = arcArr2[arcArr2.length - 1].mTime2;
            }
        }
        while (true) {
            Arc[] arcArr3 = this.mArcs;
            if (i8 >= arcArr3.length) {
                return Double.NaN;
            }
            Arc arc2 = arcArr3[i8];
            if (d7 <= arc2.mTime2) {
                if (arc2.linear) {
                    if (i7 == 0) {
                        return arc2.getLinearX(d7);
                    }
                    return arc2.getLinearY(d7);
                }
                arc2.setPoint(d7);
                if (i7 == 0) {
                    return this.mArcs[i8].getX();
                }
                return this.mArcs[i8].getY();
            }
            i8++;
        }
    }
}
