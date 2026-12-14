package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.utils.Easing;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MotionPaths implements Comparable<MotionPaths> {
    public static final int CARTESIAN = 0;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    public static final int PERPENDICULAR = 1;
    public static final int SCREEN = 2;
    public static final String TAG = "MotionPaths";
    static String[] names = {"position", "x", "y", "width", "height", "pathRotate"};
    HashMap<String, CustomVariable> customAttributes;
    float height;
    int mAnimateCircleAngleTo;
    int mAnimateRelativeTo;
    int mDrawPath;
    Easing mKeyFrameEasing;
    int mMode;
    int mPathMotionArc;
    float mPathRotate;
    float mProgress;
    float mRelativeAngle;
    Motion mRelativeToController;
    double[] mTempDelta;
    double[] mTempValue;
    float position;
    float time;
    float width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f1426x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f1427y;

    public MotionPaths() {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = -1;
        this.mAnimateRelativeTo = -1;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.customAttributes = new HashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    private boolean diff(float f7, float f8) {
        if (Float.isNaN(f7) || Float.isNaN(f8)) {
            return Float.isNaN(f7) != Float.isNaN(f8);
        }
        return Math.abs(f7 - f8) > 1.0E-6f;
    }

    private static final float xRotate(float f7, float f8, float f9, float f10, float f11, float f12) {
        return (((f11 - f9) * f8) - ((f12 - f10) * f7)) + f9;
    }

    private static final float yRotate(float f7, float f8, float f9, float f10, float f11, float f12) {
        return ((f11 - f9) * f7) + ((f12 - f10) * f8) + f10;
    }

    public void applyParameters(MotionWidget motionWidget) {
        this.mKeyFrameEasing = Easing.getInterpolator(motionWidget.motion.mTransitionEasing);
        MotionWidget.Motion motion = motionWidget.motion;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mAnimateRelativeTo = motion.mAnimateRelativeTo;
        this.mPathRotate = motion.mPathRotate;
        this.mDrawPath = motion.mDrawPath;
        this.mAnimateCircleAngleTo = motion.mAnimateCircleAngleTo;
        this.mProgress = motionWidget.propertySet.mProgress;
        this.mRelativeAngle = 0.0f;
        for (String str : motionWidget.getCustomAttributeNames()) {
            CustomVariable customAttribute = motionWidget.getCustomAttribute(str);
            if (customAttribute != null && customAttribute.isContinuous()) {
                this.customAttributes.put(str, customAttribute);
            }
        }
    }

    public void configureRelativeTo(Motion motion) {
        motion.getPos(this.mProgress);
    }

    void different(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z6) {
        boolean zDiff = diff(this.f1426x, motionPaths.f1426x);
        boolean zDiff2 = diff(this.f1427y, motionPaths.f1427y);
        zArr[0] = zArr[0] | diff(this.position, motionPaths.position);
        boolean z7 = zDiff | zDiff2 | z6;
        zArr[1] = zArr[1] | z7;
        zArr[2] = z7 | zArr[2];
        zArr[3] = zArr[3] | diff(this.width, motionPaths.width);
        zArr[4] = diff(this.height, motionPaths.height) | zArr[4];
    }

    void fillStandard(double[] dArr, int[] iArr) {
        float[] fArr = {this.position, this.f1426x, this.f1427y, this.width, this.height, this.mPathRotate};
        int i7 = 0;
        for (int i8 : iArr) {
            if (i8 < 6) {
                dArr[i7] = fArr[i8];
                i7++;
            }
        }
    }

    void getBounds(int[] iArr, double[] dArr, float[] fArr, int i7) {
        float f7 = this.width;
        float f8 = this.height;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f9 = (float) dArr[i8];
            int i9 = iArr[i8];
            if (i9 == 3) {
                f7 = f9;
            } else if (i9 == 4) {
                f8 = f9;
            }
        }
        fArr[i7] = f7;
        fArr[i7 + 1] = f8;
    }

    void getCenter(double d7, int[] iArr, double[] dArr, float[] fArr, int i7) {
        float fSin = this.f1426x;
        float fCos = this.f1427y;
        float f7 = this.width;
        float f8 = this.height;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f9 = (float) dArr[i8];
            int i9 = iArr[i8];
            if (i9 == 1) {
                fSin = f9;
            } else if (i9 == 2) {
                fCos = f9;
            } else if (i9 == 3) {
                f7 = f9;
            } else if (i9 == 4) {
                f8 = f9;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr2 = new float[2];
            motion.getCenter(d7, fArr2, new float[2]);
            float f10 = fArr2[0];
            float f11 = fArr2[1];
            double d8 = f10;
            double d9 = fSin;
            double d10 = fCos;
            fSin = (float) ((d8 + (Math.sin(d10) * d9)) - ((double) (f7 / 2.0f)));
            fCos = (float) ((((double) f11) - (d9 * Math.cos(d10))) - ((double) (f8 / 2.0f)));
        }
        fArr[i7] = fSin + (f7 / 2.0f) + 0.0f;
        fArr[i7 + 1] = fCos + (f8 / 2.0f) + 0.0f;
    }

    void getCenterVelocity(double d7, int[] iArr, double[] dArr, float[] fArr, int i7) {
        float fSin = this.f1426x;
        float fCos = this.f1427y;
        float f7 = this.width;
        float f8 = this.height;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f9 = (float) dArr[i8];
            int i9 = iArr[i8];
            if (i9 == 1) {
                fSin = f9;
            } else if (i9 == 2) {
                fCos = f9;
            } else if (i9 == 3) {
                f7 = f9;
            } else if (i9 == 4) {
                f8 = f9;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr2 = new float[2];
            motion.getCenter(d7, fArr2, new float[2]);
            float f10 = fArr2[0];
            float f11 = fArr2[1];
            double d8 = f10;
            double d9 = fSin;
            double d10 = fCos;
            fSin = (float) ((d8 + (Math.sin(d10) * d9)) - ((double) (f7 / 2.0f)));
            fCos = (float) ((((double) f11) - (d9 * Math.cos(d10))) - ((double) (f8 / 2.0f)));
        }
        fArr[i7] = fSin + (f7 / 2.0f) + 0.0f;
        fArr[i7 + 1] = fCos + (f8 / 2.0f) + 0.0f;
    }

    int getCustomData(String str, double[] dArr, int i7) {
        CustomVariable customVariable = this.customAttributes.get(str);
        int i8 = 0;
        if (customVariable == null) {
            return 0;
        }
        if (customVariable.numberOfInterpolatedValues() == 1) {
            dArr[i7] = customVariable.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = customVariable.numberOfInterpolatedValues();
        float[] fArr = new float[iNumberOfInterpolatedValues];
        customVariable.getValuesToInterpolate(fArr);
        while (i8 < iNumberOfInterpolatedValues) {
            dArr[i7] = fArr[i8];
            i8++;
            i7++;
        }
        return iNumberOfInterpolatedValues;
    }

    int getCustomDataCount(String str) {
        CustomVariable customVariable = this.customAttributes.get(str);
        if (customVariable == null) {
            return 0;
        }
        return customVariable.numberOfInterpolatedValues();
    }

    void getRect(int[] iArr, double[] dArr, float[] fArr, int i7) {
        float f7 = this.f1426x;
        float fCos = this.f1427y;
        float f8 = this.width;
        float f9 = this.height;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f10 = (float) dArr[i8];
            int i9 = iArr[i8];
            if (i9 == 1) {
                f7 = f10;
            } else if (i9 == 2) {
                fCos = f10;
            } else if (i9 == 3) {
                f8 = f10;
            } else if (i9 == 4) {
                f9 = f10;
            }
        }
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float centerX = motion.getCenterX();
            float centerY = this.mRelativeToController.getCenterY();
            double d7 = f7;
            double d8 = fCos;
            float fSin = (float) ((((double) centerX) + (Math.sin(d8) * d7)) - ((double) (f8 / 2.0f)));
            fCos = (float) ((((double) centerY) - (d7 * Math.cos(d8))) - ((double) (f9 / 2.0f)));
            f7 = fSin;
        }
        float f11 = f8 + f7;
        float f12 = f9 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i7] = f7 + 0.0f;
        fArr[i7 + 1] = fCos + 0.0f;
        fArr[i7 + 2] = f11 + 0.0f;
        fArr[i7 + 3] = fCos + 0.0f;
        fArr[i7 + 4] = f11 + 0.0f;
        fArr[i7 + 5] = f12 + 0.0f;
        fArr[i7 + 6] = f7 + 0.0f;
        fArr[i7 + 7] = f12 + 0.0f;
    }

    boolean hasCustomData(String str) {
        return this.customAttributes.containsKey(str);
    }

    void initCartesian(MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f7 = motionKeyPosition.mFramePosition / 100.0f;
        this.time = f7;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        float f8 = Float.isNaN(motionKeyPosition.mPercentWidth) ? f7 : motionKeyPosition.mPercentWidth;
        float f9 = Float.isNaN(motionKeyPosition.mPercentHeight) ? f7 : motionKeyPosition.mPercentHeight;
        float f10 = motionPaths2.width;
        float f11 = motionPaths.width;
        float f12 = motionPaths2.height;
        float f13 = motionPaths.height;
        this.position = this.time;
        float f14 = motionPaths.f1426x;
        float f15 = motionPaths.f1427y;
        float f16 = (motionPaths2.f1426x + (f10 / 2.0f)) - ((f11 / 2.0f) + f14);
        float f17 = (motionPaths2.f1427y + (f12 / 2.0f)) - (f15 + (f13 / 2.0f));
        float f18 = (f10 - f11) * f8;
        float f19 = f18 / 2.0f;
        this.f1426x = (int) ((f14 + (f16 * f7)) - f19);
        float f20 = (f12 - f13) * f9;
        float f21 = f20 / 2.0f;
        this.f1427y = (int) ((f15 + (f17 * f7)) - f21);
        this.width = (int) (f11 + f18);
        this.height = (int) (f13 + f20);
        float f22 = Float.isNaN(motionKeyPosition.mPercentX) ? f7 : motionKeyPosition.mPercentX;
        float f23 = Float.isNaN(motionKeyPosition.mAltPercentY) ? 0.0f : motionKeyPosition.mAltPercentY;
        if (!Float.isNaN(motionKeyPosition.mPercentY)) {
            f7 = motionKeyPosition.mPercentY;
        }
        float f24 = Float.isNaN(motionKeyPosition.mAltPercentX) ? 0.0f : motionKeyPosition.mAltPercentX;
        this.mMode = 0;
        this.f1426x = (int) (((motionPaths.f1426x + (f22 * f16)) + (f24 * f17)) - f19);
        this.f1427y = (int) (((motionPaths.f1427y + (f16 * f23)) + (f17 * f7)) - f21);
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    void initPath(MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f7 = motionKeyPosition.mFramePosition / 100.0f;
        this.time = f7;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        float f8 = Float.isNaN(motionKeyPosition.mPercentWidth) ? f7 : motionKeyPosition.mPercentWidth;
        float f9 = Float.isNaN(motionKeyPosition.mPercentHeight) ? f7 : motionKeyPosition.mPercentHeight;
        float f10 = motionPaths2.width - motionPaths.width;
        float f11 = motionPaths2.height - motionPaths.height;
        this.position = this.time;
        if (!Float.isNaN(motionKeyPosition.mPercentX)) {
            f7 = motionKeyPosition.mPercentX;
        }
        float f12 = motionPaths.f1426x;
        float f13 = motionPaths.width;
        float f14 = motionPaths.f1427y;
        float f15 = motionPaths.height;
        float f16 = (motionPaths2.f1426x + (motionPaths2.width / 2.0f)) - ((f13 / 2.0f) + f12);
        float f17 = (motionPaths2.f1427y + (motionPaths2.height / 2.0f)) - ((f15 / 2.0f) + f14);
        float f18 = f16 * f7;
        float f19 = f10 * f8;
        float f20 = f19 / 2.0f;
        this.f1426x = (int) ((f12 + f18) - f20);
        float f21 = f7 * f17;
        float f22 = f11 * f9;
        float f23 = f22 / 2.0f;
        this.f1427y = (int) ((f14 + f21) - f23);
        this.width = (int) (f13 + f19);
        this.height = (int) (f15 + f22);
        float f24 = Float.isNaN(motionKeyPosition.mPercentY) ? 0.0f : motionKeyPosition.mPercentY;
        this.mMode = 1;
        float f25 = (int) ((motionPaths.f1426x + f18) - f20);
        float f26 = (int) ((motionPaths.f1427y + f21) - f23);
        this.f1426x = f25 + ((-f17) * f24);
        this.f1427y = f26 + (f16 * f24);
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    void initPolar(int i7, int i8, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float fMin;
        float f7;
        float f8 = motionKeyPosition.mFramePosition / 100.0f;
        this.time = f8;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        this.mMode = motionKeyPosition.mPositionType;
        float f9 = Float.isNaN(motionKeyPosition.mPercentWidth) ? f8 : motionKeyPosition.mPercentWidth;
        float f10 = Float.isNaN(motionKeyPosition.mPercentHeight) ? f8 : motionKeyPosition.mPercentHeight;
        float f11 = motionPaths2.width;
        float f12 = motionPaths.width;
        float f13 = motionPaths2.height;
        float f14 = motionPaths.height;
        this.position = this.time;
        this.width = (int) (f12 + ((f11 - f12) * f9));
        this.height = (int) (f14 + ((f13 - f14) * f10));
        int i9 = motionKeyPosition.mPositionType;
        if (i9 == 1) {
            float f15 = Float.isNaN(motionKeyPosition.mPercentX) ? f8 : motionKeyPosition.mPercentX;
            float f16 = motionPaths2.f1426x;
            float f17 = motionPaths.f1426x;
            this.f1426x = (f15 * (f16 - f17)) + f17;
            if (!Float.isNaN(motionKeyPosition.mPercentY)) {
                f8 = motionKeyPosition.mPercentY;
            }
            float f18 = motionPaths2.f1427y;
            float f19 = motionPaths.f1427y;
            this.f1427y = (f8 * (f18 - f19)) + f19;
        } else if (i9 != 2) {
            float f20 = Float.isNaN(motionKeyPosition.mPercentX) ? f8 : motionKeyPosition.mPercentX;
            float f21 = motionPaths2.f1426x;
            float f22 = motionPaths.f1426x;
            this.f1426x = (f20 * (f21 - f22)) + f22;
            if (!Float.isNaN(motionKeyPosition.mPercentY)) {
                f8 = motionKeyPosition.mPercentY;
            }
            float f23 = motionPaths2.f1427y;
            float f24 = motionPaths.f1427y;
            this.f1427y = (f8 * (f23 - f24)) + f24;
        } else {
            if (Float.isNaN(motionKeyPosition.mPercentX)) {
                float f25 = motionPaths2.f1426x;
                float f26 = motionPaths.f1426x;
                fMin = ((f25 - f26) * f8) + f26;
            } else {
                fMin = Math.min(f10, f9) * motionKeyPosition.mPercentX;
            }
            this.f1426x = fMin;
            if (Float.isNaN(motionKeyPosition.mPercentY)) {
                float f27 = motionPaths2.f1427y;
                float f28 = motionPaths.f1427y;
                f7 = (f8 * (f27 - f28)) + f28;
            } else {
                f7 = motionKeyPosition.mPercentY;
            }
            this.f1427y = f7;
        }
        this.mAnimateRelativeTo = motionPaths.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    void initScreen(int i7, int i8, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f7 = motionKeyPosition.mFramePosition / 100.0f;
        this.time = f7;
        this.mDrawPath = motionKeyPosition.mDrawPath;
        float f8 = Float.isNaN(motionKeyPosition.mPercentWidth) ? f7 : motionKeyPosition.mPercentWidth;
        float f9 = Float.isNaN(motionKeyPosition.mPercentHeight) ? f7 : motionKeyPosition.mPercentHeight;
        float f10 = motionPaths2.width;
        float f11 = motionPaths.width;
        float f12 = motionPaths2.height;
        float f13 = motionPaths.height;
        this.position = this.time;
        float f14 = motionPaths.f1426x;
        float f15 = motionPaths.f1427y;
        float f16 = motionPaths2.f1426x + (f10 / 2.0f);
        float f17 = motionPaths2.f1427y + (f12 / 2.0f);
        float f18 = (f10 - f11) * f8;
        this.f1426x = (int) ((f14 + ((f16 - ((f11 / 2.0f) + f14)) * f7)) - (f18 / 2.0f));
        float f19 = (f12 - f13) * f9;
        this.f1427y = (int) ((f15 + ((f17 - (f15 + (f13 / 2.0f))) * f7)) - (f19 / 2.0f));
        this.width = (int) (f11 + f18);
        this.height = (int) (f13 + f19);
        this.mMode = 2;
        if (!Float.isNaN(motionKeyPosition.mPercentX)) {
            this.f1426x = (int) (motionKeyPosition.mPercentX * ((int) (i7 - this.width)));
        }
        if (!Float.isNaN(motionKeyPosition.mPercentY)) {
            this.f1427y = (int) (motionKeyPosition.mPercentY * ((int) (i8 - this.height)));
        }
        this.mAnimateRelativeTo = this.mAnimateRelativeTo;
        this.mKeyFrameEasing = Easing.getInterpolator(motionKeyPosition.mTransitionEasing);
        this.mPathMotionArc = motionKeyPosition.mPathMotionArc;
    }

    void setBounds(float f7, float f8, float f9, float f10) {
        this.f1426x = f7;
        this.f1427y = f8;
        this.width = f9;
        this.height = f10;
    }

    void setDpDt(float f7, float f8, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f13 = (float) dArr[i7];
            double d7 = dArr2[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f9 = f13;
            } else if (i8 == 2) {
                f11 = f13;
            } else if (i8 == 3) {
                f10 = f13;
            } else if (i8 == 4) {
                f12 = f13;
            }
        }
        float f14 = f9 - ((0.0f * f10) / 2.0f);
        float f15 = f11 - ((0.0f * f12) / 2.0f);
        fArr[0] = (f14 * (1.0f - f7)) + (((f10 * 1.0f) + f14) * f7) + 0.0f;
        fArr[1] = (f15 * (1.0f - f8)) + (((f12 * 1.0f) + f15) * f8) + 0.0f;
    }

    void setView(float f7, MotionWidget motionWidget, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f8;
        float f9;
        float f10 = this.f1426x;
        float f11 = this.f1427y;
        float f12 = this.width;
        float f13 = this.height;
        if (iArr.length != 0 && this.mTempValue.length <= iArr[iArr.length - 1]) {
            int i7 = iArr[iArr.length - 1] + 1;
            this.mTempValue = new double[i7];
            this.mTempDelta = new double[i7];
        }
        Arrays.fill(this.mTempValue, Double.NaN);
        for (int i8 = 0; i8 < iArr.length; i8++) {
            double[] dArr4 = this.mTempValue;
            int i9 = iArr[i8];
            dArr4[i9] = dArr[i8];
            this.mTempDelta[i9] = dArr2[i8];
        }
        float f14 = Float.NaN;
        int i10 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            double[] dArr5 = this.mTempValue;
            if (i10 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i10]) && (dArr3 == null || dArr3[i10] == 0.0d)) {
                f9 = f14;
            } else {
                double d7 = dArr3 != null ? dArr3[i10] : 0.0d;
                if (!Double.isNaN(this.mTempValue[i10])) {
                    d7 = this.mTempValue[i10] + d7;
                }
                f9 = f14;
                float f19 = (float) d7;
                float f20 = (float) this.mTempDelta[i10];
                if (i10 == 1) {
                    f14 = f9;
                    f15 = f20;
                    f10 = f19;
                } else if (i10 == 2) {
                    f14 = f9;
                    f16 = f20;
                    f11 = f19;
                } else if (i10 == 3) {
                    f14 = f9;
                    f17 = f20;
                    f12 = f19;
                } else if (i10 == 4) {
                    f14 = f9;
                    f18 = f20;
                    f13 = f19;
                } else if (i10 == 5) {
                    f14 = f19;
                }
                i10++;
            }
            f14 = f9;
            i10++;
        }
        float f21 = f14;
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motion.getCenter(f7, fArr, fArr2);
            float f22 = fArr[0];
            float f23 = fArr[1];
            float f24 = fArr2[0];
            float f25 = fArr2[1];
            double d8 = f10;
            double d9 = f11;
            float fSin = (float) ((((double) f22) + (Math.sin(d9) * d8)) - ((double) (f12 / 2.0f)));
            f8 = f13;
            float fCos = (float) ((((double) f23) - (Math.cos(d9) * d8)) - ((double) (f13 / 2.0f)));
            double d10 = f15;
            double d11 = f16;
            float fSin2 = (float) (((double) f24) + (Math.sin(d9) * d10) + (Math.cos(d9) * d8 * d11));
            float fCos2 = (float) ((((double) f25) - (d10 * Math.cos(d9))) + (d8 * Math.sin(d9) * d11));
            if (dArr2.length >= 2) {
                dArr2[0] = fSin2;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f21)) {
                motionWidget.setRotationZ((float) (((double) f21) + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f10 = fSin;
            f11 = fCos;
        } else {
            f8 = f13;
            if (!Float.isNaN(f21)) {
                motionWidget.setRotationZ((float) (((double) 0.0f) + ((double) f21) + Math.toDegrees(Math.atan2(f16 + (f18 / 2.0f), f15 + (f17 / 2.0f)))));
            }
        }
        float f26 = f10 + 0.5f;
        float f27 = f11 + 0.5f;
        motionWidget.layout((int) f26, (int) f27, (int) (f26 + f12), (int) (f27 + f8));
    }

    public void setupRelative(Motion motion, MotionPaths motionPaths) {
        double d7 = ((this.f1426x + (this.width / 2.0f)) - motionPaths.f1426x) - (motionPaths.width / 2.0f);
        double d8 = ((this.f1427y + (this.height / 2.0f)) - motionPaths.f1427y) - (motionPaths.height / 2.0f);
        this.mRelativeToController = motion;
        this.f1426x = (float) Math.hypot(d8, d7);
        if (Float.isNaN(this.mRelativeAngle)) {
            this.f1427y = (float) (Math.atan2(d8, d7) + 1.5707963267948966d);
        } else {
            this.f1427y = (float) Math.toRadians(this.mRelativeAngle);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(MotionPaths motionPaths) {
        return Float.compare(this.position, motionPaths.position);
    }

    public MotionPaths(int i7, int i8, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = -1;
        this.mAnimateRelativeTo = -1;
        this.mRelativeAngle = Float.NaN;
        this.mRelativeToController = null;
        this.customAttributes = new HashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        if (motionPaths.mAnimateRelativeTo != -1) {
            initPolar(i7, i8, motionKeyPosition, motionPaths, motionPaths2);
            return;
        }
        int i9 = motionKeyPosition.mPositionType;
        if (i9 == 1) {
            initPath(motionKeyPosition, motionPaths, motionPaths2);
        } else if (i9 != 2) {
            initCartesian(motionKeyPosition, motionPaths, motionPaths2);
        } else {
            initScreen(i7, i8, motionKeyPosition, motionPaths, motionPaths2);
        }
    }

    void getCenter(double d7, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f7 = this.f1426x;
        float f8 = this.f1427y;
        float f9 = this.width;
        float f10 = this.height;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f15 = (float) dArr[i7];
            float f16 = (float) dArr2[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f7 = f15;
                f11 = f16;
            } else if (i8 == 2) {
                f8 = f15;
                f13 = f16;
            } else if (i8 == 3) {
                f9 = f15;
                f12 = f16;
            } else if (i8 == 4) {
                f10 = f15;
                f14 = f16;
            }
        }
        float f17 = 2.0f;
        float f18 = (f12 / 2.0f) + f11;
        float fCos = (f14 / 2.0f) + f13;
        Motion motion = this.mRelativeToController;
        if (motion != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            motion.getCenter(d7, fArr3, fArr4);
            float f19 = fArr3[0];
            float f20 = fArr3[1];
            float f21 = fArr4[0];
            float f22 = fArr4[1];
            double d8 = f7;
            double d9 = f8;
            float fSin = (float) ((((double) f19) + (Math.sin(d9) * d8)) - ((double) (f9 / 2.0f)));
            float fCos2 = (float) ((((double) f20) - (d8 * Math.cos(d9))) - ((double) (f10 / 2.0f)));
            double d10 = f11;
            double d11 = f13;
            float fSin2 = (float) (((double) f21) + (Math.sin(d9) * d10) + (Math.cos(d9) * d11));
            fCos = (float) ((((double) f22) - (d10 * Math.cos(d9))) + (Math.sin(d9) * d11));
            f18 = fSin2;
            f7 = fSin;
            f8 = fCos2;
            f17 = 2.0f;
        }
        fArr[0] = f7 + (f9 / f17) + 0.0f;
        fArr[1] = f8 + (f10 / f17) + 0.0f;
        fArr2[0] = f18;
        fArr2[1] = fCos;
    }
}
