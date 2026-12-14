package com.google.android.libraries.navigation.internal.afb;

import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class gw implements gs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final gs f19563a;

    public gw(gs gsVar) {
        this.f19563a = gsVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19563a.hasNext();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return gr.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        return this.f19563a.nextLong();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    @Deprecated
    public final void forEachRemaining(Consumer consumer) {
        this.f19563a.forEachRemaining(consumer);
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(LongConsumer longConsumer) {
        this.f19563a.forEachRemaining(longConsumer);
    }
}
