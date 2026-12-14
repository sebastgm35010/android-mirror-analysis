package com.google.android.libraries.navigation.internal.afa;

/* JADX INFO: loaded from: classes4.dex */
final class m extends ej {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f19282a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, int i7) {
        super(i7);
        this.f19282a = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei
    protected final int g(int i7) {
        n nVar = this.f19282a;
        return nVar.f19283a.n(nVar.f19284b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei
    protected final int h() {
        n nVar = this.f19282a;
        return nVar.f19285c - nVar.f19284b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ej
    protected final void i(int i7, int i8) {
        this.f19282a.r(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ei
    protected final void j(int i7) {
        this.f19282a.o(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.ej
    protected final void k(int i7, int i8) {
        this.f19282a.p(i7, i8);
    }
}
