package com.google.android.libraries.geo.mapcore.renderer;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5154b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5156d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f5153a = new float[64];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f5155c = new float[64];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5157e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5158f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5159g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5160h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5161i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5162j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5163k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f5164l = 0.0f;

    public final void a(List list) {
        this.f5161i = false;
        this.f5156d = Math.min(list.size(), 16);
        int i7 = 0;
        for (int i8 = 0; i8 < this.f5156d; i8++) {
            int i9 = ((s) list.get(i8)).f5165a;
            float[] fArr = this.f5155c;
            fArr[i7] = ((i9 >> 16) & 255) / 255.0f;
            fArr[i7 + 1] = ((i9 >> 8) & 255) / 255.0f;
            fArr[i7 + 2] = (i9 & 255) / 255.0f;
            int i10 = (i9 >> 24) & 255;
            fArr[i7 + 3] = i10 / 255.0f;
            i7 += 4;
            this.f5161i = (i10 != 0) | this.f5161i;
        }
    }

    public final void b(List list) {
        this.f5160h = false;
        this.f5154b = Math.min(list.size(), 16);
        int i7 = 0;
        for (int i8 = 0; i8 < this.f5154b; i8++) {
            int i9 = ((s) list.get(i8)).f5165a;
            float[] fArr = this.f5153a;
            fArr[i7] = ((i9 >> 16) & 255) / 255.0f;
            fArr[i7 + 1] = ((i9 >> 8) & 255) / 255.0f;
            fArr[i7 + 2] = (i9 & 255) / 255.0f;
            int i10 = (i9 >> 24) & 255;
            fArr[i7 + 3] = i10 / 255.0f;
            i7 += 4;
            this.f5160h = (i10 != 0) | this.f5160h;
        }
    }
}
