package com.google.android.libraries.navigation;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.ir.l {
    public l(Class cls, NavigationTransactionRecorder navigationTransactionRecorder, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, navigationTransactionRecorder, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        NavigationTransactionRecorder navigationTransactionRecorder = (NavigationTransactionRecorder) this.f26733b;
        com.google.android.libraries.navigation.internal.di.k kVar = (com.google.android.libraries.navigation.internal.di.k) ((com.google.android.libraries.navigation.internal.di.l) aVar).d();
        if (kVar != null) {
            navigationTransactionRecorder.f5603a = kVar;
        }
    }
}
