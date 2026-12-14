package com.google.android.libraries.geo.mapcore.internal.vector.gl;

import com.google.android.libraries.geo.mapcore.api.model.bg;

/* JADX INFO: loaded from: classes4.dex */
final class e implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final float[] f4344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f4345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final float f4346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f4347d;

    public e(float[] fArr, int i7, float f7, float f8) {
        this.f4344a = fArr;
        this.f4345b = i7;
        this.f4346c = f7;
        this.f4347d = f8;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final int a() {
        return this.f4345b;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final bg b() {
        return null;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final bg c() {
        return null;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final void d(int i7, bg bgVar) {
        float[] fArr = this.f4344a;
        bgVar.p(fArr[i7] - this.f4346c, fArr[i7 + 1] - this.f4347d);
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.l
    public final boolean e(int i7, int i8) {
        float[] fArr = this.f4344a;
        return fArr[i7] == fArr[i8];
    }
}
