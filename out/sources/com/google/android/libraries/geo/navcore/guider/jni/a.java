package com.google.android.libraries.geo.navcore.guider.jni;

import com.google.android.libraries.navigation.internal.pb.d;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f5327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f5328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f5329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f5330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f5331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f5332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f5334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5335i;

    public a(double d7, double d8, double d9, double d10, double d11, double d12, boolean z6, d dVar, boolean z7) {
        this.f5327a = d7;
        this.f5328b = d8;
        this.f5329c = d9;
        this.f5330d = d10;
        this.f5331e = d11;
        this.f5332f = d12;
        this.f5333g = z6;
        this.f5334h = dVar;
        this.f5335i = z7;
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final double a() {
        return this.f5329c;
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final double b() {
        return this.f5331e;
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final double c() {
        return this.f5332f;
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final double d() {
        return this.f5327a;
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final double e() {
        return this.f5328b;
    }

    public final boolean equals(Object obj) {
        d dVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Double.doubleToLongBits(this.f5327a) == Double.doubleToLongBits(bVar.d()) && Double.doubleToLongBits(this.f5328b) == Double.doubleToLongBits(bVar.e()) && Double.doubleToLongBits(this.f5329c) == Double.doubleToLongBits(bVar.a()) && Double.doubleToLongBits(this.f5330d) == Double.doubleToLongBits(bVar.f()) && Double.doubleToLongBits(this.f5331e) == Double.doubleToLongBits(bVar.b()) && Double.doubleToLongBits(this.f5332f) == Double.doubleToLongBits(bVar.c()) && this.f5333g == bVar.h() && ((dVar = this.f5334h) != null ? dVar.equals(bVar.g()) : bVar.g() == null) && this.f5335i == bVar.i()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final double f() {
        return this.f5330d;
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final d g() {
        return this.f5334h;
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final boolean h() {
        return this.f5333g;
    }

    public final int hashCode() {
        double d7 = this.f5327a;
        long jDoubleToLongBits = Double.doubleToLongBits(d7) ^ (Double.doubleToLongBits(d7) >>> 32);
        double d8 = this.f5328b;
        long jDoubleToLongBits2 = Double.doubleToLongBits(d8) ^ (Double.doubleToLongBits(d8) >>> 32);
        double d9 = this.f5329c;
        long jDoubleToLongBits3 = Double.doubleToLongBits(d9) ^ (Double.doubleToLongBits(d9) >>> 32);
        double d10 = this.f5330d;
        long jDoubleToLongBits4 = Double.doubleToLongBits(d10) ^ (Double.doubleToLongBits(d10) >>> 32);
        double d11 = this.f5331e;
        long jDoubleToLongBits5 = Double.doubleToLongBits(d11) ^ (Double.doubleToLongBits(d11) >>> 32);
        double d12 = this.f5332f;
        long jDoubleToLongBits6 = Double.doubleToLongBits(d12) ^ (Double.doubleToLongBits(d12) >>> 32);
        d dVar = this.f5334h;
        int i7 = (int) jDoubleToLongBits2;
        int i8 = (int) jDoubleToLongBits3;
        return ((((((((((((((((((int) jDoubleToLongBits) ^ 1000003) * 1000003) ^ i7) * 1000003) ^ i8) * 1000003) ^ ((int) jDoubleToLongBits4)) * 1000003) ^ ((int) jDoubleToLongBits5)) * 1000003) ^ ((int) jDoubleToLongBits6)) * 1000003) ^ (true != this.f5333g ? 1237 : 1231)) * 1000003) ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003) ^ (true != this.f5335i ? 1237 : 1231);
    }

    @Override // com.google.android.libraries.geo.navcore.guider.jni.b
    public final boolean i() {
        return this.f5335i;
    }

    public final String toString() {
        return "SimpleLocation{latitude=" + this.f5327a + ", longitude=" + this.f5328b + ", accuracy=" + this.f5329c + ", speed=" + this.f5330d + ", bearing=" + this.f5331e + ", bearingAccuracy=" + this.f5332f + ", inStartupConfusion=" + this.f5333g + ", level=" + String.valueOf(this.f5334h) + ", isGpsAccurate=" + this.f5335i + "}";
    }
}
