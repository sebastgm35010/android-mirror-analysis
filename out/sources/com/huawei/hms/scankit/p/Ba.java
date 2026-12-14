package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
final class Ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f43975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f43976b;

    private Ba(int i7, byte[] bArr) {
        this.f43975a = i7;
        this.f43976b = bArr;
    }

    static Ba[] a(byte[] bArr, Ya ya, Pa pa) {
        if (bArr.length != ya.d()) {
            throw new IllegalArgumentException();
        }
        Ya.b bVarA = ya.a(pa);
        Ya.a[] aVarArrA = bVarA.a();
        int iA = 0;
        for (Ya.a aVar : aVarArrA) {
            iA += aVar.a();
        }
        Ba[] baArr = new Ba[iA];
        int i7 = 0;
        for (Ya.a aVar2 : aVarArrA) {
            int i8 = 0;
            while (i8 < aVar2.a()) {
                int iB = aVar2.b();
                baArr[i7] = new Ba(iB, new byte[bVarA.b() + iB]);
                i8++;
                i7++;
            }
        }
        int length = baArr[0].f43976b.length;
        int i9 = iA - 1;
        while (i9 >= 0 && baArr[i9].f43976b.length != length) {
            i9--;
        }
        return a(baArr, bArr, length, bVarA, i7, i9 + 1);
    }

    int b() {
        return this.f43975a;
    }

    private static Ba[] a(Ba[] baArr, byte[] bArr, int i7, Ya.b bVar, int i8, int i9) {
        int iB = i7 - bVar.b();
        int i10 = 0;
        for (int i11 = 0; i11 < iB; i11++) {
            int i12 = 0;
            while (i12 < i8) {
                baArr[i12].f43976b[i11] = bArr[i10];
                i12++;
                i10++;
            }
        }
        int i13 = i9;
        while (i13 < i8) {
            baArr[i13].f43976b[iB] = bArr[i10];
            i13++;
            i10++;
        }
        int length = baArr[0].f43976b.length;
        while (iB < length) {
            int i14 = 0;
            while (i14 < i8) {
                int i15 = i14 < i9 ? iB : iB + 1;
                if (i14 >= 0 && i14 < baArr.length && com.huawei.hms.scankit.util.b.a(baArr[i14].f43976b, i15) && com.huawei.hms.scankit.util.b.a(bArr, i10)) {
                    baArr[i14].f43976b[i15] = bArr[i10];
                    i14++;
                    i10++;
                } else {
                    throw new ArrayIndexOutOfBoundsException();
                }
            }
            iB++;
        }
        return baArr;
    }

    byte[] a() {
        return this.f43976b;
    }
}
