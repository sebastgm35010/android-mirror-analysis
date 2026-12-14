package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0646w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0642v f44592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0654y f44593b;

    public C0646w(AbstractC0642v abstractC0642v) {
        if (abstractC0642v == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.f44592a = abstractC0642v;
    }

    public C0650x a(int i7, int i8) throws C0546a {
        int i9;
        int iE = e();
        if (iE < 45) {
            throw C0546a.a();
        }
        C0650x c0650x = new C0650x(iE);
        byte[] bArr = new byte[iE];
        a().c().a(i7, bArr);
        int[] iArr = new int[iE];
        int[] iArr2 = new int[iE];
        int i10 = bArr[0] & 255;
        iArr[0] = i10;
        iArr2[0] = i10 * i10;
        for (int i11 = 1; i11 < iE; i11++) {
            iArr[i11] = iArr[i11 - 1] + (bArr[i11] & 255);
        }
        if (i8 != 0) {
            return a(45, iE, iArr, iArr2, bArr, 22);
        }
        int i12 = 23;
        while (true) {
            i9 = iE - 22;
            if (i12 >= i9) {
                break;
            }
            if ((bArr[i12] & 255) + 5 < (iArr[i12 + 22] - iArr[i12 - 23]) / 45) {
                c0650x.d(i12);
            }
            i12++;
        }
        if (c0650x.a(23)) {
            c0650x.c(0, 23);
        }
        if (c0650x.a(iE - 23)) {
            c0650x.c(i9, iE);
        }
        return c0650x;
    }

    public C0654y b() throws C0546a {
        if (this.f44593b == null) {
            this.f44593b = this.f44592a.a();
        }
        return this.f44593b;
    }

    public int c() {
        return this.f44592a.b();
    }

    public byte[] d() {
        return this.f44592a.c().b();
    }

    public int e() {
        return this.f44592a.d();
    }

    private C0650x a(int i7, int i8, int[] iArr, int[] iArr2, byte[] bArr, int i9) {
        int i10;
        C0650x c0650x = new C0650x(i8);
        for (int i11 = 1; i11 < i8; i11++) {
            int i12 = iArr2[i11 - 1];
            byte b7 = bArr[i11];
            iArr2[i11] = i12 + ((b7 & 255) * (b7 & 255));
        }
        int i13 = i9 + 1;
        int i14 = i13;
        while (true) {
            i10 = i8 - i9;
            if (i14 >= i10) {
                break;
            }
            int i15 = i14 + i9;
            int i16 = (i14 - i9) - 1;
            double d7 = iArr[i15] - iArr[i16];
            double d8 = i7;
            if ((bArr[i14] & 255) <= (d7 / d8) * ((((double) 0.5f) * (Math.sqrt((((double) (iArr2[i15] - iArr2[i16])) - ((d7 * d7) / d8)) / ((double) (i7 - 1))) / ((double) 127))) + 1.0d)) {
                c0650x.d(i14);
            }
            i14++;
        }
        if (c0650x.a(i13)) {
            c0650x.c(0, i13);
        }
        if (c0650x.a(i10 - 1)) {
            c0650x.c(i10, i8);
        }
        return c0650x;
    }

    public C0650x a(int i7, C0650x c0650x) throws C0546a {
        return this.f44592a.a(i7, c0650x);
    }

    public void a(C0654y c0654y) {
        this.f44593b = c0654y;
    }

    public C0646w a(int i7, int i8, int i9, int i10) {
        return new C0646w(this.f44592a.a(this.f44592a.c().a(i7, i8, i9, i10)));
    }

    public AbstractC0642v a() {
        return this.f44592a;
    }
}
