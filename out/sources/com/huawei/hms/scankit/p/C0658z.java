package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0658z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f44624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f44626c;

    public C0658z(byte[] bArr) {
        this.f44624a = bArr;
    }

    public int a(int i7) {
        if (i7 < 1 || i7 > 32 || i7 > a()) {
            throw new IllegalArgumentException(String.valueOf(i7));
        }
        int i8 = this.f44626c;
        int i9 = 0;
        if (i8 > 0) {
            int i10 = 8 - i8;
            int i11 = i7 < i10 ? i7 : i10;
            int i12 = i10 - i11;
            int i13 = com.huawei.hms.scankit.util.b.a(this.f44624a, this.f44625b) ? (((255 >> (8 - i11)) << i12) & this.f44624a[this.f44625b]) >> i12 : 0;
            i7 -= i11;
            int i14 = this.f44626c + i11;
            this.f44626c = i14;
            if (i14 == 8) {
                this.f44626c = 0;
                this.f44625b++;
            }
            i9 = i13;
        }
        if (i7 > 0) {
            while (i7 >= 8) {
                if (com.huawei.hms.scankit.util.b.a(this.f44624a, this.f44625b)) {
                    i9 = (i9 << 8) | (this.f44624a[this.f44625b] & 255);
                }
                this.f44625b++;
                i7 -= 8;
            }
            if (i7 > 0) {
                int i15 = 8 - i7;
                int i16 = (255 >> i15) << i15;
                if (com.huawei.hms.scankit.util.b.a(this.f44624a, this.f44625b)) {
                    i9 = ((i16 & this.f44624a[this.f44625b]) >> i15) | (i9 << i7);
                }
                this.f44626c += i7;
            }
        }
        return i9;
    }

    public int b() {
        return this.f44626c;
    }

    public int c() {
        return this.f44625b;
    }

    public int a() {
        return ((this.f44624a.length - this.f44625b) * 8) - this.f44626c;
    }
}
