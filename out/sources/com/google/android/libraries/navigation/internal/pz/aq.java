package com.google.android.libraries.navigation.internal.pz;

import com.google.android.libraries.navigation.internal.ps.bx;

/* JADX INFO: loaded from: classes4.dex */
public final class aq {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ap f33079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f33080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f33081g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f33075a = {1.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f33082h = new float[4];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.renderer.x f33083i = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.renderer.x f33076b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qt.c f33077c = new com.google.android.libraries.navigation.internal.qt.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qt.c f33078d = new com.google.android.libraries.navigation.internal.qt.c();

    public aq(bx bxVar) {
        this.f33079e = bxVar.e();
        this.f33080f = bxVar.b();
        this.f33081g = bxVar.c();
    }

    public static void b(bx bxVar, float f7) {
        aq aqVar = new aq(bxVar);
        int iA = bxVar.a();
        int i7 = bxVar.f32591g;
        if (i7 > 0) {
            iA >>= i7;
        }
        float[] fArr = aqVar.f33075a;
        float f8 = iA / f7;
        fArr[0] = f8;
        fArr[1] = f8;
        fArr[2] = f8;
    }

    public final com.google.android.libraries.navigation.internal.qt.c a(com.google.android.libraries.geo.mapcore.renderer.w wVar) {
        if (wVar.v() != this.f33083i) {
            com.google.android.libraries.navigation.internal.qt.c cVar = this.f33077c;
            com.google.android.libraries.geo.mapcore.internal.vector.gl.t.a((com.google.android.libraries.navigation.internal.oj.t) wVar, this.f33080f, this.f33081g, this.f33079e.e(), true, false, this.f33082h);
            cVar.e();
            float[] fArr = this.f33082h;
            cVar.f(fArr[0], fArr[1], fArr[2]);
            float[] fArr2 = this.f33082h;
            float[] fArr3 = this.f33075a;
            float f7 = fArr2[3];
            cVar.c(f7 / fArr3[0], f7 / fArr3[1], f7 / fArr3[2]);
            this.f33083i = wVar.v();
        }
        return this.f33077c;
    }
}
