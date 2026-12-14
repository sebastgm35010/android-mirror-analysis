package com.google.android.libraries.navigation.internal.afc;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ci extends cg implements com.google.android.libraries.navigation.internal.afa.fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cj f19697a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci(cj cjVar) {
        super(cjVar);
        this.f19697a = cjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cg
    public final /* bridge */ /* synthetic */ cg a(int i7, int i8, boolean z6) {
        return new ci(this.f19697a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    /* JADX INFO: renamed from: aL */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afa.fg trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.cg
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((IntConsumer) obj).accept(this.f19697a.f19699b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19694f ? 256 : 320;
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
    public ci(cj cjVar, int i7, int i8, boolean z6) {
        super(cjVar, i7, i8, z6);
        this.f19697a = cjVar;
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
