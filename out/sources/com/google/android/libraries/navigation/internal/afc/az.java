package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class az extends be implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19634a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az(bi biVar) {
        super(biVar);
        this.f19634a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.be
    public final /* bridge */ /* synthetic */ void aR(Object obj, int i7) {
        ((Consumer) obj).accept(this.f19634a.f19654a[i7]);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Consumer consumer) {
        super.forEachRemaining((Object) consumer);
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f19634a.f19654a[d()];
    }
}
