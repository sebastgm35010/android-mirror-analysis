package com.google.android.libraries.navigation.internal.dz;

import com.mapbox.search.result.SearchAddress;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f23457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f23458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f23459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f23460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f23461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Float f23462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Integer f23463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Integer f23464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f23465i;

    public a(float f7, float f8, float f9, float f10, float f11, Float f12, Integer num, Integer num2, g gVar) {
        this.f23457a = f7;
        this.f23458b = f8;
        this.f23459c = f9;
        this.f23460d = f10;
        this.f23461e = f11;
        this.f23462f = f12;
        this.f23463g = num;
        this.f23464h = num2;
        Objects.requireNonNull(gVar);
        this.f23465i = gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final float a() {
        return this.f23458b;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final float b() {
        return this.f23460d;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final float c() {
        return this.f23459c;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final float d() {
        return this.f23457a;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final float e() {
        return this.f23461e;
    }

    public final boolean equals(Object obj) {
        Float f7;
        Integer num;
        Integer num2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (Float.floatToIntBits(this.f23457a) == Float.floatToIntBits(hVar.d()) && Float.floatToIntBits(this.f23458b) == Float.floatToIntBits(hVar.a()) && Float.floatToIntBits(this.f23459c) == Float.floatToIntBits(hVar.c()) && Float.floatToIntBits(this.f23460d) == Float.floatToIntBits(hVar.b()) && Float.floatToIntBits(this.f23461e) == Float.floatToIntBits(hVar.e()) && ((f7 = this.f23462f) != null ? f7.equals(hVar.g()) : hVar.g() == null) && ((num = this.f23463g) != null ? num.equals(hVar.h()) : hVar.h() == null) && ((num2 = this.f23464h) != null ? num2.equals(hVar.i()) : hVar.i() == null) && this.f23465i.equals(hVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final g f() {
        return this.f23465i;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final Float g() {
        return this.f23462f;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final Integer h() {
        return this.f23463g;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((Float.floatToIntBits(this.f23457a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f23458b)) * 1000003) ^ Float.floatToIntBits(this.f23459c)) * 1000003) ^ Float.floatToIntBits(this.f23460d)) * 1000003) ^ Float.floatToIntBits(this.f23461e);
        Float f7 = this.f23462f;
        int iHashCode = ((iFloatToIntBits * 1000003) ^ (f7 == null ? 0 : f7.hashCode())) * 1000003;
        Integer num = this.f23463g;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        Integer num2 = this.f23464h;
        return ((iHashCode2 ^ (num2 != null ? num2.hashCode() : 0)) * 1000003) ^ this.f23465i.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.dz.h
    public final Integer i() {
        return this.f23464h;
    }

    public final String toString() {
        return "{" + this.f23457a + SearchAddress.SEPARATOR + this.f23458b + SearchAddress.SEPARATOR + this.f23459c + SearchAddress.SEPARATOR + this.f23460d + SearchAddress.SEPARATOR + this.f23461e + SearchAddress.SEPARATOR + this.f23462f + SearchAddress.SEPARATOR + this.f23463g + SearchAddress.SEPARATOR + this.f23464h + SearchAddress.SEPARATOR + String.valueOf(this.f23465i) + "}";
    }
}
