package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class ex extends fa {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f5042d;

    public ex(byte[] bArr, int i7, int i8) {
        super(bArr.length, 1, i7, i8);
        this.f5042d = bArr;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.fa
    public final bs a(br brVar, String str) {
        bs bsVarF = brVar.f(str);
        brVar.k(bsVarF);
        byte[] bArr = this.f5042d;
        int i7 = this.f5049a;
        brVar.s(34962, i7, brVar.G(bArr, i7), 35044);
        brVar.A();
        return bsVarF;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.fa
    public final bs b(br brVar, String str, bm bmVar, int i7) {
        return bmVar.c(i7, brVar, str, this.f5042d, this.f5049a);
    }
}
