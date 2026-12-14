package com.google.android.libraries.navigation.internal.afd;

/* JADX INFO: loaded from: classes4.dex */
final class f extends al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f20138a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, int i7) {
        super(i7);
        this.f20138a = gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak
    protected final int j() {
        g gVar = this.f20138a;
        return gVar.f20141c - gVar.f20140b;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak
    protected final short k(int i7) {
        g gVar = this.f20138a;
        return gVar.f20139a.l(gVar.f20140b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.al
    protected final void l(int i7, short s6) {
        this.f20138a.o(i7, s6);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ak
    protected final void m(int i7) {
        this.f20138a.m(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.al
    protected final void n(int i7, short s6) {
        this.f20138a.n(i7, s6);
    }
}
