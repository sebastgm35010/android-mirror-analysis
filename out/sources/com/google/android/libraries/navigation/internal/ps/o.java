package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends bv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f32759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f32760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f32761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f32763h;

    public o(int i7, int i8, int i9, float f7, float f8, float f9, int i10, boolean z6) {
        this.f32756a = i7;
        this.f32757b = i8;
        this.f32758c = i9;
        this.f32759d = f7;
        this.f32760e = f8;
        this.f32761f = f9;
        this.f32762g = i10;
        this.f32763h = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bv
    public final float a() {
        return this.f32760e;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bv
    public final float b() {
        return this.f32759d;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bv
    public final float c() {
        return this.f32761f;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bv
    public final int d() {
        return this.f32762g;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bv
    public final int e() {
        return this.f32756a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bv) {
            bv bvVar = (bv) obj;
            if (this.f32756a == bvVar.e() && this.f32757b == bvVar.f() && this.f32758c == bvVar.g() && Float.floatToIntBits(this.f32759d) == Float.floatToIntBits(bvVar.b()) && Float.floatToIntBits(this.f32760e) == Float.floatToIntBits(bvVar.a()) && Float.floatToIntBits(this.f32761f) == Float.floatToIntBits(bvVar.c()) && this.f32762g == bvVar.d() && this.f32763h == bvVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bv
    public final int f() {
        return this.f32757b;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bv
    public final int g() {
        return this.f32758c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bv
    public final boolean h() {
        return this.f32763h;
    }

    public final int hashCode() {
        return ((((((((((((((this.f32756a ^ 1000003) * 1000003) ^ this.f32757b) * 1000003) ^ this.f32758c) * 1000003) ^ Float.floatToIntBits(this.f32759d)) * 1000003) ^ Float.floatToIntBits(this.f32760e)) * 1000003) ^ Float.floatToIntBits(this.f32761f)) * 1000003) ^ this.f32762g) * 1000003) ^ (true != this.f32763h ? 1237 : 1231);
    }
}
