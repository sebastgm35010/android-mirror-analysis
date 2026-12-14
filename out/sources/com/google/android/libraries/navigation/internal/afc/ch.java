package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ch extends cf implements com.google.android.libraries.navigation.internal.afa.eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cj f19696a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch(cj cjVar) {
        super(cjVar);
        this.f19696a = cjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cf
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19696a.f19699b[i7]);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.afa.eg.c(this, consumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return com.google.android.libraries.navigation.internal.afa.eg.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        return this.f19696a.f19699b[b()];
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
