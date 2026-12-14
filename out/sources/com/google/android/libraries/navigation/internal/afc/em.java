package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class em extends er implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ep f19800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ et f19801b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em(et etVar) {
        super(etVar);
        this.f19801b = etVar;
        this.f19800a = new ep(etVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.afc.er
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ep epVar = this.f19800a;
        epVar.f19804a = i7;
        obj.accept(epVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        er.f();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ep next() {
        ep epVar = this.f19800a;
        epVar.f19804a = c();
        return epVar;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.e(consumer);
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        ep epVar = this.f19800a;
        epVar.f19804a = d();
        return epVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        er.g();
    }
}
