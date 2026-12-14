package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class io extends im implements com.google.android.libraries.navigation.internal.afa.eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f19983a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io(iq iqVar) {
        super(iqVar);
        this.f19983a = iqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.im
    public final /* bridge */ /* synthetic */ void a(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19983a.f19986b[i7]);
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
        return this.f19983a.f19986b[c()];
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
