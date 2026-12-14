package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
abstract class Xb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Xb f44272a = new Vb(null, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Xb f44273b;

    Xb(Xb xb) {
        this.f44273b = xb;
    }

    final Xb a() {
        return this.f44273b;
    }

    abstract void a(C0650x c0650x, byte[] bArr);

    final Xb b(int i7, int i8) {
        return new Sb(this, i7, i8);
    }

    final Xb a(int i7, int i8) {
        return new Vb(this, i7, i8);
    }
}
