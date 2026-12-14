package com.google.android.libraries.navigation.internal.yb;

/* JADX INFO: loaded from: classes4.dex */
final class ar extends at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile long f39609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    bj f39610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bj f39611c;

    public ar(Object obj, int i7, bj bjVar) {
        super(obj, i7, bjVar);
        this.f39609a = Long.MAX_VALUE;
        int i8 = bi.f39653y;
        an anVar = an.INSTANCE;
        this.f39610b = anVar;
        this.f39611c = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final long b() {
        return this.f39609a;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj f() {
        return this.f39610b;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj h() {
        return this.f39611c;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void k(long j7) {
        this.f39609a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void l(bj bjVar) {
        this.f39610b = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void n(bj bjVar) {
        this.f39611c = bjVar;
    }
}
