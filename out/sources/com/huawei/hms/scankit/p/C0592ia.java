package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0592ia {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f44418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44422e = -1;

    C0592ia(int i7, int i8, int i9, int i10) {
        this.f44418a = i7;
        this.f44419b = i8;
        this.f44420c = i9;
        this.f44421d = i10;
    }

    boolean a(int i7) {
        return i7 != -1 && this.f44420c == (i7 % 3) * 3;
    }

    int b() {
        return this.f44419b;
    }

    int c() {
        return this.f44422e;
    }

    int d() {
        return this.f44418a;
    }

    int e() {
        return this.f44421d;
    }

    int f() {
        return this.f44419b - this.f44418a;
    }

    boolean g() {
        return a(this.f44422e);
    }

    void h() {
        this.f44422e = ((this.f44421d / 30) * 3) + (this.f44420c / 3);
    }

    public String toString() {
        return this.f44422e + "|" + this.f44421d;
    }

    int a() {
        return this.f44420c;
    }

    void b(int i7) {
        this.f44422e = i7;
    }
}
