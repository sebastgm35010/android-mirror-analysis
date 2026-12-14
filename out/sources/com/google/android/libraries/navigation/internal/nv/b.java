package com.google.android.libraries.navigation.internal.nv;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f29528b;

    public b(float f7, boolean z6) {
        this.f29527a = f7;
        this.f29528b = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.j
    public final float a() {
        return this.f29527a;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.j
    public final boolean b() {
        return this.f29528b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (Float.floatToIntBits(this.f29527a) == Float.floatToIntBits(jVar.a()) && this.f29528b == jVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.f29527a) ^ 1000003) * 1000003) ^ (true != this.f29528b ? 1237 : 1231);
    }

    public final String toString() {
        return "CameraConfigSettings{maxCameraTilt=" + this.f29527a + ", animateCameraPositionEnabled=" + this.f29528b + "}";
    }
}
