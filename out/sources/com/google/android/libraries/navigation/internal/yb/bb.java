package com.google.android.libraries.navigation.internal.yb;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
class bb extends WeakReference implements bj {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f39636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final bj f39637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    volatile ax f39638i;

    public bb(ReferenceQueue referenceQueue, Object obj, int i7, bj bjVar) {
        super(obj, referenceQueue);
        this.f39638i = bi.f39651b;
        this.f39636g = i7;
        this.f39637h = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bj
    public final int a() {
        return this.f39636g;
    }

    public long b() {
        throw new UnsupportedOperationException();
    }

    public long c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bj
    public final ax d() {
        return this.f39638i;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bj
    public final bj e() {
        return this.f39637h;
    }

    public bj f() {
        throw new UnsupportedOperationException();
    }

    public bj g() {
        throw new UnsupportedOperationException();
    }

    public bj h() {
        throw new UnsupportedOperationException();
    }

    public bj i() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bj
    public final Object j() {
        return get();
    }

    public void k(long j7) {
        throw new UnsupportedOperationException();
    }

    public void l(bj bjVar) {
        throw new UnsupportedOperationException();
    }

    public void m(bj bjVar) {
        throw new UnsupportedOperationException();
    }

    public void n(bj bjVar) {
        throw new UnsupportedOperationException();
    }

    public void o(bj bjVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.yb.bj
    public final void p(ax axVar) {
        this.f39638i = axVar;
    }

    public void q(long j7) {
        throw new UnsupportedOperationException();
    }
}
