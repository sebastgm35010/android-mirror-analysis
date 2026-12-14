package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dm extends ds implements com.google.android.libraries.navigation.internal.afc.gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private dq f19421b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm(du duVar) {
        super(duVar);
        this.f19420a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ds
    public final /* bridge */ /* synthetic */ void aP(Object obj, int i7) {
        ((Consumer) obj).accept(new dq(this.f19420a, i7));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        ds.i();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        dq dqVar = new dq(this.f19420a, g());
        this.f19421b = dqVar;
        return dqVar;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        dq dqVar = new dq(this.f19420a, h());
        this.f19421b = dqVar;
        return dqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ds, com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19421b.f19426a = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        ds.j();
    }
}
