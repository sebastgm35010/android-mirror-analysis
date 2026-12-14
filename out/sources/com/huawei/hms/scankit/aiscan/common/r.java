package com.huawei.hms.scankit.aiscan.common;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f43800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f43801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f43802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f43803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f43804g;

    public r(byte[] bArr, int i7, int i8, int i9, int i10, int i11, int i12, boolean z6) {
        super(i11, i12);
        if (i9 + i11 > i7 || i10 + i12 > i8) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f43800c = bArr;
        this.f43801d = i7;
        this.f43802e = i8;
        this.f43803f = i9;
        this.f43804g = i10;
        if (z6) {
            a(i11, i12);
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
        System.arraycopy(this.f43800c, ((i7 + this.f43804g) * this.f43801d) + this.f43803f, bArr, 0, iC);
        return bArr;
    }

    @Override // com.huawei.hms.scankit.aiscan.common.m
    public byte[] b() {
        int iC = c();
        int iA = a();
        int i7 = this.f43801d;
        if (iC == i7 && iA == this.f43802e) {
            return this.f43800c;
        }
        int i8 = iC * iA;
        byte[] bArr = new byte[i8];
        int i9 = (this.f43804g * i7) + this.f43803f;
        if (iC == i7) {
            try {
                System.arraycopy(this.f43800c, i9, bArr, 0, i8);
                return bArr;
            } catch (ArrayIndexOutOfBoundsException | Exception unused) {
                return null;
            }
        }
        for (int i10 = 0; i10 < iA; i10++) {
            try {
                System.arraycopy(this.f43800c, i9, bArr, i10 * iC, iC);
                i9 += this.f43801d;
            } catch (ArrayIndexOutOfBoundsException | Exception unused2) {
                return null;
            }
        }
        return bArr;
    }

    @Override // com.huawei.hms.scankit.aiscan.common.m
    public m a(int i7, int i8, int i9, int i10) {
        return new r(this.f43800c, this.f43801d, this.f43802e, this.f43803f + i7, this.f43804g + i8, i9, i10, false);
    }

    private void a(int i7, int i8) {
        byte[] bArr = this.f43800c;
        int i9 = (this.f43804g * this.f43801d) + this.f43803f;
        int i10 = 0;
        while (i10 < i8) {
            int i11 = (i7 / 2) + i9;
            int i12 = (i9 + i7) - 1;
            int i13 = i9;
            while (i13 < i11) {
                if (com.huawei.hms.scankit.util.b.a(bArr, i13) && com.huawei.hms.scankit.util.b.a(bArr, i12)) {
                    byte b7 = bArr[i13];
                    bArr[i13] = bArr[i12];
                    bArr[i12] = b7;
                }
                i13++;
                i12--;
            }
            i10++;
            i9 += this.f43801d;
        }
    }

    @Override // com.huawei.hms.scankit.aiscan.common.m
    public m b(int i7, int i8, int i9, int i10) {
        int i11 = this.f43802e;
        int i12 = this.f43801d;
        if (i11 > i12) {
            byte[] bArr = new byte[i7 * i8];
            for (int i13 = 0; i13 < this.f43802e; i13++) {
                byte[] bArr2 = this.f43800c;
                int i14 = this.f43801d;
                System.arraycopy(bArr2, i13 * i14, bArr, (i13 * i7) + i9, i14);
            }
            return new r(bArr, i7, i8, this.f43803f, this.f43804g, i7, i8, false);
        }
        byte[] bArr3 = new byte[i7 * i8];
        System.arraycopy(this.f43800c, 0, bArr3, i10 * i7, i11 * i12);
        int i15 = this.f43801d;
        return new r(bArr3, i15, i8, this.f43803f, this.f43804g, i15, i8, false);
    }
}
