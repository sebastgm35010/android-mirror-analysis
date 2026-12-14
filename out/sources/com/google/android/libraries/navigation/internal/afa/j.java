package com.google.android.libraries.navigation.internal.afa;

/* JADX INFO: loaded from: classes4.dex */
final class j extends fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final er f19279a;

    public j(er erVar) {
        super(0);
        this.f19279a = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh
    protected final int a(int i7) {
        return this.f19279a.n(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fl
    protected final int b() {
        return this.f19279a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh
    protected final /* bridge */ /* synthetic */ fg c(int i7, int i8) {
        return new j(this.f19279a, i7, i8);
    }

    public j(er erVar, int i7, int i8) {
        super(i7, i8);
        this.f19279a = erVar;
    }
}
