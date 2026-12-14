package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
public class L implements Comparable<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f44081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f44082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f44083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f44084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f44085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f44086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f44087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f44088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f44089i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f44090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f44091k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0646w f44092l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float[] f44093m = new float[5];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f44094n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f44095o = 0.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f44096p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f44097q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f44098r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f44099s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f44100t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f44101u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f44102v = 0.0f;

    public L(boolean z6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f44081a = f7;
        this.f44082b = f8;
        this.f44083c = f9;
        this.f44084d = f10;
        this.f44085e = f11;
        this.f44086f = f12;
        this.f44091k = f16;
        if (!z6) {
            this.f44089i = f15;
            this.f44090j = f14;
        } else {
            this.f44087g = f13;
            this.f44088h = f14;
            this.f44090j = f15;
        }
    }

    private float a(float f7, int i7, int i8) {
        float f8 = i7;
        if (f7 <= f8) {
            f7 = f8;
        }
        float f9 = i8 - 1;
        return f7 < f9 ? f7 : f9;
    }

    public void b(float f7, float f8) {
        this.f44081a = 0.0f;
        this.f44082b = 0.0f;
        this.f44083c = f7;
        this.f44084d = f8;
        this.f44085e = f7 / 2.0f;
        this.f44086f = f8 / 2.0f;
        this.f44087g = f7;
        this.f44088h = f8;
        this.f44090j = 0.0f;
    }

    public float c() {
        return this.f44084d;
    }

    public float d() {
        return this.f44081a;
    }

    public float e() {
        return this.f44082b;
    }

    public float f() {
        return this.f44083c;
    }

    public float g() {
        return this.f44091k;
    }

    public float h() {
        return this.f44089i;
    }

    public float i() {
        return this.f44090j;
    }

    public float j() {
        return this.f44085e;
    }

    public float k() {
        return this.f44086f;
    }

    public float l() {
        return this.f44088h;
    }

    public float m() {
        return this.f44087g;
    }

    public float n() {
        return this.f44102v;
    }

    public void a(int i7, int i8, float f7, float f8) {
        float f9 = this.f44081a + f7;
        this.f44081a = f9;
        float f10 = this.f44082b + f8;
        this.f44082b = f10;
        if (f9 < 0.0f) {
            this.f44083c += f9;
        }
        if (f10 < 0.0f) {
            this.f44084d += f10;
        }
        this.f44085e += f7;
        this.f44086f += f8;
        this.f44081a = a(f9, 0, i7);
        this.f44085e = a(this.f44085e, 0, i7);
        this.f44082b = a(this.f44082b, 0, i8);
        this.f44086f = a(this.f44086f, 0, i8);
        float f11 = this.f44081a;
        float f12 = i7 - f7;
        if (this.f44083c + f11 >= f12) {
            this.f44083c = (f12 - 1.0f) - f11;
        }
        float f13 = this.f44082b;
        float f14 = i8 - f8;
        if (this.f44084d + f13 >= f14) {
            this.f44084d = (f14 - 1.0f) - f13;
        }
    }

    public float b() {
        return this.f44094n;
    }

    public void a(float f7, float f8) {
        this.f44081a += f7;
        this.f44082b += f8;
        this.f44085e += f7;
        this.f44086f += f8;
    }

    public float a() {
        return this.f44095o;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(L l6) {
        return Float.compare((-l6.g()) + l6.h(), (-g()) + h());
    }
}
