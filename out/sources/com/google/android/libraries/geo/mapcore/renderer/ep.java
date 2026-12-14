package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
final class ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public br f5006b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bs[] f5009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5010f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f5012h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5015k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5016l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5007c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5008d = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5011g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5013i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5014j = 0;

    public ep(String str, int i7, int i8, boolean z6) {
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        this.f5005a = str;
        this.f5010f = i7;
        this.f5016l = 2;
        this.f5015k = z6;
        bs[] bsVarArr = new bs[true == z6 ? 2 : 1];
        this.f5009e = bsVarArr;
        this.f5012h = new int[bsVarArr.length];
        int i9 = 0;
        while (true) {
            bs[] bsVarArr2 = this.f5009e;
            if (i9 >= bsVarArr2.length) {
                return;
            }
            this.f5012h[i9] = 0;
            bsVarArr2[i9] = bs.f4679a;
            i9++;
        }
    }

    public final bs a() {
        return this.f5009e[this.f5008d];
    }
}
