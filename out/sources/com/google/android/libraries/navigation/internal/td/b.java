package com.google.android.libraries.navigation.internal.td;

import androidx.annotation.ColorInt;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
final class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final an f36396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final an f36397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final an f36398i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final an f36399j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final an f36400k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final an f36401l;

    public b(int i7, int i8, int i9, int i10, int i11, int i12, an anVar, an anVar2, an anVar3, an anVar4, an anVar5, an anVar6) {
        this.f36390a = i7;
        this.f36391b = i8;
        this.f36392c = i9;
        this.f36393d = i10;
        this.f36394e = i11;
        this.f36395f = i12;
        this.f36396g = anVar;
        this.f36397h = anVar2;
        this.f36398i = anVar3;
        this.f36399j = anVar4;
        this.f36400k = anVar5;
        this.f36401l = anVar6;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final int a() {
        return this.f36395f;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final int b() {
        return this.f36394e;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final int c() {
        return this.f36390a;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final int d() {
        return this.f36392c;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final int e() {
        return this.f36391b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f36390a == lVar.c() && this.f36391b == lVar.e() && this.f36392c == lVar.d() && this.f36393d == lVar.f() && this.f36394e == lVar.b() && this.f36395f == lVar.a() && this.f36396g.equals(lVar.h()) && this.f36397h.equals(lVar.i()) && this.f36398i.equals(lVar.j()) && this.f36399j.equals(lVar.g()) && this.f36400k.equals(lVar.k()) && this.f36401l.equals(lVar.l())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final int f() {
        return this.f36393d;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final an g() {
        return this.f36399j;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final an h() {
        return this.f36396g;
    }

    public final int hashCode() {
        return ((((((((((((((((((((((this.f36390a ^ 1000003) * 1000003) ^ this.f36391b) * 1000003) ^ this.f36392c) * 1000003) ^ this.f36393d) * 1000003) ^ this.f36394e) * 1000003) ^ this.f36395f) * 1000003) ^ this.f36396g.hashCode()) * 1000003) ^ this.f36397h.hashCode()) * 1000003) ^ this.f36398i.hashCode()) * 1000003) ^ this.f36399j.hashCode()) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final an i() {
        return this.f36397h;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final an j() {
        return this.f36398i;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final an k() {
        return this.f36400k;
    }

    @Override // com.google.android.libraries.navigation.internal.td.l
    @ColorInt
    public final an l() {
        return this.f36401l;
    }

    public final String toString() {
        an anVar = this.f36401l;
        an anVar2 = this.f36400k;
        an anVar3 = this.f36399j;
        an anVar4 = this.f36398i;
        an anVar5 = this.f36397h;
        return "TurnCardStepColorScheme{primaryBackgroundColor=" + this.f36390a + ", secondaryBackgroundColor=" + this.f36391b + ", primaryForegroundColor=" + this.f36392c + ", secondaryForegroundColor=" + this.f36393d + ", outlineColor=" + this.f36394e + ", focusOutlineColor=" + this.f36395f + ", distanceQuantityColor=" + String.valueOf(this.f36396g) + ", distanceUnitsColor=" + String.valueOf(anVar5) + ", maneuverIconColor=" + String.valueOf(anVar4) + ", cueTextColor=" + String.valueOf(anVar3) + ", primaryCueTextColor=" + String.valueOf(anVar2) + ", secondaryCueTextColor=" + String.valueOf(anVar) + "}";
    }
}
