package com.google.android.libraries.geo.mapcore.renderer;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ol.d f5175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f5180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f5181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final double f5188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final double f5189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final double f5190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f5191q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f5192r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f5193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f5194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.bk f5195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float[] f5196v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float[] f5197w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float[] f5198x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float[] f5199y;

    public x(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, int i8, float f7, float f8, float f9, float f10, int i9, int i10, int i11, int i12, int i13, int i14, double d7, double d8, double d9, float f11, float f12, float f13, float f14, com.google.android.libraries.geo.mapcore.api.model.bk bkVar, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        this.f5175a = dVar;
        this.f5176b = i7;
        this.f5177c = i8;
        this.f5178d = f7;
        this.f5179e = f8;
        this.f5180f = f9;
        this.f5181g = f10;
        this.f5182h = i9;
        this.f5183i = i10;
        this.f5184j = i11;
        this.f5185k = i12;
        this.f5186l = i13;
        this.f5187m = i14;
        this.f5188n = d7;
        this.f5189o = d8;
        this.f5190p = d9;
        this.f5191q = f11;
        this.f5192r = f12;
        this.f5193s = f13;
        this.f5194t = f14;
        this.f5195u = bkVar;
        this.f5197w = fArr2;
        this.f5196v = fArr;
        this.f5198x = fArr3;
        this.f5199y = fArr4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f5175a.equals(xVar.f5175a) && this.f5176b == xVar.f5176b && this.f5177c == xVar.f5177c && this.f5178d == xVar.f5178d && this.f5179e == xVar.f5179e && this.f5180f == xVar.f5180f && this.f5181g == xVar.f5181g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5175a, Integer.valueOf(this.f5176b), Integer.valueOf(this.f5177c), Float.valueOf(this.f5178d), Float.valueOf(this.f5179e), Float.valueOf(this.f5180f), Float.valueOf(this.f5181g)});
    }

    public x() {
        this(com.google.android.libraries.navigation.internal.ol.d.f30052a, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0.0d, 0.0d, 0.0d, 0.0f, 0.0f, 0.0f, 0.0f, new com.google.android.libraries.geo.mapcore.api.model.bk(new com.google.android.libraries.geo.mapcore.api.model.z[]{new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z()}), new float[16], new float[16], new float[16], new float[16]);
    }
}
