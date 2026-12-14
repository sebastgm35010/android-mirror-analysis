package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
class hw extends dc implements Serializable {
    private static final long serialVersionUID = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ij f40021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ij f40022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.y f40023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f40024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    transient ConcurrentMap f40025e;

    public hw(ij ijVar, ij ijVar2, com.google.android.libraries.navigation.internal.ya.y yVar, int i7, ConcurrentMap concurrentMap) {
        this.f40021a = ijVar;
        this.f40022b = ijVar2;
        this.f40023c = yVar;
        this.f40024d = i7;
        this.f40025e = concurrentMap;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dc
    protected final ConcurrentMap a() {
        return this.f40025e;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f40025e;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dc, com.google.android.libraries.navigation.internal.yc.dh
    protected final /* synthetic */ Map f() {
        return this.f40025e;
    }
}
