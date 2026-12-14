package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class eh extends em implements gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eq f19457a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh(eq eqVar) {
        super(eqVar);
        this.f19457a = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.em
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((LongConsumer) obj).accept(this.f19457a.f19477a[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        gr.c(this, consumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return gr.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        return this.f19457a.f19477a[b()];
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
