package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
final class dx extends hm implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dy f19780a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx(dy dyVar, int i7, int i8) {
        super(i7, i8);
        this.f19780a = dyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ hj a(int i7, int i8) {
        return new dx(this.f19780a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ Object c(int i7) {
        ef efVar = this.f19780a.f19781a;
        return new j(efVar.f19790a[i7], efVar.f19791b[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final int characteristics() {
        return 16465;
    }
}
