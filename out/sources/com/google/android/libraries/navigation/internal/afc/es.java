package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class es extends er implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ et f19812a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es(et etVar) {
        super(etVar);
        this.f19812a = etVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.er
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        obj.accept(this.f19812a.f19814b[i7]);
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
        return this.f19812a.f19814b[c()];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        return this.f19812a.f19814b[d()];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        gv.c();
    }
}
