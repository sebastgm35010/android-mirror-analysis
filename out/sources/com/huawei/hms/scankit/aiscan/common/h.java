package com.huawei.hms.scankit.aiscan.common;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f43740a = new h(4201, 4096, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f43741b = new h(1033, 1024, 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f43742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f43743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f43744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f43745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f43746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f43747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f43748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f43749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final i f43750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i f43751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f43752m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f43753n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f43754o;

    static {
        h hVar = new h(67, 64, 1);
        f43742c = hVar;
        f43743d = new h(19, 16, 1);
        f43744e = new h(285, 256, 0);
        h hVar2 = new h(301, 256, 1);
        f43745f = hVar2;
        f43746g = hVar2;
        f43747h = hVar;
    }

    public h(int i7, int i8, int i9) {
        this.f43753n = i7;
        this.f43752m = i8;
        this.f43754o = i9;
        this.f43748i = new int[i8];
        this.f43749j = new int[i8];
        int i10 = 1;
        for (int i11 = 0; i11 < i8; i11++) {
            this.f43748i[i11] = i10;
            i10 *= 2;
            if (i10 >= i8) {
                i10 = (i10 ^ i7) & (i8 - 1);
            }
        }
        for (int i12 = 0; i12 < i8 - 1; i12++) {
            this.f43749j[this.f43748i[i12]] = i12;
        }
        this.f43750k = new i(this, new int[]{0});
        this.f43751l = new i(this, new int[]{1});
    }

    static int a(int i7, int i8) {
        return i7 ^ i8;
    }

    i b() {
        return this.f43751l;
    }

    int c(int i7) {
        if (i7 != 0) {
            return this.f43749j[i7];
        }
        throw new IllegalArgumentException();
    }

    i d() {
        return this.f43750k;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f43753n) + ',' + this.f43752m + ')';
    }

    int a(int i7) {
        if (com.huawei.hms.scankit.util.b.a(this.f43748i, i7)) {
            return this.f43748i[i7];
        }
        return -1;
    }

    i b(int i7, int i8) {
        if (i7 < 0) {
            throw new IllegalArgumentException();
        }
        if (i8 == 0) {
            return this.f43750k;
        }
        int[] iArr = new int[i7 + 1];
        iArr[0] = i8;
        return new i(this, iArr);
    }

    int c(int i7, int i8) {
        if (i7 == 0 || i8 == 0) {
            return 0;
        }
        int[] iArr = this.f43748i;
        int[] iArr2 = this.f43749j;
        return iArr[(iArr2[i7] + iArr2[i8]) % (this.f43752m - 1)];
    }

    public int a() {
        return this.f43754o;
    }

    public int c() {
        return this.f43752m;
    }

    int b(int i7) {
        if (i7 != 0) {
            return this.f43748i[(this.f43752m - this.f43749j[i7]) - 1];
        }
        throw new ArithmeticException();
    }
}
