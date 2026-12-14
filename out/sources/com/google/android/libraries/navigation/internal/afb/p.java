package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
final class p extends hq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final gy f19604a;

    public p(gy gyVar) {
        super(0);
        this.f19604a = gyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hq
    protected final int a() {
        return this.f19604a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final long b(int i7) {
        return this.f19604a.m(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final /* bridge */ /* synthetic */ hl c(int i7, int i8) {
        return new p(this.f19604a, i7, i8);
    }

    public p(gy gyVar, int i7, int i8) {
        super(i7, i8);
        this.f19604a = gyVar;
    }
}
