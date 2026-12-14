package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
final class aa extends com.google.android.libraries.navigation.internal.afc.hm implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ab f19289a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(ab abVar, int i7, int i8) {
        super(i7, i8);
        this.f19289a = abVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj a(int i7, int i8) {
        return new aa(this.f19289a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ Object c(int i7) {
        ai aiVar = this.f19289a.f19290a;
        return new b(aiVar.f19299b[i7], aiVar.f19300c[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final int characteristics() {
        return 16465;
    }
}
