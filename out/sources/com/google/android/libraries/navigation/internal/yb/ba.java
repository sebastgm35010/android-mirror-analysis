package com.google.android.libraries.navigation.internal.yb;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes4.dex */
final class ba extends bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile long f39630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    bj f39631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    bj f39632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile long f39633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    bj f39634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    bj f39635f;

    public ba(ReferenceQueue referenceQueue, Object obj, int i7, bj bjVar) {
        super(referenceQueue, obj, i7, bjVar);
        this.f39630a = Long.MAX_VALUE;
        int i8 = bi.f39653y;
        an anVar = an.INSTANCE;
        this.f39631b = anVar;
        this.f39632c = anVar;
        this.f39633d = Long.MAX_VALUE;
        this.f39634e = anVar;
        this.f39635f = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final long b() {
        return this.f39630a;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final long c() {
        return this.f39633d;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final bj f() {
        return this.f39631b;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final bj g() {
        return this.f39634e;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final bj h() {
        return this.f39632c;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final bj i() {
        return this.f39635f;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void k(long j7) {
        this.f39630a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void l(bj bjVar) {
        this.f39631b = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void m(bj bjVar) {
        this.f39634e = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void n(bj bjVar) {
        this.f39632c = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void o(bj bjVar) {
        this.f39635f = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bb, com.google.android.libraries.navigation.internal.yb.bj
    public final void q(long j7) {
        this.f39633d = j7;
    }
}
