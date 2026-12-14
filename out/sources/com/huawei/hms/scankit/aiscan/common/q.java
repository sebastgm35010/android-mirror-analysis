package com.huawei.hms.scankit.aiscan.common;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f43777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f43778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f43779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f43780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f43781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f43782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f43783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f43784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f43785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f43786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f43787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f43788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f43789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f43790n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f43791o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f43792p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f43793q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f43794r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f43795s = 0.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f43796t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f43797u = 0.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f43798v = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f43799w = 0.0f;

    public q(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f43777a = f7;
        this.f43778b = f10;
        this.f43779c = f13;
        this.f43780d = f8;
        this.f43781e = f11;
        this.f43782f = f14;
        this.f43783g = f9;
        this.f43784h = f12;
        this.f43785i = f15;
        this.f43786j = f7;
        this.f43787k = f8;
        this.f43788l = f9;
        this.f43789m = f10;
        this.f43790n = f11;
        this.f43791o = f12;
        this.f43792p = f13;
        this.f43793q = f14;
        this.f43794r = f15;
    }

    public void a(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20) {
        this.f43786j = f7;
        this.f43787k = f8;
        this.f43788l = f9;
        this.f43789m = f10;
        this.f43790n = f11;
        this.f43791o = f12;
        this.f43792p = f13;
        this.f43793q = f14;
        this.f43794r = f15;
        this.f43795s = f16;
        this.f43796t = f17;
        this.f43797u = f18;
        this.f43798v = f19;
        this.f43799w = f20;
    }

    public void b(float[] fArr) {
        int length = fArr.length;
        for (int i7 = 0; i7 < length; i7 += 2) {
            float f7 = fArr[i7];
            int i8 = i7 + 1;
            float f8 = fArr[i8];
            float f9 = (this.f43796t * f7) + (this.f43797u * f8) + (this.f43798v * f7 * f7) + (this.f43799w * f8 * f8) + 1.0f;
            fArr[i7] = (((((this.f43786j * f7) + (this.f43787k * f8)) + ((this.f43788l * f7) * f7)) + ((this.f43789m * f8) * f8)) + this.f43790n) / f9;
            fArr[i8] = (((((this.f43791o * f7) + (this.f43792p * f8)) + ((this.f43793q * f7) * f7)) + ((this.f43794r * f8) * f8)) + this.f43795s) / f9;
        }
    }

    public static q b(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        float f15 = ((f7 - f9) + f11) - f13;
        float f16 = ((f8 - f10) + f12) - f14;
        if (f15 == 0.0f && f16 == 0.0f) {
            return new q(f9 - f7, f11 - f9, f7, f10 - f8, f12 - f10, f8, 0.0f, 0.0f, 1.0f);
        }
        float f17 = f9 - f11;
        float f18 = f13 - f11;
        float f19 = f10 - f12;
        float f20 = f14 - f12;
        float f21 = (f17 * f20) - (f18 * f19);
        float f22 = ((f20 * f15) - (f18 * f16)) / f21;
        float f23 = ((f17 * f16) - (f15 * f19)) / f21;
        return new q((f22 * f9) + (f9 - f7), (f23 * f13) + (f13 - f7), f7, (f10 - f8) + (f22 * f10), (f14 - f8) + (f23 * f14), f8, f22, f23, 1.0f);
    }

    public static q a(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22) {
        return b(f15, f16, f17, f18, f19, f20, f21, f22).a(a(f7, f8, f9, f10, f11, f12, f13, f14));
    }

    public void a(float[] fArr) {
        int length = fArr.length;
        float f7 = this.f43777a;
        float f8 = this.f43778b;
        float f9 = this.f43779c;
        float f10 = this.f43780d;
        float f11 = this.f43781e;
        float f12 = this.f43782f;
        float f13 = this.f43783g;
        float f14 = this.f43784h;
        float f15 = this.f43785i;
        for (int i7 = 0; i7 < length; i7 += 2) {
            float f16 = fArr[i7];
            int i8 = i7 + 1;
            float f17 = fArr[i8];
            float f18 = (f9 * f16) + (f12 * f17) + f15;
            fArr[i7] = (((f7 * f16) + (f10 * f17)) + f13) / f18;
            fArr[i8] = (((f16 * f8) + (f17 * f11)) + f14) / f18;
        }
    }

    public static q a(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        return b(f7, f8, f9, f10, f11, f12, f13, f14).a();
    }

    q a() {
        float f7 = this.f43781e;
        float f8 = this.f43785i;
        float f9 = this.f43782f;
        float f10 = this.f43784h;
        float f11 = (f7 * f8) - (f9 * f10);
        float f12 = this.f43783g;
        float f13 = this.f43780d;
        float f14 = (f9 * f12) - (f13 * f8);
        float f15 = (f13 * f10) - (f7 * f12);
        float f16 = this.f43779c;
        float f17 = this.f43778b;
        float f18 = (f16 * f10) - (f17 * f8);
        float f19 = this.f43777a;
        return new q(f11, f14, f15, f18, (f8 * f19) - (f16 * f12), (f12 * f17) - (f10 * f19), (f17 * f9) - (f16 * f7), (f16 * f13) - (f9 * f19), (f19 * f7) - (f17 * f13));
    }

    q a(q qVar) {
        float f7 = this.f43777a;
        float f8 = qVar.f43777a;
        float f9 = this.f43780d;
        float f10 = qVar.f43778b;
        float f11 = this.f43783g;
        float f12 = qVar.f43779c;
        float f13 = (f7 * f8) + (f9 * f10) + (f11 * f12);
        float f14 = qVar.f43780d;
        float f15 = qVar.f43781e;
        float f16 = qVar.f43782f;
        float f17 = (f7 * f14) + (f9 * f15) + (f11 * f16);
        float f18 = qVar.f43783g;
        float f19 = qVar.f43784h;
        float f20 = qVar.f43785i;
        float f21 = (f7 * f18) + (f9 * f19) + (f11 * f20);
        float f22 = this.f43778b;
        float f23 = this.f43781e;
        float f24 = this.f43784h;
        float f25 = (f22 * f8) + (f23 * f10) + (f24 * f12);
        float f26 = (f22 * f14) + (f23 * f15) + (f24 * f16);
        float f27 = (f24 * f20) + (f22 * f18) + (f23 * f19);
        float f28 = this.f43779c;
        float f29 = this.f43782f;
        float f30 = (f8 * f28) + (f10 * f29);
        float f31 = this.f43785i;
        return new q(f13, f17, f21, f25, f26, f27, (f12 * f31) + f30, (f14 * f28) + (f15 * f29) + (f16 * f31), (f28 * f18) + (f29 * f19) + (f31 * f20));
    }
}
