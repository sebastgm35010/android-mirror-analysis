package com.huawei.hms.scankit.aiscan.common;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f43805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f43806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f43807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f43808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f43809g;

    public s(int i7, int i8, int[] iArr) {
        super(i7, i8);
        this.f43806d = i7;
        this.f43807e = i8;
        this.f43808f = 0;
        this.f43809g = 0;
        int i9 = i7 * i8;
        this.f43805c = new byte[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = iArr[i10];
            if (((-16777216) & i11) == 0) {
                i11 = -1;
            }
            this.f43805c[i10] = (byte) (((((((i11 >> 16) & 255) * 306) + (((i11 >> 8) & 255) * 601)) + ((i11 & 255) * 117)) + 512) >> 10);
        }
    }

    @Override // com.huawei.hms.scankit.aiscan.common.m
    public byte[] a(int i7, byte[] bArr) {
        if (i7 < 0 || i7 >= a()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i7);
        }
        int iC = c();
        if (bArr == null || bArr.length < iC) {
            bArr = new byte[iC];
        }
        System.arraycopy(this.f43805c, ((i7 + this.f43809g) * this.f43806d) + this.f43808f, bArr, 0, iC);
        return bArr;
    }

    @Override // com.huawei.hms.scankit.aiscan.common.m
    public byte[] b() {
        int iC = c();
        int iA = a();
        int i7 = this.f43806d;
        if (iC == i7 && iA == this.f43807e) {
            return this.f43805c;
        }
        int i8 = iC * iA;
        byte[] bArr = new byte[i8];
        int i9 = (this.f43809g * i7) + this.f43808f;
        if (iC == i7) {
            System.arraycopy(this.f43805c, i9, bArr, 0, i8);
            return bArr;
        }
        for (int i10 = 0; i10 < iA; i10++) {
            System.arraycopy(this.f43805c, i9, bArr, i10 * iC, iC);
            i9 += this.f43806d;
        }
        return bArr;
    }

    @Override // com.huawei.hms.scankit.aiscan.common.m
    public m a(int i7, int i8, int i9, int i10) {
        return new s(this.f43805c, this.f43806d, this.f43807e, this.f43808f + i7, this.f43809g + i8, i9, i10);
    }

    private s(byte[] bArr, int i7, int i8, int i9, int i10, int i11, int i12) {
        super(i11, i12);
        if (i11 + i9 <= i7 && i12 + i10 <= i8) {
            this.f43805c = bArr;
            this.f43806d = i7;
            this.f43807e = i8;
            this.f43808f = i9;
            this.f43809g = i10;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }

    @Override // com.huawei.hms.scankit.aiscan.common.m
    public m b(int i7, int i8, int i9, int i10) {
        int i11 = this.f43807e;
        int i12 = this.f43806d;
        if (i11 > i12) {
            byte[] bArr = new byte[i7 * i8];
            for (int i13 = 0; i13 < this.f43807e; i13++) {
                byte[] bArr2 = this.f43805c;
                int i14 = this.f43806d;
                System.arraycopy(bArr2, i13 * i14, bArr, (i13 * i7) + i9, i14);
            }
            return new r(bArr, i7, i8, this.f43808f, this.f43809g, i7, i8, false);
        }
        byte[] bArr3 = new byte[i7 * i8];
        System.arraycopy(this.f43805c, 0, bArr3, i10 * i7, i11 * i12);
        int i15 = this.f43806d;
        return new r(bArr3, i15, i8, this.f43808f, this.f43809g, i15, i8, false);
    }
}
