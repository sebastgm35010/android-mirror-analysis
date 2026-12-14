package com.google.android.libraries.navigation.internal.mm;

import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable.ConstantState f28933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f28936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28937e;

    public a(Drawable.ConstantState constantState, int i7, int i8, int i9, int i10) {
        if (constantState == null) {
            throw new NullPointerException("Null constantState");
        }
        this.f28933a = constantState;
        this.f28934b = i7;
        this.f28935c = i8;
        this.f28936d = i9;
        this.f28937e = i10;
    }

    @Override // com.google.android.libraries.navigation.internal.mm.d
    @ColorInt
    public final int a() {
        return this.f28937e;
    }

    @Override // com.google.android.libraries.navigation.internal.mm.d
    public final int b() {
        return this.f28935c;
    }

    @Override // com.google.android.libraries.navigation.internal.mm.d
    public final int c() {
        return this.f28936d;
    }

    @Override // com.google.android.libraries.navigation.internal.mm.d
    public final int d() {
        return this.f28934b;
    }

    @Override // com.google.android.libraries.navigation.internal.mm.d
    public final Drawable.ConstantState e() {
        return this.f28933a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f28933a.equals(dVar.e()) && this.f28934b == dVar.d() && this.f28935c == dVar.b() && this.f28936d == dVar.c() && this.f28937e == dVar.a()) {
                dVar.f();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.mm.d
    public final void f() {
    }

    public final int hashCode() {
        return ((((((((((this.f28933a.hashCode() ^ 1000003) * 1000003) ^ this.f28934b) * 1000003) ^ this.f28935c) * 1000003) ^ this.f28936d) * 1000003) ^ this.f28937e) * 1000003) ^ 1237;
    }

    public final String toString() {
        return "DropShadowBitmapState{constantState=" + this.f28933a.toString() + ", shadowRadiusPx=" + this.f28934b + ", shadowDxPx=" + this.f28935c + ", shadowDyPx=" + this.f28936d + ", shadowColor=" + this.f28937e + ", keepOriginalSize=false}";
    }
}
