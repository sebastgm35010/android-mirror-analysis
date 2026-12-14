package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public abstract class TimeCycleSplineSet {
    protected static final int CURVE_OFFSET = 2;
    protected static final int CURVE_PERIOD = 1;
    protected static final int CURVE_VALUE = 0;
    private static final String TAG = "SplineSet";
    protected static float VAL_2PI = 6.2831855f;
    protected int count;
    protected long last_time;
    protected CurveFit mCurveFit;
    protected String mType;
    protected int mWaveShape = 0;
    protected int[] mTimePoints = new int[10];
    protected float[][] mValues = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
    protected float[] mCache = new float[3];
    protected boolean mContinue = false;
    protected float last_cycle = Float.NaN;

    public static class CustomSet extends TimeCycleSplineSet {
        String mAttributeName;
        float[] mCache;
        KeyFrameArray.CustomArray mConstraintAttributeList;
        float[] mTempValues;
        KeyFrameArray.FloatArray mWaveProperties = new KeyFrameArray.FloatArray();

        public CustomSet(String str, KeyFrameArray.CustomArray customArray) {
            this.mAttributeName = str.split(",")[1];
            this.mConstraintAttributeList = customArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setPoint(int i7, float f7, float f8, int i8, float f9) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public boolean setProperty(MotionWidget motionWidget, float f7, long j7, KeyCache keyCache) {
            this.mCurveFit.getPos(f7, this.mTempValues);
            float[] fArr = this.mTempValues;
            float f8 = fArr[fArr.length - 2];
            float f9 = fArr[fArr.length - 1];
            long j8 = j7 - this.last_time;
            if (Float.isNaN(this.last_cycle)) {
                float floatValue = keyCache.getFloatValue(motionWidget, this.mAttributeName, 0);
                this.last_cycle = floatValue;
                if (Float.isNaN(floatValue)) {
                    this.last_cycle = 0.0f;
                }
            }
            float f10 = (float) ((((double) this.last_cycle) + ((j8 * 1.0E-9d) * ((double) f8))) % 1.0d);
            this.last_cycle = f10;
            this.last_time = j7;
            float fCalcWave = calcWave(f10);
            this.mContinue = false;
            int i7 = 0;
            while (true) {
                float[] fArr2 = this.mCache;
                if (i7 >= fArr2.length) {
                    break;
                }
                boolean z6 = this.mContinue;
                float f11 = this.mTempValues[i7];
                this.mContinue = z6 | (((double) f11) != 0.0d);
                fArr2[i7] = (f11 * fCalcWave) + f9;
                i7++;
            }
            motionWidget.setInterpolatedValue(this.mConstraintAttributeList.valueAt(0), this.mCache);
            if (f8 != 0.0f) {
                this.mContinue = true;
            }
            return this.mContinue;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setup(int i7) {
            int size = this.mConstraintAttributeList.size();
            int iNumberOfInterpolatedValues = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            int i8 = iNumberOfInterpolatedValues + 2;
            this.mTempValues = new float[i8];
            this.mCache = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i8);
            for (int i9 = 0; i9 < size; i9++) {
                int iKeyAt = this.mConstraintAttributeList.keyAt(i9);
                CustomAttribute customAttributeValueAt = this.mConstraintAttributeList.valueAt(i9);
                float[] fArrValueAt = this.mWaveProperties.valueAt(i9);
                dArr[i9] = ((double) iKeyAt) * 0.01d;
                customAttributeValueAt.getValuesToInterpolate(this.mTempValues);
                int i10 = 0;
                while (true) {
                    float[] fArr = this.mTempValues;
                    if (i10 < fArr.length) {
                        dArr2[i9][i10] = fArr[i10];
                        i10++;
                    }
                }
                double[] dArr3 = dArr2[i9];
                dArr3[iNumberOfInterpolatedValues] = fArrValueAt[0];
                dArr3[iNumberOfInterpolatedValues + 1] = fArrValueAt[1];
            }
            this.mCurveFit = CurveFit.get(i7, dArr, dArr2);
        }

        public void setPoint(int i7, CustomAttribute customAttribute, float f7, int i8, float f8) {
            this.mConstraintAttributeList.append(i7, customAttribute);
            this.mWaveProperties.append(i7, new float[]{f7, f8});
            this.mWaveShape = Math.max(this.mWaveShape, i8);
        }
    }

    public static class CustomVarSet extends TimeCycleSplineSet {
        String mAttributeName;
        float[] mCache;
        KeyFrameArray.CustomVar mConstraintAttributeList;
        float[] mTempValues;
        KeyFrameArray.FloatArray mWaveProperties = new KeyFrameArray.FloatArray();

        public CustomVarSet(String str, KeyFrameArray.CustomVar customVar) {
            this.mAttributeName = str.split(",")[1];
            this.mConstraintAttributeList = customVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setPoint(int i7, float f7, float f8, int i8, float f9) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public boolean setProperty(MotionWidget motionWidget, float f7, long j7, KeyCache keyCache) {
            this.mCurveFit.getPos(f7, this.mTempValues);
            float[] fArr = this.mTempValues;
            float f8 = fArr[fArr.length - 2];
            float f9 = fArr[fArr.length - 1];
            long j8 = j7 - this.last_time;
            if (Float.isNaN(this.last_cycle)) {
                float floatValue = keyCache.getFloatValue(motionWidget, this.mAttributeName, 0);
                this.last_cycle = floatValue;
                if (Float.isNaN(floatValue)) {
                    this.last_cycle = 0.0f;
                }
            }
            float f10 = (float) ((((double) this.last_cycle) + ((j8 * 1.0E-9d) * ((double) f8))) % 1.0d);
            this.last_cycle = f10;
            this.last_time = j7;
            float fCalcWave = calcWave(f10);
            this.mContinue = false;
            int i7 = 0;
            while (true) {
                float[] fArr2 = this.mCache;
                if (i7 >= fArr2.length) {
                    break;
                }
                boolean z6 = this.mContinue;
                float f11 = this.mTempValues[i7];
                this.mContinue = z6 | (((double) f11) != 0.0d);
                fArr2[i7] = (f11 * fCalcWave) + f9;
                i7++;
            }
            this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(motionWidget, this.mCache);
            if (f8 != 0.0f) {
                this.mContinue = true;
            }
            return this.mContinue;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        public void setup(int i7) {
            int size = this.mConstraintAttributeList.size();
            int iNumberOfInterpolatedValues = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            int i8 = iNumberOfInterpolatedValues + 2;
            this.mTempValues = new float[i8];
            this.mCache = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i8);
            for (int i9 = 0; i9 < size; i9++) {
                int iKeyAt = this.mConstraintAttributeList.keyAt(i9);
                CustomVariable customVariableValueAt = this.mConstraintAttributeList.valueAt(i9);
                float[] fArrValueAt = this.mWaveProperties.valueAt(i9);
                dArr[i9] = ((double) iKeyAt) * 0.01d;
                customVariableValueAt.getValuesToInterpolate(this.mTempValues);
                int i10 = 0;
                while (true) {
                    float[] fArr = this.mTempValues;
                    if (i10 < fArr.length) {
                        dArr2[i9][i10] = fArr[i10];
                        i10++;
                    }
                }
                double[] dArr3 = dArr2[i9];
                dArr3[iNumberOfInterpolatedValues] = fArrValueAt[0];
                dArr3[iNumberOfInterpolatedValues + 1] = fArrValueAt[1];
            }
            this.mCurveFit = CurveFit.get(i7, dArr, dArr2);
        }

        public void setPoint(int i7, CustomVariable customVariable, float f7, int i8, float f8) {
            this.mConstraintAttributeList.append(i7, customVariable);
            this.mWaveProperties.append(i7, new float[]{f7, f8});
            this.mWaveShape = Math.max(this.mWaveShape, i8);
        }
    }

    protected static class Sort {
        protected Sort() {
        }

        static void doubleQuickSort(int[] iArr, float[][] fArr, int i7, int i8) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i8;
            iArr2[1] = i7;
            int i9 = 2;
            while (i9 > 0) {
                int i10 = iArr2[i9 - 1];
                int i11 = i9 - 2;
                int i12 = iArr2[i11];
                if (i10 < i12) {
                    int iPartition = partition(iArr, fArr, i10, i12);
                    iArr2[i11] = iPartition - 1;
                    iArr2[i9 - 1] = i10;
                    int i13 = i9 + 1;
                    iArr2[i9] = i12;
                    i9 += 2;
                    iArr2[i13] = iPartition + 1;
                } else {
                    i9 = i11;
                }
            }
        }

        private static int partition(int[] iArr, float[][] fArr, int i7, int i8) {
            int i9 = iArr[i8];
            int i10 = i7;
            while (i7 < i8) {
                if (iArr[i7] <= i9) {
                    swap(iArr, fArr, i10, i7);
                    i10++;
                }
                i7++;
            }
            swap(iArr, fArr, i10, i8);
            return i10;
        }

        private static void swap(int[] iArr, float[][] fArr, int i7, int i8) {
            int i9 = iArr[i7];
            iArr[i7] = iArr[i8];
            iArr[i8] = i9;
            float[] fArr2 = fArr[i7];
            fArr[i7] = fArr[i8];
            fArr[i8] = fArr2;
        }
    }

    protected float calcWave(float f7) {
        float fAbs;
        switch (this.mWaveShape) {
            case 1:
                return Math.signum(f7 * VAL_2PI);
            case 2:
                fAbs = Math.abs(f7);
                break;
            case 3:
                return (((f7 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f7 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f7 * VAL_2PI);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f7 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f7 * VAL_2PI);
        }
        return 1.0f - fAbs;
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public void setPoint(int i7, float f7, float f8, int i8, float f9) {
        int[] iArr = this.mTimePoints;
        int i9 = this.count;
        iArr[i9] = i7;
        float[] fArr = this.mValues[i9];
        fArr[0] = f7;
        fArr[1] = f8;
        fArr[2] = f9;
        this.mWaveShape = Math.max(this.mWaveShape, i8);
        this.count++;
    }

    protected void setStartTime(long j7) {
        this.last_time = j7;
    }

    public void setType(String str) {
        this.mType = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    public void setup(int i7) {
        int i8 = this.count;
        if (i8 == 0) {
            System.err.println("Error no points added to " + this.mType);
            return;
        }
        Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, i8 - 1);
        int i9 = 1;
        int i10 = 0;
        while (true) {
            int[] iArr = this.mTimePoints;
            if (i9 >= iArr.length) {
                break;
            }
            if (iArr[i9] != iArr[i9 - 1]) {
                i10++;
            }
            i9++;
        }
        if (i10 == 0) {
            i10 = 1;
        }
        double[] dArr = new double[i10];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i10, 3);
        int i11 = 0;
        for (int i12 = 0; i12 < this.count; i12++) {
            if (i12 > 0) {
                int[] iArr2 = this.mTimePoints;
                if (iArr2[i12] != iArr2[i12 - 1]) {
                    dArr[i11] = ((double) this.mTimePoints[i12]) * 0.01d;
                    double[] dArr3 = dArr2[i11];
                    float[] fArr = this.mValues[i12];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i11++;
                }
            } else {
                dArr[i11] = ((double) this.mTimePoints[i12]) * 0.01d;
                double[] dArr4 = dArr2[i11];
                float[] fArr2 = this.mValues[i12];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i11++;
            }
        }
        this.mCurveFit = CurveFit.get(i7, dArr, dArr2);
    }

    public String toString() {
        String str = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i7 = 0; i7 < this.count; i7++) {
            str = str + "[" + this.mTimePoints[i7] + " , " + decimalFormat.format(this.mValues[i7]) + "] ";
        }
        return str;
    }
}
