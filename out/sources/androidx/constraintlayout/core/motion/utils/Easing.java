package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Easing {
    private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
    private static final String ANTICIPATE = "cubic(0.36, 0, 0.66, -0.56)";
    private static final String ANTICIPATE_NAME = "anticipate";
    private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
    private static final String LINEAR = "cubic(1, 1, 0, 0)";
    private static final String OVERSHOOT = "cubic(0.34, 1.56, 0.64, 1)";
    private static final String OVERSHOOT_NAME = "overshoot";
    private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
    String str = "identity";
    static Easing sDefault = new Easing();
    private static final String STANDARD_NAME = "standard";
    private static final String ACCELERATE_NAME = "accelerate";
    private static final String DECELERATE_NAME = "decelerate";
    private static final String LINEAR_NAME = "linear";
    public static String[] NAMED_EASING = {STANDARD_NAME, ACCELERATE_NAME, DECELERATE_NAME, LINEAR_NAME};

    public static Easing getInterpolator(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new CubicEasing(str);
        }
        if (str.startsWith("spline")) {
            return new StepCurve(str);
        }
        if (str.startsWith("Schlick")) {
            return new Schlick(str);
        }
        switch (str) {
            case "accelerate":
                return new CubicEasing(ACCELERATE);
            case "decelerate":
                return new CubicEasing(DECELERATE);
            case "anticipate":
                return new CubicEasing(ANTICIPATE);
            case "linear":
                return new CubicEasing(LINEAR);
            case "overshoot":
                return new CubicEasing(OVERSHOOT);
            case "standard":
                return new CubicEasing(STANDARD);
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(NAMED_EASING));
                return sDefault;
        }
    }

    public double get(double d7) {
        return d7;
    }

    public double getDiff(double d7) {
        return 1.0d;
    }

    public String toString() {
        return this.str;
    }

    static class CubicEasing extends Easing {
        private static double d_error = 1.0E-4d;
        private static double error = 0.01d;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        double f1428x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        double f1429x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        double f1430y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        double f1431y2;

        CubicEasing(String str) {
            this.str = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f1428x1 = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i7 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i7);
            this.f1430y1 = Double.parseDouble(str.substring(i7, iIndexOf3).trim());
            int i8 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i8);
            this.f1429x2 = Double.parseDouble(str.substring(i8, iIndexOf4).trim());
            int i9 = iIndexOf4 + 1;
            this.f1431y2 = Double.parseDouble(str.substring(i9, str.indexOf(41, i9)).trim());
        }

        private double getDiffX(double d7) {
            double d8 = 1.0d - d7;
            double d9 = this.f1428x1;
            double d10 = this.f1429x2;
            return (d8 * 3.0d * d8 * d9) + (d8 * 6.0d * d7 * (d10 - d9)) + (3.0d * d7 * d7 * (1.0d - d10));
        }

        private double getDiffY(double d7) {
            double d8 = 1.0d - d7;
            double d9 = this.f1430y1;
            double d10 = this.f1431y2;
            return (d8 * 3.0d * d8 * d9) + (d8 * 6.0d * d7 * (d10 - d9)) + (3.0d * d7 * d7 * (1.0d - d10));
        }

        private double getX(double d7) {
            double d8 = 1.0d - d7;
            double d9 = 3.0d * d8;
            return (this.f1428x1 * d8 * d9 * d7) + (this.f1429x2 * d9 * d7 * d7) + (d7 * d7 * d7);
        }

        private double getY(double d7) {
            double d8 = 1.0d - d7;
            double d9 = 3.0d * d8;
            return (this.f1430y1 * d8 * d9 * d7) + (this.f1431y2 * d9 * d7 * d7) + (d7 * d7 * d7);
        }

        @Override // androidx.constraintlayout.core.motion.utils.Easing
        public double get(double d7) {
            if (d7 <= 0.0d) {
                return 0.0d;
            }
            if (d7 >= 1.0d) {
                return 1.0d;
            }
            double d8 = 0.5d;
            double d9 = 0.5d;
            while (d8 > error) {
                d8 *= 0.5d;
                d9 = getX(d9) < d7 ? d9 + d8 : d9 - d8;
            }
            double d10 = d9 - d8;
            double x6 = getX(d10);
            double d11 = d9 + d8;
            double x7 = getX(d11);
            double y6 = getY(d10);
            return (((getY(d11) - y6) * (d7 - x6)) / (x7 - x6)) + y6;
        }

        @Override // androidx.constraintlayout.core.motion.utils.Easing
        public double getDiff(double d7) {
            double d8 = 0.5d;
            double d9 = 0.5d;
            while (d8 > d_error) {
                d8 *= 0.5d;
                d9 = getX(d9) < d7 ? d9 + d8 : d9 - d8;
            }
            double d10 = d9 - d8;
            double d11 = d9 + d8;
            return (getY(d11) - getY(d10)) / (getX(d11) - getX(d10));
        }

        void setup(double d7, double d8, double d9, double d10) {
            this.f1428x1 = d7;
            this.f1430y1 = d8;
            this.f1429x2 = d9;
            this.f1431y2 = d10;
        }

        public CubicEasing(double d7, double d8, double d9, double d10) {
            setup(d7, d8, d9, d10);
        }
    }
}
