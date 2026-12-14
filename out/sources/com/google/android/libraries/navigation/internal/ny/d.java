package com.google.android.libraries.navigation.internal.ny;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f29691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f29694d;

    public d(float f7, float f8, float f9, float f10) {
        this.f29691a = f7;
        this.f29692b = f8;
        this.f29693c = f9;
        this.f29694d = f10;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.j
    public final float a() {
        return this.f29694d;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.j
    public final float b() {
        return this.f29691a;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.j
    public final float c() {
        return this.f29693c;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.j
    public final float d() {
        return this.f29692b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (Float.floatToIntBits(this.f29691a) == Float.floatToIntBits(jVar.b()) && Float.floatToIntBits(this.f29692b) == Float.floatToIntBits(jVar.d()) && Float.floatToIntBits(this.f29693c) == Float.floatToIntBits(jVar.c()) && Float.floatToIntBits(this.f29694d) == Float.floatToIntBits(jVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.f29691a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f29692b)) * 1000003) ^ Float.floatToIntBits(this.f29693c)) * 1000003) ^ Float.floatToIntBits(this.f29694d);
    }

    public final String toString() {
        return "CalloutScreenBounds{left=" + this.f29691a + ", top=" + this.f29692b + ", right=" + this.f29693c + ", bottom=" + this.f29694d + "}";
    }
}
