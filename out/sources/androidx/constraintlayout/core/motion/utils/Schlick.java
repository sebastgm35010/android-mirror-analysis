package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class Schlick extends Easing {
    private static final boolean DEBUG = false;
    double eps;
    double mS;
    double mT;

    Schlick(String str) {
        this.str = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.mS = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i7 = iIndexOf2 + 1;
        this.mT = Double.parseDouble(str.substring(i7, str.indexOf(44, i7)).trim());
    }

    private double dfunc(double d7) {
        double d8 = this.mT;
        if (d7 < d8) {
            double d9 = this.mS;
            return ((d9 * d8) * d8) / ((((d8 - d7) * d9) + d7) * ((d9 * (d8 - d7)) + d7));
        }
        double d10 = this.mS;
        return (((d8 - 1.0d) * d10) * (d8 - 1.0d)) / (((((-d10) * (d8 - d7)) - d7) + 1.0d) * ((((-d10) * (d8 - d7)) - d7) + 1.0d));
    }

    private double func(double d7) {
        double d8 = this.mT;
        return d7 < d8 ? (d8 * d7) / (d7 + (this.mS * (d8 - d7))) : ((1.0d - d8) * (d7 - 1.0d)) / ((1.0d - d7) - (this.mS * (d8 - d7)));
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double get(double d7) {
        return func(d7);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double getDiff(double d7) {
        return dfunc(d7);
    }
}
