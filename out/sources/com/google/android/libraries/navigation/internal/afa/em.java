package com.google.android.libraries.navigation.internal.afa;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class em implements eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final eh f19221a;

    public em(eh ehVar) {
        this.f19221a = ehVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19221a.hasNext();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return eg.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        return this.f19221a.nextInt();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    @Deprecated
    public final void forEachRemaining(Consumer consumer) {
        this.f19221a.forEachRemaining(consumer);
    }

    @Override // java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(IntConsumer intConsumer) {
        this.f19221a.forEachRemaining(intConsumer);
    }
}
