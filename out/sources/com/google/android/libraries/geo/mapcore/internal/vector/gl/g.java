package com.google.android.libraries.geo.mapcore.internal.vector.gl;

import androidx.core.view.MotionEventCompat;

/* JADX INFO: loaded from: classes4.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f4356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int[] f4357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final float[] f4358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final j f4359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f4360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f4362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f4363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f4364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f4365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f4366k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f4367l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f4368m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f4369n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final l f4370o;

    public g(l lVar, int i7, int i8, int i9, float[] fArr, int[] iArr, int[] iArr2, float[] fArr2) {
        this.f4370o = lVar;
        this.f4361f = i8;
        this.f4356a = iArr;
        this.f4357b = iArr2;
        this.f4358c = fArr2;
        boolean z6 = false;
        this.f4360e = (i7 & 64) != 0;
        this.f4362g = ((i8 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((i9 << 16) & 16711680);
        if (fArr == null) {
            this.f4359d = null;
        } else {
            this.f4359d = m.d(fArr);
        }
        this.f4368m = 1 == (i7 & 1);
        this.f4369n = lVar.a() / 2;
        if (lVar.e(0, lVar.a() - 2) && lVar.e(1, lVar.a() - 1)) {
            z6 = true;
        }
        this.f4363h = z6;
    }
}
