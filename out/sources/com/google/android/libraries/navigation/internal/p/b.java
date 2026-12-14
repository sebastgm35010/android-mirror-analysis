package com.google.android.libraries.navigation.internal.p;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f30948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f30949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f30950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f30951d;

    public b(float f7, float f8, float f9, float f10) {
        this.f30948a = f7;
        this.f30949b = f8;
        this.f30950c = f9;
        this.f30951d = f10;
    }

    @Override // com.google.android.libraries.navigation.internal.p.d
    public final float a() {
        return this.f30951d;
    }

    @Override // com.google.android.libraries.navigation.internal.p.d
    public final float b() {
        return this.f30948a;
    }

    @Override // com.google.android.libraries.navigation.internal.p.d
    public final float c() {
        return this.f30950c;
    }

    @Override // com.google.android.libraries.navigation.internal.p.d
    public final float d() {
        return this.f30949b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Float.floatToIntBits(this.f30948a) == Float.floatToIntBits(dVar.b()) && Float.floatToIntBits(this.f30949b) == Float.floatToIntBits(dVar.d()) && Float.floatToIntBits(this.f30950c) == Float.floatToIntBits(dVar.c()) && Float.floatToIntBits(this.f30951d) == Float.floatToIntBits(dVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((Float.floatToIntBits(this.f30948a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f30949b)) * 1000003) ^ Float.floatToIntBits(this.f30950c)) * 1000003) ^ Float.floatToIntBits(this.f30951d);
    }

    public final String toString() {
        return "{" + this.f30948a + SearchAddress.SEPARATOR + this.f30949b + SearchAddress.SEPARATOR + this.f30950c + SearchAddress.SEPARATOR + this.f30951d + "}";
    }
}
