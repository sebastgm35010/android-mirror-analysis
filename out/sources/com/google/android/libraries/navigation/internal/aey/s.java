package com.google.android.libraries.navigation.internal.aey;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final q f18976a;

    public s(q qVar) {
        this.f18976a = qVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18976a.hasNext();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* synthetic */ Double next() {
        return p.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble
    public final double nextDouble() {
        return this.f18976a.nextDouble();
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    @Deprecated
    public final void forEachRemaining(Consumer consumer) {
        this.f18976a.forEachRemaining(consumer);
    }

    @Override // java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f18976a.forEachRemaining(doubleConsumer);
    }
}
