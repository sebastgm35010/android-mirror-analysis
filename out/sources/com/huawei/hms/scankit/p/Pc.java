package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes5.dex */
public class Pc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f44142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f44143c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f44148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f44149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f44150j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f44152l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f44153m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f44154n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f44155o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f44156p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Sc f44158r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f44141a = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44144d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f44145e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f44146f = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f44157q = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f44151k = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f44147g = 255;

    public Pc(Bitmap bitmap) {
        if (bitmap != null) {
            this.f44154n = bitmap.getWidth() / 2;
            this.f44155o = bitmap.getHeight() / 2;
        }
    }

    public void a(long j7, float f7, float f8, long j8, Sc sc) {
        float f9 = f7 - this.f44154n;
        this.f44152l = f9;
        float f10 = f8 - this.f44155o;
        this.f44153m = f10;
        this.f44149i = f9;
        this.f44150j = f10;
        this.f44156p = j7;
        this.f44148h = j8;
        this.f44158r = sc;
    }

    public void b(float f7) {
        this.f44151k = f7;
    }

    public float c() {
        return this.f44149i;
    }

    public float d() {
        return this.f44150j;
    }

    public int e() {
        return this.f44144d;
    }

    public float f() {
        return this.f44151k;
    }

    public int b() {
        return this.f44157q;
    }

    public void b(int i7) {
        this.f44157q = i7;
    }

    public boolean a(long j7) {
        long j8 = j7 - this.f44148h;
        if (j8 > this.f44156p) {
            return false;
        }
        float f7 = j8;
        float f8 = j8 * j8;
        this.f44149i = this.f44152l + (this.f44145e * f7) + (this.f44142b * f8);
        this.f44150j = this.f44153m + (this.f44146f * f7) + (this.f44143c * f8);
        this.f44158r.a(this, j8);
        return true;
    }

    public int a() {
        return this.f44147g;
    }

    public void a(int i7) {
        this.f44147g = i7;
    }

    public void a(float f7) {
        this.f44141a = f7;
    }
}
