package com.google.android.libraries.navigation.internal.aag;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Float f7066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Float f7067b;

    public static float h(float f7, float f8, float f9, float f10) {
        return (float) Math.atan2(f9 - f7, f10 - f8);
    }

    public abstract float a(int i7);

    public abstract float b();

    public abstract float c(int i7);

    public abstract float d();

    public abstract int e();

    public abstract long f();

    public abstract void g();

    public final float i() {
        if (this.f7066a == null) {
            this.f7066a = Float.valueOf(h(a(0), c(0), a(e() - 1), c(e() - 1)));
        }
        return this.f7066a.floatValue();
    }

    public final float j() {
        if (this.f7067b == null) {
            float fA = a(0) - a(e() - 1);
            float fC = c(0) - c(e() - 1);
            this.f7067b = Float.valueOf((float) Math.sqrt((fA * fA) + (fC * fC)));
        }
        return this.f7067b.floatValue();
    }
}
