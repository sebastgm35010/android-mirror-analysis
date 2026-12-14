package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
final class o extends ho {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final gu f20101a;

    public o(gu guVar) {
        super(0);
        this.f20101a = guVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ hj a(int i7, int i8) {
        return new o(this.f20101a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final Object c(int i7) {
        return this.f20101a.get(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ho
    protected final int d() {
        return this.f20101a.size();
    }

    public o(gu guVar, int i7, int i8) {
        super(i7, i8);
        this.f20101a = guVar;
    }
}
