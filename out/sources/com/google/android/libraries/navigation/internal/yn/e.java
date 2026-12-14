package com.google.android.libraries.navigation.internal.yn;

import com.mapbox.search.result.SearchAddress;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f40512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f40513b;

    private e(double d7, double d8) {
        this.f40512a = d7;
        this.f40513b = d8;
    }

    public static e d(double d7, double d8) {
        return new e(a.a(d7), a.a(d8));
    }

    public static e e(int i7, int i8) {
        return new e(a.b(i7), a.b(i8));
    }

    public final double a() {
        return this.f40512a * 57.29577951308232d;
    }

    public final double b() {
        return this.f40513b * 57.29577951308232d;
    }

    public final a c(e eVar) {
        double d7 = eVar.f40512a;
        double d8 = this.f40512a;
        double dSin = Math.sin((d7 - d8) * 0.5d);
        double dSin2 = Math.sin((eVar.f40513b - this.f40513b) * 0.5d);
        double dAsin = Math.asin(Math.sqrt(Math.min(1.0d, (dSin * dSin) + (dSin2 * dSin2 * Math.cos(d8) * Math.cos(d7)))));
        return new a(dAsin + dAsin);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f40512a == eVar.f40512a && this.f40513b == eVar.f40513b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f40512a) + 646;
        long jDoubleToLongBits2 = jDoubleToLongBits + (37 * jDoubleToLongBits) + Double.doubleToLongBits(this.f40513b);
        return (int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32));
    }

    public final String toString() {
        return "(" + this.f40512a + SearchAddress.SEPARATOR + this.f40513b + ")";
    }

    public e() {
        this(0.0d, 0.0d);
    }

    public e(a aVar, a aVar2) {
        this(aVar.f40493a, aVar2.f40493a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(f fVar) {
        double d7 = fVar.f40522i + 0.0d;
        double d8 = fVar.f40520g;
        double d9 = fVar.f40521h;
        this(Math.atan2(d7, Math.sqrt((d8 * d8) + (d9 * d9))), Math.atan2(d9 + 0.0d, d8 + 0.0d));
    }
}
