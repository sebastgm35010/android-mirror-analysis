package com.google.android.libraries.navigation.internal.yb;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes4.dex */
final class az extends bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile long f39627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    bj f39628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bj f39629c;

    public az(ReferenceQueue referenceQueue, Object obj, int i7, bj bjVar) {
        super(referenceQueue, obj, i7, bjVar);
        this.f39627a = Long.MAX_VALUE;
        int i8 = bi.f39653y;
        an anVar = an.INSTANCE;
        this.f39628b = anVar;
        this.f39629c = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final long b() {
        return this.f39627a;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final bj f() {
        return this.f39628b;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final bj h() {
        return this.f39629c;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void k(long j7) {
        this.f39627a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void l(bj bjVar) {
        this.f39628b = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void n(bj bjVar) {
        this.f39629c = bjVar;
    }
}
