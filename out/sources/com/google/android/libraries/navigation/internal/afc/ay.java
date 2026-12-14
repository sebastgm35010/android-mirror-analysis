package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ay extends be implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19632a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final bc f19633h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay(bi biVar) {
        super(biVar);
        this.f19632a = biVar;
        this.f19633h = new bc(biVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.be
    public final /* bridge */ /* synthetic */ void aR(Object obj, int i7) {
        bc bcVar = this.f19633h;
        bcVar.f19637a = i7;
        ((Consumer) obj).accept(bcVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        bc bcVar = this.f19633h;
        bcVar.f19637a = d();
        return bcVar;
    }
}
