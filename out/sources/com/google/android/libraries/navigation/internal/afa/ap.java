package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ap extends an implements fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f19046a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(aq aqVar) {
        super(aqVar);
        this.f19046a = aqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.an
    public final /* bridge */ /* synthetic */ an a(int i7, int i8, boolean z6) {
        return new ap(this.f19046a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    /* JADX INFO: renamed from: aL */
    public final /* bridge */ /* synthetic */ fg trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.an
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19046a.f19048b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19043f ? 256 : 320;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    public final /* synthetic */ void d() {
        ff.c();
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        ff.a(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        d();
        return null;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return ff.b(this, consumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) super.e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(aq aqVar, int i7, int i8, boolean z6) {
        super(aqVar, i7, i8, z6);
        this.f19046a = aqVar;
    }

    @Override // java.util.Spliterator.OfInt
    public final /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        super.forEachRemaining((Object) intConsumer);
    }

    @Override // java.util.Spliterator.OfInt
    public final /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return super.tryAdvance((Object) intConsumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return (Spliterator.OfPrimitive) super.e();
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return (Spliterator) super.e();
    }
}
