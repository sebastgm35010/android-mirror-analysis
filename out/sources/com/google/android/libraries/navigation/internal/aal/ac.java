package com.google.android.libraries.navigation.internal.aal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f7661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f7662b;

    static {
        new ac(0.0d, 0.0d);
    }

    public ac(double d7, double d8) {
        boolean z6 = false;
        if (!Double.isNaN(d7) && !Double.isNaN(d8)) {
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.aad.s.b(z6, "NaN is not a valid value: (%s,%s)", Double.valueOf(d7), Double.valueOf(d8));
        this.f7661a = d7;
        this.f7662b = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        return this.f7661a == acVar.f7661a && this.f7662b == acVar.f7662b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.f7661a), Double.valueOf(this.f7662b)});
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.aad.aj.f(this).a("x", this.f7661a).a("y", this.f7662b).toString();
    }
}
