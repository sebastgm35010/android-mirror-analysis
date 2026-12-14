package com.google.android.libraries.navigation.internal.afa;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i implements eh {
    protected i() {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        eg.c(this, consumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public /* synthetic */ Integer next() {
        return eg.a(this);
    }

    @Override // java.util.PrimitiveIterator.OfInt, java.util.Iterator, java.util.ListIterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
