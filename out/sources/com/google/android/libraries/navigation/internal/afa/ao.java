package com.google.android.libraries.navigation.internal.afa;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ao extends am implements eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f19045a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao(aq aqVar) {
        super(aqVar);
        this.f19045a = aqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.am
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19045a.f19048b[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        eg.c(this, consumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return eg.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        return this.f19045a.f19048b[b()];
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
