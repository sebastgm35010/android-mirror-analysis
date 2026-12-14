package com.google.android.libraries.navigation.internal.aex;

/* JADX INFO: loaded from: classes4.dex */
final class e extends am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f18937a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, int i7) {
        super(i7);
        this.f18937a = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al
    protected final byte j(int i7) {
        f fVar = this.f18937a;
        return fVar.f18938a.l(fVar.f18939b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al
    protected final int k() {
        f fVar = this.f18937a;
        return fVar.f18940c - fVar.f18939b;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.am
    protected final void l(int i7, byte b7) {
        this.f18937a.p(i7, b7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.al
    protected final void m(int i7) {
        this.f18937a.m(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.am
    protected final void n(int i7, byte b7) {
        this.f18937a.n(i7, b7);
    }
}
