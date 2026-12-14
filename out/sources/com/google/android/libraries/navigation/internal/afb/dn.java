package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class dn extends ds implements com.google.android.libraries.navigation.internal.afc.gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final dq f19422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ du f19423b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn(du duVar) {
        super(duVar);
        this.f19423b = duVar;
        this.f19422a = new dq(duVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ds
    public final /* bridge */ /* synthetic */ void aP(Object obj, int i7) {
        dq dqVar = this.f19422a;
        dqVar.f19426a = i7;
        ((Consumer) obj).accept(dqVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        ds.i();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final dq next() {
        dq dqVar = this.f19422a;
        dqVar.f19426a = g();
        return dqVar;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        dq dqVar = this.f19422a;
        dqVar.f19426a = h();
        return dqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        ds.j();
    }
}
