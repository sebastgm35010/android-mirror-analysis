package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
final class zc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f44640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f44641b = 0;

    zc(int i7) {
        this.f44640a = new byte[i7];
    }

    private void a(int i7, boolean z6) {
        if (!com.huawei.hms.scankit.util.b.a(this.f44640a, i7)) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f44640a[i7] = z6 ? (byte) 1 : (byte) 0;
    }

    void a(boolean z6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = this.f44641b;
            this.f44641b = i9 + 1;
            a(i9, z6);
        }
    }

    byte[] a(int i7) {
        int length = this.f44640a.length * i7;
        byte[] bArr = new byte[length];
        for (int i8 = 0; i8 < length; i8++) {
            bArr[i8] = this.f44640a[i8 / i7];
        }
        return bArr;
    }
}
