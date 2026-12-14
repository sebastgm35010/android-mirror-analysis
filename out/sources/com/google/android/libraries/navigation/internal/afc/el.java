package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class el extends er implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ et f19798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ep f19799b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el(et etVar) {
        super(etVar);
        this.f19798a = etVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.er
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        obj.accept(new ep(this.f19798a, i7));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        er.f();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.e(consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ep epVar = new ep(this.f19798a, c());
        this.f19799b = epVar;
        return epVar;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        ep epVar = new ep(this.f19798a, d());
        this.f19799b = epVar;
        return epVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.er, com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19799b.f19804a = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        er.g();
    }
}
