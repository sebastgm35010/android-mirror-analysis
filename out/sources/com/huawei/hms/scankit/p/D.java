package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f43994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f43995b;

    private D(int i7, byte[] bArr) {
        this.f43994a = i7;
        this.f43995b = bArr;
    }

    static D[] a(byte[] bArr, K k7) {
        K.b bVarC = k7.c();
        K.a[] aVarArrA = bVarC.a();
        int iA = 0;
        for (K.a aVar : aVarArrA) {
            iA += aVar.a();
        }
        D[] dArr = new D[iA];
        int i7 = 0;
        for (K.a aVar2 : aVarArrA) {
            int i8 = 0;
            while (i8 < aVar2.a()) {
                int iB = aVar2.b();
                dArr[i7] = new D(iB, new byte[bVarC.b() + iB]);
                i8++;
                i7++;
            }
        }
        int length = dArr[0].f43995b.length - bVarC.b();
        int i9 = length - 1;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            int i12 = 0;
            while (i12 < i7) {
                dArr[i12].f43995b[i11] = bArr[i10];
                i12++;
                i10++;
            }
        }
        boolean z6 = k7.g() == 24;
        int i13 = z6 ? 8 : i7;
        int i14 = 0;
        while (i14 < i13) {
            dArr[i14].f43995b[i9] = bArr[i10];
            i14++;
            i10++;
        }
        int length2 = dArr[0].f43995b.length;
        while (length < length2) {
            int i15 = 0;
            while (i15 < i7) {
                int i16 = z6 ? (i15 + 8) % i7 : i15;
                dArr[i16].f43995b[(!z6 || i16 <= 7) ? length : length - 1] = bArr[i10];
                i15++;
                i10++;
            }
            length++;
        }
        if (i10 == bArr.length) {
            return dArr;
        }
        throw new IllegalArgumentException();
    }

    int b() {
        return this.f43994a;
    }

    byte[] a() {
        return this.f43995b;
    }
}
