package com.google.android.libraries.navigation.internal.yn;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Comparable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f40493a;

    public a(double d7) {
        this.f40493a = d7;
    }

    public static a a(double d7) {
        return new a(d7 * 0.017453292519943295d);
    }

    public static a b(int i7) {
        return a(((double) i7) * 1.0E-7d);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        double d7 = ((a) obj).f40493a;
        double d8 = this.f40493a;
        if (d8 < d7) {
            return -1;
        }
        return d8 <= d7 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && this.f40493a == ((a) obj).f40493a;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f40493a);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final String toString() {
        return (this.f40493a * 57.29577951308232d) + "d";
    }

    public a() {
        this(0.0d);
    }
}
