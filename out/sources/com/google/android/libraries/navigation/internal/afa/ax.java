package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gw;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ax extends bc implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ba f19062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ be f19063b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax(be beVar) {
        super(beVar);
        this.f19063b = beVar;
        this.f19062a = new ba(beVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bc
    public final /* bridge */ /* synthetic */ void aM(Object obj, int i7) {
        ba baVar = this.f19062a;
        baVar.f19066a = i7;
        ((Consumer) obj).accept(baVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        bc.i();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ba baVar = this.f19062a;
        baVar.f19066a = g();
        return baVar;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        ba baVar = this.f19062a;
        baVar.f19066a = h();
        return baVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        bc.j();
    }
}
