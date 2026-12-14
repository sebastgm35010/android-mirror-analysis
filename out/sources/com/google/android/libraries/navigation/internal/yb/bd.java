package com.google.android.libraries.navigation.internal.yb;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes4.dex */
final class bd extends bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile long f39640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    bj f39641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bj f39642c;

    public bd(ReferenceQueue referenceQueue, Object obj, int i7, bj bjVar) {
        super(referenceQueue, obj, i7, bjVar);
        this.f39640a = Long.MAX_VALUE;
        int i8 = bi.f39653y;
        an anVar = an.INSTANCE;
        this.f39641b = anVar;
        this.f39642c = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final long c() {
        return this.f39640a;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final bj g() {
        return this.f39641b;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final bj i() {
        return this.f39642c;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void m(bj bjVar) {
        this.f39641b = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void o(bj bjVar) {
        this.f39642c = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void q(long j7) {
        this.f39640a = j7;
    }
}
