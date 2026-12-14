package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class bs extends bq implements com.google.android.libraries.navigation.internal.afa.eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19337a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(bu buVar) {
        super(buVar);
        this.f19337a = buVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bq
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19337a.f19340b[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.afa.eg.c(this, consumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return com.google.android.libraries.navigation.internal.afa.eg.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        return this.f19337a.f19340b[b()];
    }

    @Override // java.util.PrimitiveIterator.OfInt
    public final /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        super.forEachRemaining((Object) intConsumer);
    }

    @Override // java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
