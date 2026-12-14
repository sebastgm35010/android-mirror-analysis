package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class SpringStopEngine implements StopEngine {
    private static final double UNSET = Double.MAX_VALUE;
    private float mLastTime;
    private double mLastVelocity;
    private float mMass;
    private float mPos;
    private double mStiffness;
    private float mStopThreshold;
    private double mTargetPos;
    private float mV;
    double mDamping = 0.5d;
    private boolean mInitialized = false;
    private int mBoundaryMode = 0;

    private void compute(double d7) {
        double d8 = this.mStiffness;
        double d9 = this.mDamping;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d8 / ((double) this.mMass)) * d7) * 4.0d)) + 1.0d);
        double d10 = d7 / ((double) iSqrt);
        int i7 = 0;
        while (i7 < iSqrt) {
            float f7 = this.mPos;
            double d11 = this.mTargetPos;
            float f8 = this.mV;
            double d12 = d8;
            double d13 = ((-d8) * (((double) f7) - d11)) - (((double) f8) * d9);
            float f9 = this.mMass;
            double d14 = d9;
            double d15 = ((double) f8) + (((d13 / ((double) f9)) * d10) / 2.0d);
            double d16 = ((((-((((double) f7) + ((d10 * d15) / 2.0d)) - d11)) * d12) - (d15 * d14)) / ((double) f9)) * d10;
            float f10 = (float) (((double) f8) + d16);
            this.mV = f10;
            float f11 = (float) (((double) f7) + ((((double) f8) + (d16 / 2.0d)) * d10));
            this.mPos = f11;
            int i8 = this.mBoundaryMode;
            if (i8 > 0) {
                if (f11 < 0.0f && (i8 & 1) == 1) {
                    this.mPos = -f11;
                    this.mV = -f10;
                }
                float f12 = this.mPos;
                if (f12 > 1.0f && (i8 & 2) == 2) {
                    this.mPos = 2.0f - f12;
                    this.mV = -this.mV;
                }
            }
            i7++;
            d8 = d12;
            d9 = d14;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public String debug(String str, float f7) {
        return null;
    }

    public float getAcceleration() {
        double d7 = this.mStiffness;
        return ((float) (((-d7) * (((double) this.mPos) - this.mTargetPos)) - (this.mDamping * ((double) this.mV)))) / this.mMass;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getInterpolation(float f7) {
        compute(f7 - this.mLastTime);
        this.mLastTime = f7;
        return this.mPos;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity() {
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public boolean isStopped() {
        double d7 = ((double) this.mPos) - this.mTargetPos;
        double d8 = this.mStiffness;
        double d9 = this.mV;
        return Math.sqrt((((d9 * d9) * ((double) this.mMass)) + ((d8 * d7) * d7)) / d8) <= ((double) this.mStopThreshold);
    }

    void log(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "() ";
        System.out.println(str2 + str);
    }

    public void springConfig(float f7, float f8, float f9, float f10, float f11, float f12, float f13, int i7) {
        this.mTargetPos = f8;
        this.mDamping = f12;
        this.mInitialized = false;
        this.mPos = f7;
        this.mLastVelocity = f9;
        this.mStiffness = f11;
        this.mMass = f10;
        this.mStopThreshold = f13;
        this.mBoundaryMode = i7;
        this.mLastTime = 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.StopEngine
    public float getVelocity(float f7) {
        return this.mV;
    }
}
