package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class en extends er implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ et f19802a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(et etVar) {
        super(etVar);
        this.f19802a = etVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.er
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        obj.accept(this.f19802a.f19813a[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        gv.a();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.e(consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.f19802a.f19813a[c()];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        return this.f19802a.f19813a[d()];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        gv.c();
    }
}
