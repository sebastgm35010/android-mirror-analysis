package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f40618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f40619b;

    public f(g gVar) {
        Double dValueOf = Double.valueOf(0.5d);
        ar.f(true, "randomnessFactor (%s) must be >= 0.0", dValueOf);
        ar.f(true, "randomnessFactor (%s) must be <= 1.0", dValueOf);
        this.f40618a = gVar;
        this.f40619b = 0.5d;
    }

    private static final long f(long j7) {
        double dRandom = Math.random() - 0.5d;
        long j8 = (long) ((dRandom + dRandom) * j7 * 0.5d);
        boolean z6 = (j7 ^ j8) < 0;
        long j9 = j8 + j7;
        return z6 | ((j7 ^ j9) >= 0) ? j9 : ((j9 >>> 63) ^ 1) + Long.MAX_VALUE;
    }

    @Override // com.google.android.libraries.navigation.internal.yr.g
    public final long a(int i7) {
        long jA = this.f40618a.a(i7);
        return jA <= 0 ? jA : f(jA);
    }

    @Override // com.google.android.libraries.navigation.internal.yr.g
    public final long c(int i7, long j7) {
        long jC = this.f40618a.c(i7, j7);
        return jC <= 0 ? jC : f(jC);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f) && this.f40618a.equals(((f) obj).f40618a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f40618a, Double.valueOf(0.5d)});
    }

    public final String toString() {
        return this.f40618a.toString() + ".withRandomization(0.5)";
    }
}
