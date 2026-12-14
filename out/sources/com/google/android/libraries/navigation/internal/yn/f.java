package com.google.android.libraries.navigation.internal.yn;

import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Comparable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f40514a = new f(1.0d, 0.0d, 0.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f40515b = new f(-1.0d, 0.0d, 0.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f40516c = new f(0.0d, 1.0d, 0.0d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f40517d = new f(0.0d, -1.0d, 0.0d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f40518e = new f(0.0d, 0.0d, 1.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f40519f = new f(0.0d, 0.0d, -1.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final double f40520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final double f40521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final double f40522i;

    public f(double d7, double d8, double d9) {
        this.f40520g = d7;
        this.f40521h = d8;
        this.f40522i = d9;
    }

    public static final f b(f fVar) {
        double d7 = fVar.f40522i;
        double d8 = fVar.f40521h;
        double d9 = fVar.f40520g;
        double dSqrt = Math.sqrt((d9 * d9) + (d8 * d8) + (d7 * d7));
        if (dSqrt != 0.0d) {
            dSqrt = 1.0d / dSqrt;
        }
        return new f(dSqrt * d9, dSqrt * d8, dSqrt * d7);
    }

    public final double a(f fVar) {
        double d7 = this.f40522i - fVar.f40522i;
        double d8 = this.f40521h - fVar.f40521h;
        double d9 = this.f40520g - fVar.f40520g;
        return Math.sqrt((d9 * d9) + (d8 * d8) + (d7 * d7));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        f fVar = (f) obj;
        double d7 = fVar.f40520g;
        double d8 = this.f40520g;
        int i7 = -1;
        if (d8 >= d7) {
            if (d7 < d8) {
                i7 = 1;
                if (d8 != d7 && this.f40521h == fVar.f40521h && this.f40522i == fVar.f40522i) {
                    return 0;
                }
            } else {
                double d9 = this.f40521h;
                double d10 = fVar.f40521h;
                if (d9 >= d10 && (d10 < d9 || this.f40522i >= fVar.f40522i)) {
                    i7 = 1;
                    if (d8 != d7) {
                    }
                }
            }
        }
        return i7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f40520g == fVar.f40520g && this.f40521h == fVar.f40521h && this.f40522i == fVar.f40522i;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(Math.abs(this.f40520g)) + 646;
        long jDoubleToLongBits2 = jDoubleToLongBits + (jDoubleToLongBits * 37) + Double.doubleToLongBits(Math.abs(this.f40521h));
        long jDoubleToLongBits3 = jDoubleToLongBits2 + (37 * jDoubleToLongBits2) + Double.doubleToLongBits(Math.abs(this.f40522i));
        return (int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32));
    }

    public final String toString() {
        return "(" + this.f40520g + SearchAddress.SEPARATOR + this.f40521h + SearchAddress.SEPARATOR + this.f40522i + ")";
    }

    public f() {
        this(0.0d, 0.0d, 0.0d);
    }
}
