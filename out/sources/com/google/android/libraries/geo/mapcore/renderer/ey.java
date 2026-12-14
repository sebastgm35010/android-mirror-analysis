package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
final class ey extends fa {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f5043d;

    public ey(float[] fArr, int i7, int i8) {
        super(fArr.length, 4, i7, i8);
        this.f5043d = fArr;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.fa
    public final bs a(br brVar, String str) {
        bs bsVarF = brVar.f(str);
        brVar.k(bsVarF);
        brVar.L(this.f5043d, this.f5049a);
        brVar.A();
        return bsVarF;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.fa
    public final bs b(br brVar, String str, bm bmVar, int i7) {
        return bmVar.d(i7, brVar, str, this.f5043d, this.f5049a);
    }
}
