package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.state.WidgetFrame;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class SplineSet {
    private static final String TAG = "SplineSet";
    private int count;
    protected CurveFit mCurveFit;
    private String mType;
    protected int[] mTimePoints = new int[10];
    protected float[] mValues = new float[10];

    private static class CoreSpline extends SplineSet {
        long start;
        String type;

        public CoreSpline(String str, long j7) {
            this.type = str;
            this.start = j7;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setProperty(TypedValues typedValues, float f7) {
            typedValues.setValue(typedValues.getId(this.type), get(f7));
        }
    }

    public static class CustomSet extends SplineSet {
        String mAttributeName;
        KeyFrameArray.CustomArray mConstraintAttributeList;
        float[] mTempValues;

        public CustomSet(String str, KeyFrameArray.CustomArray customArray) {
            this.mAttributeName = str.split(",")[1];
            this.mConstraintAttributeList = customArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setPoint(int i7, float f7) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void setProperty(WidgetFrame widgetFrame, float f7) {
            this.mCurveFit.getPos(f7, this.mTempValues);
            widgetFrame.setCustomValue(this.mConstraintAttributeList.valueAt(0), this.mTempValues);
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setup(int i7) {
            int size = this.mConstraintAttributeList.size();
            int iNumberOfInterpolatedValues = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.mTempValues = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i8 = 0; i8 < size; i8++) {
                int iKeyAt = this.mConstraintAttributeList.keyAt(i8);
                CustomAttribute customAttributeValueAt = this.mConstraintAttributeList.valueAt(i8);
                dArr[i8] = ((double) iKeyAt) * 0.01d;
                customAttributeValueAt.getValuesToInterpolate(this.mTempValues);
                int i9 = 0;
                while (true) {
                    float[] fArr = this.mTempValues;
                    if (i9 < fArr.length) {
                        dArr2[i8][i9] = fArr[i9];
                        i9++;
                    }
                }
            }
            this.mCurveFit = CurveFit.get(i7, dArr, dArr2);
        }

        public void setPoint(int i7, CustomAttribute customAttribute) {
            this.mConstraintAttributeList.append(i7, customAttribute);
        }
    }

    public static class CustomSpline extends SplineSet {
        String mAttributeName;
        KeyFrameArray.CustomVar mConstraintAttributeList;
        float[] mTempValues;

        public CustomSpline(String str, KeyFrameArray.CustomVar customVar) {
            this.mAttributeName = str.split(",")[1];
            this.mConstraintAttributeList = customVar;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setPoint(int i7, float f7) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setProperty(TypedValues typedValues, float f7) {
            setProperty((MotionWidget) typedValues, f7);
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        public void setup(int i7) {
            int size = this.mConstraintAttributeList.size();
            int iNumberOfInterpolatedValues = this.mConstraintAttributeList.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.mTempValues = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i8 = 0; i8 < size; i8++) {
                int iKeyAt = this.mConstraintAttributeList.keyAt(i8);
                CustomVariable customVariableValueAt = this.mConstraintAttributeList.valueAt(i8);
                dArr[i8] = ((double) iKeyAt) * 0.01d;
                customVariableValueAt.getValuesToInterpolate(this.mTempValues);
                int i9 = 0;
                while (true) {
                    float[] fArr = this.mTempValues;
                    if (i9 < fArr.length) {
                        dArr2[i8][i9] = fArr[i9];
                        i9++;
                    }
                }
            }
            this.mCurveFit = CurveFit.get(i7, dArr, dArr2);
        }

        public void setPoint(int i7, CustomVariable customVariable) {
            this.mConstraintAttributeList.append(i7, customVariable);
        }

        public void setProperty(MotionWidget motionWidget, float f7) {
            this.mCurveFit.getPos(f7, this.mTempValues);
            this.mConstraintAttributeList.valueAt(0).setInterpolatedValue(motionWidget, this.mTempValues);
        }
    }

    private static class Sort {
        private Sort() {
        }

        static void doubleQuickSort(int[] iArr, float[] fArr, int i7, int i8) {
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

        private static int partition(int[] iArr, float[] fArr, int i7, int i8) {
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

        private static void swap(int[] iArr, float[] fArr, int i7, int i8) {
            int i9 = iArr[i7];
            iArr[i7] = iArr[i8];
            iArr[i8] = i9;
            float f7 = fArr[i7];
            fArr[i7] = fArr[i8];
            fArr[i8] = f7;
        }
    }

    public static SplineSet makeCustomSpline(String str, KeyFrameArray.CustomArray customArray) {
        return new CustomSet(str, customArray);
    }

    public static SplineSet makeCustomSplineSet(String str, KeyFrameArray.CustomVar customVar) {
        return new CustomSpline(str, customVar);
    }

    public static SplineSet makeSpline(String str, long j7) {
        return new CoreSpline(str, j7);
    }

    public float get(float f7) {
        return (float) this.mCurveFit.getPos(f7, 0);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public float getSlope(float f7) {
        return (float) this.mCurveFit.getSlope(f7, 0);
    }

    public void setPoint(int i7, float f7) {
        int[] iArr = this.mTimePoints;
        if (iArr.length < this.count + 1) {
            this.mTimePoints = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.mValues;
            this.mValues = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.mTimePoints;
        int i8 = this.count;
        iArr2[i8] = i7;
        this.mValues[i8] = f7;
        this.count = i8 + 1;
    }

    public void setProperty(TypedValues typedValues, float f7) {
        typedValues.setValue(TypedValues.AttributesType.getId(this.mType), get(f7));
    }

    public void setType(String str) {
        this.mType = str;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    public void setup(int i7) {
        int i8 = this.count;
        if (i8 == 0) {
            return;
        }
        Sort.doubleQuickSort(this.mTimePoints, this.mValues, 0, i8 - 1);
        int i9 = 1;
        for (int i10 = 1; i10 < this.count; i10++) {
            int[] iArr = this.mTimePoints;
            if (iArr[i10 - 1] != iArr[i10]) {
                i9++;
            }
        }
        double[] dArr = new double[i9];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i9, 1);
        int i11 = 0;
        for (int i12 = 0; i12 < this.count; i12++) {
            if (i12 > 0) {
                int[] iArr2 = this.mTimePoints;
                if (iArr2[i12] != iArr2[i12 - 1]) {
                    dArr[i11] = ((double) this.mTimePoints[i12]) * 0.01d;
                    dArr2[i11][0] = this.mValues[i12];
                    i11++;
                }
            } else {
                dArr[i11] = ((double) this.mTimePoints[i12]) * 0.01d;
                dArr2[i11][0] = this.mValues[i12];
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
