package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
final class Vb extends Xb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f44259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f44260d;

    Vb(Xb xb, int i7, int i8) {
        super(xb);
        this.f44259c = (short) i7;
        this.f44260d = (short) i8;
    }

    @Override // com.huawei.hms.scankit.p.Xb
    void a(C0650x c0650x, byte[] bArr) {
        c0650x.a(this.f44259c, this.f44260d);
    }

    public String toString() {
        short s6 = this.f44259c;
        int i7 = 1 << this.f44260d;
        return '<' + Integer.toBinaryString((s6 & (i7 - 1)) | i7 | (1 << this.f44260d)).substring(1) + '>';
    }
}
