package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dt extends ds implements com.google.android.libraries.navigation.internal.afc.gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19434a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt(du duVar) {
        super(duVar);
        this.f19434a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ds
    public final /* bridge */ /* synthetic */ void aP(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19434a.f19436b[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        com.google.android.libraries.navigation.internal.afc.gv.a();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f19434a.f19436b[g()];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        return this.f19434a.f19436b[h()];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        com.google.android.libraries.navigation.internal.afc.gv.c();
    }
}
