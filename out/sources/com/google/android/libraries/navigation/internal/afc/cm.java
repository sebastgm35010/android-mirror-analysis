package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
final class cm extends hm implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cn f19716a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm(cn cnVar, int i7, int i8) {
        super(i7, i8);
        this.f19716a = cnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ hj a(int i7, int i8) {
        return new cm(this.f19716a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ Object c(int i7) {
        cu cuVar = this.f19716a.f19717a;
        return new g(cuVar.f19726b[i7], cuVar.f19727c[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final int characteristics() {
        return 16465;
    }
}
