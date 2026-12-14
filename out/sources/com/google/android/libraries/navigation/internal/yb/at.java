package com.google.android.libraries.navigation.internal.yb;

/* JADX INFO: loaded from: classes4.dex */
class at extends q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Object f39618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f39619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final bj f39620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile ax f39621j = bi.f39651b;

    public at(Object obj, int i7, bj bjVar) {
        this.f39618g = obj;
        this.f39619h = i7;
        this.f39620i = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final int a() {
        return this.f39619h;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final ax d() {
        return this.f39621j;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final bj e() {
        return this.f39620i;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final Object j() {
        return this.f39618g;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.q, com.google.android.libraries.navigation.internal.yb.bj
    public final void p(ax axVar) {
        this.f39621j = axVar;
    }
}
