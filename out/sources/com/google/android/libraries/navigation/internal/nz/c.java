package com.google.android.libraries.navigation.internal.nz;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29707b;

    public c(float f7, float f8) {
        this.f29706a = f7;
        this.f29707b = f8;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.f
    public final float a() {
        return this.f29706a;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.f
    public final float b() {
        return this.f29707b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Float.floatToIntBits(this.f29706a) == Float.floatToIntBits(fVar.a()) && Float.floatToIntBits(this.f29707b) == Float.floatToIntBits(fVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.f29706a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f29707b);
    }

    public final String toString() {
        return "LookAhead{ratioX=" + this.f29706a + ", ratioY=" + this.f29707b + "}";
    }
}
