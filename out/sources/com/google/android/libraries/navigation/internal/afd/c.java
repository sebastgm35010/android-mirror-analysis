package com.google.android.libraries.navigation.internal.afd;

/* JADX INFO: loaded from: classes4.dex */
final class c extends bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final am f20135a;

    public c(am amVar) {
        super(0);
        this.f20135a = amVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.bb
    protected final int a() {
        return this.f20135a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az
    protected final /* bridge */ /* synthetic */ ay b(int i7, int i8) {
        return new c(this.f20135a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az
    protected final short c(int i7) {
        return this.f20135a.l(i7);
    }

    public c(am amVar, int i7, int i8) {
        super(i7, i8);
        this.f20135a = amVar;
    }
}
