package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
final class ez extends fa {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f5044d;

    public ez(int[] iArr, int i7, int i8) {
        super(iArr.length, 4, i7, i8);
        this.f5044d = iArr;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.fa
    public final bs a(br brVar, String str) {
        bs bsVarF = brVar.f(str);
        brVar.k(bsVarF);
        brVar.M(34962, this.f5044d, this.f5049a);
        brVar.A();
        return bsVarF;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.fa
    public final bs b(br brVar, String str, bm bmVar, int i7) {
        return bmVar.e(i7, brVar, str, this.f5044d, this.f5049a);
    }
}
