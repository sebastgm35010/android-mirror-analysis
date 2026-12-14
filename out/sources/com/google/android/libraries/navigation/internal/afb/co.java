package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class co extends cs implements hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cv f19366a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co(cv cvVar) {
        super(cvVar);
        this.f19366a = cvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.cs
    public final /* bridge */ /* synthetic */ cs a(int i7, int i8, boolean z6) {
        return new co(this.f19366a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    /* JADX INFO: renamed from: aO */
    public final /* bridge */ /* synthetic */ hl trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.cs
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((LongConsumer) obj).accept(this.f19366a.f19384b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19380f ? 257 : 321;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    public final /* synthetic */ gk d() {
        return hk.d();
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        hk.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return hk.c(this, consumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
        return (Spliterator.OfLong) super.e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co(cv cvVar, int i7, int i8, boolean z6) {
        super(cvVar, i7, i8, z6);
        this.f19366a = cvVar;
    }

    @Override // java.util.Spliterator.OfLong
    public final /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        super.forEachRemaining((Object) longConsumer);
    }

    @Override // java.util.Spliterator.OfLong
    public final /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return super.tryAdvance((Object) longConsumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return (Spliterator.OfPrimitive) super.e();
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return (Spliterator) super.e();
    }
}
