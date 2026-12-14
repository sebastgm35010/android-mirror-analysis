package com.google.android.libraries.navigation.internal.ps;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class i extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f32702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f32705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f32706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final aa f32707h;

    public i(String str, byte[] bArr, int i7, int i8, int i9, int i10, aa aaVar) {
        this.f32701b = str;
        this.f32702c = bArr;
        this.f32703d = i7;
        this.f32704e = i8;
        this.f32705f = i9;
        this.f32706g = i10;
        this.f32707h = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.z
    public final int a() {
        return this.f32706g;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.z
    public final int b() {
        return this.f32705f;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.z
    public final int c() {
        return this.f32704e;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.z
    public final int d() {
        return this.f32703d;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.z
    public final aa e() {
        return this.f32707h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f32701b.equals(zVar.f())) {
                if (Arrays.equals(this.f32702c, zVar instanceof i ? ((i) zVar).f32702c : zVar.g()) && this.f32703d == zVar.d() && this.f32704e == zVar.c() && this.f32705f == zVar.b() && this.f32706g == zVar.a() && this.f32707h.equals(zVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.z
    public final String f() {
        return this.f32701b;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.z
    public final byte[] g() {
        return this.f32702c;
    }

    public final int hashCode() {
        return ((((((((((((this.f32701b.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f32702c)) * 1000003) ^ this.f32703d) * 1000003) ^ this.f32704e) * 1000003) ^ this.f32705f) * 1000003) ^ this.f32706g) * 1000003) ^ this.f32707h.hashCode();
    }

    public final String toString() {
        aa aaVar = this.f32707h;
        return "IconLayer{url=" + this.f32701b + ", binaryData=" + Arrays.toString(this.f32702c) + ", urlDataBindingKey=" + this.f32703d + ", highlightColorRgb=" + this.f32704e + ", highlightColorDataBindingKey=" + this.f32705f + ", colorFilterArgb=" + this.f32706g + ", padding=" + String.valueOf(aaVar) + "}";
    }
}
