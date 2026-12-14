package com.google.android.libraries.navigation.internal.yb;

/* JADX INFO: loaded from: classes4.dex */
final class as extends at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile long f39612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    bj f39613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bj f39614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile long f39615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    bj f39616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    bj f39617f;

    public as(Object obj, int i7, bj bjVar) {
        super(obj, i7, bjVar);
        this.f39612a = Long.MAX_VALUE;
        int i8 = bi.f39653y;
        an anVar = an.INSTANCE;
        this.f39613b = anVar;
        this.f39614c = anVar;
        this.f39615d = Long.MAX_VALUE;
        this.f39616e = anVar;
        this.f39617f = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final long b() {
        return this.f39612a;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final long c() {
        return this.f39615d;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj f() {
        return this.f39613b;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj g() {
        return this.f39616e;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj h() {
        return this.f39614c;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj i() {
        return this.f39617f;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void k(long j7) {
        this.f39612a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void l(bj bjVar) {
        this.f39613b = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void m(bj bjVar) {
        this.f39616e = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void n(bj bjVar) {
        this.f39614c = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void o(bj bjVar) {
        this.f39617f = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void q(long j7) {
        this.f39615d = j7;
    }
}
