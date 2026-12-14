package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
public enum Pa {
    L(1),
    M(0),
    Q(3),
    H(2);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pa[] f44138e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f44140g;

    static {
        Pa pa = L;
        Pa pa2 = M;
        Pa pa3 = Q;
        f44138e = new Pa[]{pa2, pa, H, pa3};
    }

    Pa(int i7) {
        this.f44140g = i7;
    }

    public int a() {
        return this.f44140g;
    }

    public static Pa a(int i7) {
        if (i7 >= 0) {
            Pa[] paArr = f44138e;
            if (i7 < paArr.length) {
                return paArr[i7];
            }
        }
        throw new IllegalArgumentException();
    }
}
