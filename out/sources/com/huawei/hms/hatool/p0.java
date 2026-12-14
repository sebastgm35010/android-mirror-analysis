package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes5.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f43473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43474b = 0;

    public p0(int i7) {
        this.f43473a = null;
        this.f43473a = new byte[i7];
    }

    public void a(byte[] bArr, int i7) {
        if (i7 <= 0) {
            return;
        }
        byte[] bArr2 = this.f43473a;
        int length = bArr2.length;
        int i8 = this.f43474b;
        if (length - i8 >= i7) {
            System.arraycopy(bArr, 0, bArr2, i8, i7);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i7) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i8);
            System.arraycopy(bArr, 0, bArr3, this.f43474b, i7);
            this.f43473a = bArr3;
        }
        this.f43474b += i7;
    }

    public int b() {
        return this.f43474b;
    }

    public byte[] a() {
        int i7 = this.f43474b;
        if (i7 <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i7];
        System.arraycopy(this.f43473a, 0, bArr, 0, i7);
        return bArr;
    }
}
