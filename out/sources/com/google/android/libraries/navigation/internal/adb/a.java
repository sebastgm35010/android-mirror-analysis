package com.google.android.libraries.navigation.internal.adb;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f14928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f14929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f14930c;

    public a(double d7, double d8, double d9) {
        this.f14928a = d7;
        this.f14929b = d8;
        this.f14930c = d9;
    }

    @Override // com.google.android.libraries.navigation.internal.adb.b
    public final double a() {
        return this.f14930c;
    }

    @Override // com.google.android.libraries.navigation.internal.adb.b
    public final double b() {
        return this.f14928a;
    }

    @Override // com.google.android.libraries.navigation.internal.adb.b
    public final double c() {
        return this.f14929b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Double.doubleToLongBits(this.f14928a) == Double.doubleToLongBits(bVar.b()) && Double.doubleToLongBits(this.f14929b) == Double.doubleToLongBits(bVar.c()) && Double.doubleToLongBits(this.f14930c) == Double.doubleToLongBits(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        double d7 = this.f14928a;
        long jDoubleToLongBits = Double.doubleToLongBits(d7) ^ (Double.doubleToLongBits(d7) >>> 32);
        double d8 = this.f14929b;
        long jDoubleToLongBits2 = Double.doubleToLongBits(d8) ^ (Double.doubleToLongBits(d8) >>> 32);
        double d9 = this.f14930c;
        return ((((((int) jDoubleToLongBits) ^ 1000003) * 1000003) ^ ((int) jDoubleToLongBits2)) * 1000003) ^ ((int) (Double.doubleToLongBits(d9) ^ (Double.doubleToLongBits(d9) >>> 32)));
    }

    public final String toString() {
        return "S2QuantizedLocation{latitude=" + this.f14928a + ", longitude=" + this.f14929b + ", accuracyMeters=" + this.f14930c + "}";
    }
}
