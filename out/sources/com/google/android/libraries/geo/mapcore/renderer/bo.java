package com.google.android.libraries.geo.mapcore.renderer;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final bn f4643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4651i;

    public bo(String str, String str2, String str3, int i7, int i8, int i9, int i10, int i11, bn bnVar) {
        this.f4649g = str;
        this.f4650h = str2;
        this.f4651i = str3;
        this.f4644b = i7;
        this.f4646d = i8;
        this.f4647e = i9;
        this.f4645c = i10;
        this.f4648f = i11;
        this.f4643a = bnVar;
    }

    public final boolean a(boolean z6) {
        bn bnVar = this.f4643a;
        return z6 ? bnVar.f4642e : bnVar.f4641d;
    }

    public final boolean b() {
        return this.f4646d != 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bo) {
            bo boVar = (bo) obj;
            if (com.google.android.libraries.navigation.internal.ya.am.a(this.f4649g, boVar.f4649g) && com.google.android.libraries.navigation.internal.ya.am.a(this.f4650h, boVar.f4650h) && com.google.android.libraries.navigation.internal.ya.am.a(this.f4651i, boVar.f4651i) && this.f4644b == boVar.f4644b && this.f4646d == boVar.f4646d && this.f4647e == boVar.f4647e && this.f4645c == boVar.f4645c && this.f4648f == boVar.f4648f && this.f4643a == boVar.f4643a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4649g, this.f4650h, this.f4651i, Integer.valueOf(this.f4644b), Integer.valueOf(this.f4646d), Integer.valueOf(this.f4647e), Integer.valueOf(this.f4645c), Integer.valueOf(this.f4648f), this.f4643a});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("gpuVendor", this.f4649g);
        akVarB.g("glVersion", this.f4650h);
        akVarB.g("glRenderer", this.f4651i);
        com.google.android.libraries.navigation.internal.ya.ak akVarC = akVarB.c("maxTextureSize", this.f4644b).c("maxVertexTextureImageUnits", this.f4646d).c("maxVertexUniformVectors", this.f4647e).c("maxSupportedLineWidth", this.f4645c).c("maxVertexAttribs", this.f4648f);
        akVarC.g("nonPowerOfTwoTextureSupport", this.f4643a);
        return akVarC.toString();
    }
}
