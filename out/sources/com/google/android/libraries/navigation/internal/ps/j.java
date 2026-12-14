package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32711d;

    public j(int i7, int i8, int i9, int i10) {
        this.f32708a = i7;
        this.f32709b = i8;
        this.f32710c = i9;
        this.f32711d = i10;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.aa
    public final int a() {
        return this.f32711d;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.aa
    public final int b() {
        return this.f32708a;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.aa
    public final int c() {
        return this.f32710c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.aa
    public final int d() {
        return this.f32709b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aa) {
            aa aaVar = (aa) obj;
            if (this.f32708a == aaVar.b() && this.f32709b == aaVar.d() && this.f32710c == aaVar.c() && this.f32711d == aaVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f32708a ^ 1000003) * 1000003) ^ this.f32709b) * 1000003) ^ this.f32710c) * 1000003) ^ this.f32711d;
    }

    public final String toString() {
        return "IconPadding{paddingLeft=" + this.f32708a + ", paddingTop=" + this.f32709b + ", paddingRight=" + this.f32710c + ", paddingBottom=" + this.f32711d + "}";
    }
}
