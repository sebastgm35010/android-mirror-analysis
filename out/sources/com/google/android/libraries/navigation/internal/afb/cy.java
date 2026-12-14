package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
final class cy extends com.google.android.libraries.navigation.internal.afc.hm implements com.google.android.libraries.navigation.internal.afc.hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cz f19402a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy(cz czVar, int i7, int i8) {
        super(i7, i8);
        this.f19402a = czVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afc.hj a(int i7, int i8) {
        return new cy(this.f19402a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final /* bridge */ /* synthetic */ Object c(int i7) {
        dg dgVar = this.f19402a.f19403a;
        return new i(dgVar.f19412a[i7], dgVar.f19413b[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, java.util.Spliterator
    public final int characteristics() {
        return 16465;
    }
}
