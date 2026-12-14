package com.google.android.libraries.navigation.internal.pp;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f32290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f32291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f32293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f32294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f32295o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32281a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32282b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32283c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32284d = false;

    public static int a(int i7, int i8) {
        return ((Math.min(256, i7) - 1) << 8) | (Math.min(256, i8) - 1);
    }

    public static int c(int i7, int i8, int i9) {
        if (i7 == 0) {
            throw null;
        }
        int i10 = i7 - 1;
        int i11 = i8 - 1;
        if (i8 == 0) {
            throw null;
        }
        int i12 = i10 << 8;
        int i13 = i11 << 4;
        int i14 = i9 - 1;
        if (i9 != 0) {
            return i12 | i13 | i14;
        }
        throw null;
    }

    public final void b(int i7, int i8) {
        this.f32281a = i7;
        this.f32282b = i8;
    }
}
