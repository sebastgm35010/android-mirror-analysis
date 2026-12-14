package com.google.android.libraries.navigation.internal.za;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends Number implements Comparable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f42223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f42224b;

    static {
        new n(0L);
        new n(1L);
        f42223a = new n(-1L);
    }

    public n(long j7) {
        this.f42224b = j7;
    }

    public static n a(String str) {
        return new n(p.c(str, 16));
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        n nVar = (n) obj;
        ar.q(nVar);
        return p.a(this.f42224b, nVar.f42224b);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        long j7 = this.f42224b;
        if (j7 >= 0) {
            return j7;
        }
        double d7 = (j7 & 1) | (j7 >>> 1);
        return d7 + d7;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof n) && this.f42224b == ((n) obj).f42224b;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        long j7 = this.f42224b;
        if (j7 >= 0) {
            return j7;
        }
        float f7 = (j7 & 1) | (j7 >>> 1);
        return f7 + f7;
    }

    public final int hashCode() {
        return k.a(this.f42224b);
    }

    @Override // java.lang.Number
    public final int intValue() {
        return (int) this.f42224b;
    }

    @Override // java.lang.Number
    public final long longValue() {
        return this.f42224b;
    }

    public final String toString() {
        ar.d(true, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", 10);
        long j7 = this.f42224b;
        if (j7 == 0) {
            return "0";
        }
        if (j7 > 0) {
            return Long.toString(j7, 10);
        }
        long j8 = (j7 >>> 1) / 5;
        char[] cArr = new char[64];
        int i7 = 63;
        cArr[63] = Character.forDigit((int) (j7 - (j8 * 10)), 10);
        while (j8 > 0) {
            i7--;
            cArr[i7] = Character.forDigit((int) (j8 % 10), 10);
            j8 /= 10;
        }
        return new String(cArr, i7, 64 - i7);
    }
}
