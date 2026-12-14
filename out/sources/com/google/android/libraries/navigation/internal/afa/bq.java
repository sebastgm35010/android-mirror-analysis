package com.google.android.libraries.navigation.internal.afa;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class bq extends bv implements eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19097a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq(bz bzVar) {
        super(bzVar);
        this.f19097a = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bv
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19097a.f19117a[i7]);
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
        return this.f19097a.f19117a[b()];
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
