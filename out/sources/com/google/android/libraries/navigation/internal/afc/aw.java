package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class aw extends be implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19629a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private bc f19630h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(bi biVar) {
        super(biVar);
        this.f19629a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.be
    public final /* bridge */ /* synthetic */ void aR(Object obj, int i7) {
        bc bcVar = new bc(this.f19629a, i7);
        this.f19630h = bcVar;
        ((Consumer) obj).accept(bcVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        bc bcVar = new bc(this.f19629a, d());
        this.f19630h = bcVar;
        return bcVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.be, java.util.Iterator
    public final void remove() {
        super.remove();
        this.f19630h.f19637a = -1;
    }
}
