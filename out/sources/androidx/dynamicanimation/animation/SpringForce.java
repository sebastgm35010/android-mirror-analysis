package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class SpringForce implements Force {
    public static final float DAMPING_RATIO_HIGH_BOUNCY = 0.2f;
    public static final float DAMPING_RATIO_LOW_BOUNCY = 0.75f;
    public static final float DAMPING_RATIO_MEDIUM_BOUNCY = 0.5f;
    public static final float DAMPING_RATIO_NO_BOUNCY = 1.0f;
    public static final float STIFFNESS_HIGH = 10000.0f;
    public static final float STIFFNESS_LOW = 200.0f;
    public static final float STIFFNESS_MEDIUM = 1500.0f;
    public static final float STIFFNESS_VERY_LOW = 50.0f;
    private static final double UNSET = Double.MAX_VALUE;
    private static final double VELOCITY_THRESHOLD_MULTIPLIER = 62.5d;
    private double mDampedFreq;
    double mDampingRatio;
    private double mFinalPosition;
    private double mGammaMinus;
    private double mGammaPlus;
    private boolean mInitialized;
    private final DynamicAnimation.MassState mMassState;
    double mNaturalFreq;
    private double mValueThreshold;
    private double mVelocityThreshold;

    public SpringForce() {
        this.mNaturalFreq = Math.sqrt(1500.0d);
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = UNSET;
        this.mMassState = new DynamicAnimation.MassState();
    }

    private void init() {
        if (this.mInitialized) {
            return;
        }
        if (this.mFinalPosition == UNSET) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d7 = this.mDampingRatio;
        if (d7 > 1.0d) {
            double d8 = this.mNaturalFreq;
            this.mGammaPlus = ((-d7) * d8) + (d8 * Math.sqrt((d7 * d7) - 1.0d));
            double d9 = this.mDampingRatio;
            double d10 = this.mNaturalFreq;
            this.mGammaMinus = ((-d9) * d10) - (d10 * Math.sqrt((d9 * d9) - 1.0d));
        } else if (d7 >= 0.0d && d7 < 1.0d) {
            this.mDampedFreq = this.mNaturalFreq * Math.sqrt(1.0d - (d7 * d7));
        }
        this.mInitialized = true;
    }

    @Override // androidx.dynamicanimation.animation.Force
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public float getAcceleration(float f7, float f8) {
        float finalPosition = f7 - getFinalPosition();
        double d7 = this.mNaturalFreq;
        return (float) (((-(d7 * d7)) * ((double) finalPosition)) - (((d7 * 2.0d) * this.mDampingRatio) * ((double) f8)));
    }

    public float getDampingRatio() {
        return (float) this.mDampingRatio;
    }

    public float getFinalPosition() {
        return (float) this.mFinalPosition;
    }

    public float getStiffness() {
        double d7 = this.mNaturalFreq;
        return (float) (d7 * d7);
    }

    @Override // androidx.dynamicanimation.animation.Force
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean isAtEquilibrium(float f7, float f8) {
        return ((double) Math.abs(f8)) < this.mVelocityThreshold && ((double) Math.abs(f7 - getFinalPosition())) < this.mValueThreshold;
    }

    public SpringForce setDampingRatio(@FloatRange(from = 0.0d) float f7) {
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.mDampingRatio = f7;
        this.mInitialized = false;
        return this;
    }

    public SpringForce setFinalPosition(float f7) {
        this.mFinalPosition = f7;
        return this;
    }

    public SpringForce setStiffness(@FloatRange(from = 0.0d, fromInclusive = false) float f7) {
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.mNaturalFreq = Math.sqrt(f7);
        this.mInitialized = false;
        return this;
    }

    void setValueThreshold(double d7) {
        double dAbs = Math.abs(d7);
        this.mValueThreshold = dAbs;
        this.mVelocityThreshold = dAbs * VELOCITY_THRESHOLD_MULTIPLIER;
    }

    DynamicAnimation.MassState updateValues(double d7, double d8, long j7) {
        double dCos;
        double dPow;
        init();
        double d9 = j7 / 1000.0d;
        double d10 = d7 - this.mFinalPosition;
        double d11 = this.mDampingRatio;
        if (d11 > 1.0d) {
            double d12 = this.mGammaMinus;
            double d13 = this.mGammaPlus;
            double d14 = d10 - (((d12 * d10) - d8) / (d12 - d13));
            double d15 = ((d10 * d12) - d8) / (d12 - d13);
            dPow = (Math.pow(2.718281828459045d, d12 * d9) * d14) + (Math.pow(2.718281828459045d, this.mGammaPlus * d9) * d15);
            double d16 = this.mGammaMinus;
            double dPow2 = d14 * d16 * Math.pow(2.718281828459045d, d16 * d9);
            double d17 = this.mGammaPlus;
            dCos = dPow2 + (d15 * d17 * Math.pow(2.718281828459045d, d17 * d9));
        } else if (d11 == 1.0d) {
            double d18 = this.mNaturalFreq;
            double d19 = d8 + (d18 * d10);
            double d20 = d10 + (d19 * d9);
            dPow = Math.pow(2.718281828459045d, (-d18) * d9) * d20;
            double dPow3 = d20 * Math.pow(2.718281828459045d, (-this.mNaturalFreq) * d9);
            double d21 = this.mNaturalFreq;
            dCos = (d19 * Math.pow(2.718281828459045d, (-d21) * d9)) + (dPow3 * (-d21));
        } else {
            double d22 = 1.0d / this.mDampedFreq;
            double d23 = this.mNaturalFreq;
            double d24 = d22 * ((d11 * d23 * d10) + d8);
            double dPow4 = Math.pow(2.718281828459045d, (-d11) * d23 * d9) * ((Math.cos(this.mDampedFreq * d9) * d10) + (Math.sin(this.mDampedFreq * d9) * d24));
            double d25 = this.mNaturalFreq;
            double d26 = this.mDampingRatio;
            double d27 = (-d25) * dPow4 * d26;
            double dPow5 = Math.pow(2.718281828459045d, (-d26) * d25 * d9);
            double d28 = this.mDampedFreq;
            double dSin = (-d28) * d10 * Math.sin(d28 * d9);
            double d29 = this.mDampedFreq;
            dCos = d27 + (dPow5 * (dSin + (d24 * d29 * Math.cos(d29 * d9))));
            dPow = dPow4;
        }
        DynamicAnimation.MassState massState = this.mMassState;
        massState.mValue = (float) (dPow + this.mFinalPosition);
        massState.mVelocity = (float) dCos;
        return massState;
    }

    public SpringForce(float f7) {
        this.mNaturalFreq = Math.sqrt(1500.0d);
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = UNSET;
        this.mMassState = new DynamicAnimation.MassState();
        this.mFinalPosition = f7;
    }
}
