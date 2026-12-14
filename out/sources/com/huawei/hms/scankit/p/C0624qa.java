package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0624qa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0624qa f44534a = new C0624qa(929, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f44535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f44536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0627ra f44537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0627ra f44538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f44539f;

    private C0624qa(int i7, int i8) {
        this.f44539f = i7;
        this.f44535b = new int[i7];
        this.f44536c = new int[i7];
        int i9 = 1;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f44535b[i10] = i9;
            i9 = (i9 * i8) % i7;
        }
        for (int i11 = 0; i11 < i7 - 1; i11++) {
            this.f44536c[this.f44535b[i11]] = i11;
        }
        this.f44537d = new C0627ra(this, new int[]{0});
        this.f44538e = new C0627ra(this, new int[]{1});
    }

    C0627ra a() {
        return this.f44538e;
    }

    C0627ra b(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        if (i8 == 0) {
            return this.f44537d;
        }
        int[] iArr = new int[i7 + 1];
        iArr[0] = i8;
        return new C0627ra(this, iArr);
    }

    C0627ra c() {
        return this.f44537d;
    }

    int d(int i7, int i8) {
        int i9 = this.f44539f;
        return ((i7 + i9) - i8) % i9;
    }

    int a(int i7, int i8) {
        return (i7 + i8) % this.f44539f;
    }

    int c(int i7) {
        if (i7 != 0) {
            return this.f44536c[i7];
        }
        throw new IllegalArgumentException();
    }

    int a(int i7) {
        return this.f44535b[i7];
    }

    int c(int i7, int i8) {
        if (i7 <= 0 || i8 <= 0) {
            return 0;
        }
        int[] iArr = this.f44535b;
        int[] iArr2 = this.f44536c;
        return iArr[(iArr2[i7] + iArr2[i8]) % (this.f44539f - 1)];
    }

    int b(int i7) {
        if (i7 != 0) {
            return this.f44535b[(this.f44539f - this.f44536c[i7]) - 1];
        }
        throw new ArithmeticException();
    }

    int b() {
        return this.f44539f;
    }
}
