package com.google.android.libraries.navigation.internal.nz;

import com.google.android.libraries.geo.mapcore.api.model.r;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f29701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f29702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f29703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f29704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f29705e;

    public b(r rVar, float f7, float f8, f fVar, float f9) {
        this.f29701a = rVar;
        this.f29702b = f7;
        this.f29703c = f8;
        this.f29704d = fVar;
        this.f29705e = f9;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.e
    public final float a() {
        return this.f29702b;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.e
    public final float b() {
        return this.f29703c;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.e
    public final float c() {
        return this.f29705e;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.e
    public final r d() {
        return this.f29701a;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.e
    public final f e() {
        return this.f29704d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f29701a.equals(eVar.d()) && Float.floatToIntBits(this.f29702b) == Float.floatToIntBits(eVar.a()) && Float.floatToIntBits(this.f29703c) == Float.floatToIntBits(eVar.b()) && this.f29704d.equals(eVar.e()) && Float.floatToIntBits(this.f29705e) == Float.floatToIntBits(eVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.f29701a.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f29702b)) * 1000003) ^ Float.floatToIntBits(this.f29703c)) * 1000003) ^ this.f29704d.hashCode()) * 1000003) ^ Float.floatToIntBits(this.f29705e);
    }

    public final String toString() {
        f fVar = this.f29704d;
        return "CameraPosition{target=" + String.valueOf(this.f29701a) + ", bearing=" + this.f29702b + ", tilt=" + this.f29703c + ", lookAhead=" + String.valueOf(fVar) + ", zoom=" + this.f29705e + "}";
    }
}
