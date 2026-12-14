package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
final class s extends gu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f19607a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, int i7) {
        super(i7);
        this.f19607a = tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt
    protected final int g() {
        t tVar = this.f19607a;
        return tVar.f19610c - tVar.f19609b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt
    protected final long h(int i7) {
        t tVar = this.f19607a;
        return tVar.f19608a.m(tVar.f19609b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gu
    protected final void i(int i7, long j7) {
        this.f19607a.q(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gt
    protected final void j(int i7) {
        this.f19607a.n(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gu
    protected final void k(int i7, long j7) {
        this.f19607a.o(i7, j7);
    }
}
