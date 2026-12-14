package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.ik;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bm f32732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f32736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f32737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f32738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f32740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f32741k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f32742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final er f32743m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f32744n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f32745o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f32746q;

    public m(int i7, bm bmVar, int i8, int i9, int i10, float f7, float f8, float f9, int i11, int i12, int i13, float f10, er erVar, int i14, boolean z6, boolean z7) {
        this.f32731a = i7;
        this.f32732b = bmVar;
        this.f32733c = i8;
        this.f32734d = i9;
        this.f32735e = i10;
        this.f32736f = f7;
        this.f32737g = f8;
        this.f32738h = f9;
        this.f32739i = i11;
        this.f32740j = i12;
        this.f32741k = i13;
        this.f32742l = f10;
        this.f32743m = erVar;
        this.f32745o = i14;
        this.f32744n = z6;
        this.f32746q = z7;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final float a() {
        return this.f32742l;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final float b() {
        return this.f32736f;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final float c() {
        return this.f32737g;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final float d() {
        return this.f32738h;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final int e() {
        return this.f32741k;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bt) {
            bt btVar = (bt) obj;
            if (this.f32731a == btVar.k() && this.f32732b.equals(btVar.l()) && this.f32733c == btVar.i() && this.f32734d == btVar.j() && this.f32735e == btVar.h() && Float.floatToIntBits(this.f32736f) == Float.floatToIntBits(btVar.b()) && Float.floatToIntBits(this.f32737g) == Float.floatToIntBits(btVar.c()) && Float.floatToIntBits(this.f32738h) == Float.floatToIntBits(btVar.d()) && this.f32739i == btVar.f() && this.f32740j == btVar.g() && this.f32741k == btVar.e() && Float.floatToIntBits(this.f32742l) == Float.floatToIntBits(btVar.a()) && ht.i(this.f32743m, btVar.m())) {
                int i7 = this.f32745o;
                boolean z6 = i7 == btVar.p();
                if (i7 == 0) {
                    throw null;
                }
                if (z6 && this.f32744n == btVar.n() && this.f32746q == btVar.o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final int f() {
        return this.f32739i;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final int g() {
        return this.f32740j;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final int h() {
        return this.f32735e;
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((((((((this.f32731a ^ 1000003) * 1000003) ^ this.f32732b.hashCode()) * 1000003) ^ this.f32733c) * 1000003) ^ this.f32734d) * 1000003) ^ this.f32735e) * 1000003) ^ Float.floatToIntBits(this.f32736f)) * 1000003) ^ Float.floatToIntBits(this.f32737g)) * 1000003) ^ Float.floatToIntBits(this.f32738h)) * 1000003) ^ this.f32739i) * 1000003) ^ this.f32740j) * 1000003) ^ this.f32741k) * 1000003) ^ Float.floatToIntBits(this.f32742l)) * 1000003) ^ this.f32743m.hashCode()) * 1000003) ^ ik.a(this.f32745o)) * 1000003) ^ (true != this.f32744n ? 1237 : 1231)) * 1000003) ^ (true != this.f32746q ? 1237 : 1231);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final int i() {
        return this.f32733c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final int j() {
        return this.f32734d;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final int k() {
        return this.f32731a;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final bm l() {
        return this.f32732b;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final er m() {
        return this.f32743m;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final boolean n() {
        return this.f32744n;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final boolean o() {
        return this.f32746q;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bt
    public final int p() {
        return this.f32745o;
    }

    public final String toString() {
        int i7 = this.f32745o;
        er erVar = this.f32743m;
        return "TextBoxStyle{fillColor=" + this.f32731a + ", outline=" + String.valueOf(this.f32732b) + ", dropShadowMajorAxisOffset=" + this.f32733c + ", dropShadowMinorAxisOffset=" + this.f32734d + ", dropShadowColor=" + this.f32735e + ", dropShadowBlurRadius=" + this.f32736f + ", majorAxisPadding=" + this.f32737g + ", minorAxisPadding=" + this.f32738h + ", caretHeight=" + this.f32739i + ", caretHeightCorner=" + this.f32740j + ", caretCornerOffsetDistance=" + this.f32741k + ", cornerRadius=" + this.f32742l + ", supportedAnchorPoints=" + String.valueOf(erVar) + ", shapeType=" + String.valueOf(i7 != 0 ? ik.toString$ar$edu$d6d0645_0(i7) : BuildConfig.TRAVIS) + ", allowIconNestling=" + this.f32744n + ", isRasterBox=" + this.f32746q + "}";
    }
}
