package com.google.android.libraries.geo.mapcore.renderer;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes4.dex */
public final class ef implements ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final fc f4957a = new fc(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ax f4958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ag f4962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4964h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4965i = false;

    public ef(ax axVar, int i7, int i8, int i9, ag agVar) {
        this.f4958b = axVar;
        this.f4959c = i7;
        this.f4960d = i8;
        this.f4961e = i9;
        this.f4962f = agVar;
        this.f4963g = eg.a(i7, i8, i9);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void B(boolean z6) {
        this.f4965i = z6;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final af D() {
        return af.f4511a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final fc E() {
        return f4957a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void F(ak akVar, ak akVar2, w wVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar;
        eg egVar = this.f4958b.f4564t;
        if (egVar == null) {
            return;
        }
        if (!(akVar instanceof ef)) {
            egVar.f4967a.j(egVar.f4969c);
            egVar.f4967a.r(0, 1);
            egVar.f4967a.t(519);
            egVar.f4967a.w(0.0f, 0.0f);
            egVar.f4967a.k(egVar.f4968b);
            egVar.f4967a.o(0);
            int i7 = bp.a().f4648f;
            for (int i8 = 1; i8 < i7; i8++) {
                egVar.f4967a.n(i8);
            }
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 0, 0);
        }
        if (this.f4965i) {
            int i9 = this.f4959c;
            int i10 = this.f4960d;
            int i11 = this.f4961e;
            egVar.f4967a.x(true, 519, this.f4963g, 248);
            float[] fArr = egVar.f4971e;
            x xVar = (x) wVar.f5171g.get();
            v vVar = (v) w.f5170f.get();
            com.google.android.libraries.geo.mapcore.api.model.z zVar2 = vVar.f5168a;
            if (w.B(xVar.f5176b / 2.0f, xVar.f5177c / 2.0f, xVar.f5182h, xVar.f5183i, xVar.f5185k, xVar.f5186l, xVar.f5187m, xVar.f5199y, zVar2, vVar.f5169b)) {
                zVar = zVar2;
            } else {
                zVar = zVar2;
                zVar.J(xVar.f5182h, xVar.f5183i);
            }
            int i12 = 1073741824 >> i11;
            int i13 = i12 >> 1;
            int i14 = zVar.f3783a;
            int i15 = i14 - xVar.f5182h;
            int i16 = (((i9 * i12) - 536870912) + i13) - i14;
            int i17 = (-(((i10 + 1) * i12) - 536870912)) - xVar.f5183i;
            float f7 = xVar.f5194t;
            float f8 = i12 * f7;
            fArr[0] = f8;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f8;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f8;
            fArr[11] = 0.0f;
            fArr[12] = (com.google.android.libraries.geo.mapcore.api.model.z.s(i16) + (i15 - i13)) * f7;
            fArr[13] = i17 * f7;
            fArr[14] = 0.0f;
            fArr[15] = 1.0f;
            com.google.android.libraries.navigation.internal.qw.f.c(fArr, xVar.f5197w, fArr);
            br.U(egVar.f4970d, egVar.f4971e);
            egVar.f4967a.P(5, 4);
        }
        if (akVar2 instanceof ef) {
            return;
        }
        egVar.f4967a.n(0);
        egVar.f4967a.A();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void b(long j7) {
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final ev c(int i7) {
        throw null;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void d(boolean z6) {
        this.f4964h--;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final dl g() {
        return null;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final int h() {
        return this.f4961e;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final ag i() {
        return this.f4962f;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean n() {
        return true;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean o() {
        return this.f4964h > 0;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean p() {
        return true;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final dv x() {
        return this.f4962f.c();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void y() {
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void z(br brVar) {
        this.f4964h++;
    }
}
