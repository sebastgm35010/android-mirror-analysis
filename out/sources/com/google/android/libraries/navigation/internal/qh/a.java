package com.google.android.libraries.navigation.internal.qh;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f33708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f33710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f33714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33715h;

    public a(er erVar, String str, float f7, int i7, int i8, boolean z6, int i9, int i10) {
        if (erVar == null) {
            throw new NullPointerException("Null iconLayers");
        }
        this.f33708a = erVar;
        this.f33709b = str;
        this.f33710c = f7;
        this.f33711d = i7;
        this.f33712e = i8;
        this.f33713f = z6;
        this.f33714g = 0;
        this.f33715h = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.g
    public final float a() {
        return this.f33710c;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.g
    public final int b() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.g
    public final int c() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.g
    public final int d() {
        return this.f33712e;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.g
    public final int e() {
        return this.f33711d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (ht.i(this.f33708a, gVar.f()) && this.f33709b.equals(gVar.g()) && Float.floatToIntBits(this.f33710c) == Float.floatToIntBits(gVar.a()) && this.f33711d == gVar.e() && this.f33712e == gVar.d() && this.f33713f == gVar.h()) {
                gVar.c();
                gVar.b();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.g
    public final er f() {
        return this.f33708a;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.g
    public final String g() {
        return this.f33709b;
    }

    @Override // com.google.android.libraries.navigation.internal.qh.g
    public final boolean h() {
        return this.f33713f;
    }

    public final int hashCode() {
        return (((((((((((this.f33708a.hashCode() ^ 1000003) * 1000003) ^ this.f33709b.hashCode()) * 1000003) ^ Float.floatToIntBits(this.f33710c)) * 1000003) ^ this.f33711d) * 1000003) ^ this.f33712e) * 1000003) ^ (true != this.f33713f ? 1237 : 1231)) * (-721379959);
    }

    public final String toString() {
        return "RenderIconRequest{iconLayers=" + this.f33708a.toString() + ", text=" + this.f33709b + ", fontSizePixels=" + this.f33710c + ", textColorARGB=" + this.f33711d + ", textAttributes=" + this.f33712e + ", stretchNinepatch=" + this.f33713f + ", contentWidth=0, contentHeight=0}";
    }
}
