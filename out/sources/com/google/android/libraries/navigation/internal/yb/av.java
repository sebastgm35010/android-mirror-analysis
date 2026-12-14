package com.google.android.libraries.navigation.internal.yb;

/* JADX INFO: loaded from: classes4.dex */
final class av extends at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile long f39623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    bj f39624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bj f39625c;

    public av(Object obj, int i7, bj bjVar) {
        super(obj, i7, bjVar);
        this.f39623a = Long.MAX_VALUE;
        int i8 = bi.f39653y;
        an anVar = an.INSTANCE;
        this.f39624b = anVar;
        this.f39625c = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final long c() {
        return this.f39623a;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj g() {
        return this.f39624b;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj i() {
        return this.f39625c;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void m(bj bjVar) {
        this.f39624b = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void o(bj bjVar) {
        this.f39625c = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void q(long j7) {
        this.f39623a = j7;
    }
}
