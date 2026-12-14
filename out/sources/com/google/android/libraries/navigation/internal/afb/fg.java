package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class fg extends fl implements gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fp f19498a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg(fp fpVar) {
        super(fpVar);
        this.f19498a = fpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.fl
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((LongConsumer) obj).accept(this.f19498a.f19518a[i7]);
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
        return this.f19498a.f19518a[b()];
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
