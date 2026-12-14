package com.google.android.libraries.geo.mapcore.internal.vector.gl;

import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.geo.mapcore.api.model.z;

/* JADX INFO: loaded from: classes4.dex */
final class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f4348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f4349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f4350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f4355h;

    public f(int[] iArr, int i7, int i8, int i9, int i10, boolean z6, int[] iArr2, int[] iArr3) {
        this.f4348a = iArr;
        this.f4351d = i7;
        this.f4352e = i8;
        this.f4353f = i9;
        this.f4354g = i10;
        this.f4355h = z6;
        this.f4349b = iArr2;
        this.f4350c = iArr3;
    }

    private final int f(int i7) {
        boolean z6 = this.f4355h;
        int i8 = i7 - this.f4353f;
        return z6 ? z.s(i8) : i8;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final int a() {
        return this.f4351d;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final bg b() {
        int[] iArr = this.f4350c;
        if (iArr == null) {
            return null;
        }
        return new bg(f(iArr[0]), iArr[1] - this.f4354g);
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final bg c() {
        int[] iArr = this.f4349b;
        if (iArr == null) {
            return null;
        }
        return new bg(f(iArr[0]), iArr[1] - this.f4354g);
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final void d(int i7, bg bgVar) {
        int i8 = this.f4352e;
        int[] iArr = this.f4348a;
        int i9 = i8 + i7;
        bgVar.p(f(iArr[i9]), iArr[i9 + 1] - this.f4354g);
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final boolean e(int i7, int i8) {
        int[] iArr = this.f4348a;
        int i9 = this.f4352e;
        return iArr[i9 + i7] == iArr[i8 + i9];
    }
}
