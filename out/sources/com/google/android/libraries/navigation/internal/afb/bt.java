package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class bt extends br implements com.google.android.libraries.navigation.internal.afa.fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19338a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt(bu buVar) {
        super(buVar);
        this.f19338a = buVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.br
    public final /* bridge */ /* synthetic */ br a(int i7, int i8, boolean z6) {
        return new bt(this.f19338a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    /* JADX INFO: renamed from: aL */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afa.fg trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.br
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19338a.f19340b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19335f ? 256 : 320;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    public final /* synthetic */ void d() {
        com.google.android.libraries.navigation.internal.afa.ff.c();
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.afa.ff.a(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        d();
        return null;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return com.google.android.libraries.navigation.internal.afa.ff.b(this, consumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) super.e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt(bu buVar, int i7, int i8, boolean z6) {
        super(buVar, i7, i8, z6);
        this.f19338a = buVar;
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
