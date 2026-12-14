package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ct extends cr implements gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cv f19382a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct(cv cvVar) {
        super(cvVar);
        this.f19382a = cvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.cr
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((LongConsumer) obj).accept(this.f19382a.f19385c[i7]);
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
        return this.f19382a.f19385c[b()];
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
