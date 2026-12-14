package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class bs extends bw implements fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19099a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs(bz bzVar) {
        super(bzVar);
        this.f19099a = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bw
    public final /* bridge */ /* synthetic */ bw a(int i7, int i8, boolean z6) {
        return new bs(this.f19099a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    /* JADX INFO: renamed from: aL */
    public final /* bridge */ /* synthetic */ fg trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bw
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19099a.f19117a[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19113f ? 257 : 321;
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
    public bs(bz bzVar, int i7, int i8, boolean z6) {
        super(bzVar, i7, i8, z6);
        this.f19099a = bzVar;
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
