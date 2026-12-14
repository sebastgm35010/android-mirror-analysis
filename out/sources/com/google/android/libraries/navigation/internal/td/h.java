package com.google.android.libraries.navigation.internal.td;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes4.dex */
final class h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Typeface f36472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f36476g;

    public h(int i7, int i8, Typeface typeface, int i9, int i10, int i11, int i12) {
        this.f36470a = i7;
        this.f36471b = i8;
        this.f36472c = typeface;
        this.f36473d = i9;
        this.f36474e = i10;
        this.f36475f = i11;
        this.f36476g = i12;
    }

    @Override // com.google.android.libraries.navigation.internal.td.r
    public final int a() {
        return this.f36475f;
    }

    @Override // com.google.android.libraries.navigation.internal.td.r
    public final int b() {
        return this.f36476g;
    }

    @Override // com.google.android.libraries.navigation.internal.td.r
    public final int c() {
        return this.f36473d;
    }

    @Override // com.google.android.libraries.navigation.internal.td.r
    public final int d() {
        return this.f36474e;
    }

    @Override // com.google.android.libraries.navigation.internal.td.r
    public final int e() {
        return this.f36470a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f36470a == rVar.e() && this.f36471b == rVar.f() && this.f36472c.equals(rVar.g()) && this.f36473d == rVar.c() && this.f36474e == rVar.d() && this.f36475f == rVar.a() && this.f36476g == rVar.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.td.r
    public final int f() {
        return this.f36471b;
    }

    @Override // com.google.android.libraries.navigation.internal.td.r
    public final Typeface g() {
        return this.f36472c;
    }

    public final int hashCode() {
        return ((((((((((((this.f36470a ^ 1000003) * 1000003) ^ this.f36471b) * 1000003) ^ this.f36472c.hashCode()) * 1000003) ^ this.f36473d) * 1000003) ^ this.f36474e) * 1000003) ^ this.f36475f) * 1000003) ^ this.f36476g;
    }

    public final String toString() {
        return "TurnCardTextAppearance{textSize=" + this.f36470a + ", textStyle=" + this.f36471b + ", typeface=" + String.valueOf(this.f36472c) + ", prepositionTextSize=" + this.f36473d + ", prepositionTextStyle=" + this.f36474e + ", nonCriticalTextSize=" + this.f36475f + ", nonCriticalTextStyle=" + this.f36476g + "}";
    }
}
