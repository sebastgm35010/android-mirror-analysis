package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gw;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class aw extends bc implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ be f19060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ba f19061b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(be beVar) {
        super(beVar);
        this.f19060a = beVar;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ba next() {
        ba baVar = new ba(this.f19060a, g());
        this.f19061b = baVar;
        return baVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bc
    public final /* bridge */ /* synthetic */ void aM(Object obj, int i7) {
        ((Consumer) obj).accept(new ba(this.f19060a, i7));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        bc.i();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        ba baVar = new ba(this.f19060a, h());
        this.f19061b = baVar;
        return baVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bc, com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19061b.f19066a = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        bc.j();
    }
}
