package com.google.android.libraries.navigation.internal.aex;

/* JADX INFO: loaded from: classes4.dex */
final class g extends bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final an f18941a;

    public g(an anVar) {
        super(0);
        this.f18941a = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be
    protected final byte a(int i7) {
        return this.f18941a.l(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.bg
    protected final int b() {
        return this.f18941a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be
    protected final /* bridge */ /* synthetic */ bd c(int i7, int i8) {
        return new g(this.f18941a, i7, i8);
    }

    public g(an anVar, int i7, int i8) {
        super(i7, i8);
        this.f18941a = anVar;
    }
}
