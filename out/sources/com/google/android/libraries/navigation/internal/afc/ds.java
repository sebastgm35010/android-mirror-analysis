package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ds extends dq implements com.google.android.libraries.navigation.internal.afb.gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19760a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds(du duVar) {
        super(duVar);
        this.f19760a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dq
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((LongConsumer) obj).accept(this.f19760a.f19763c[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.afb.gr.c(this, consumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return com.google.android.libraries.navigation.internal.afb.gr.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        return this.f19760a.f19763c[b()];
    }

    @Override // java.util.PrimitiveIterator.OfLong
    public final /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        super.forEachRemaining((Object) longConsumer);
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
