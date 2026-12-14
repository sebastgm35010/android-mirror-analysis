package com.google.android.libraries.navigation.internal.afc;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class dt extends dr implements com.google.android.libraries.navigation.internal.afb.hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19761a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt(du duVar) {
        super(duVar);
        this.f19761a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dr
    public final /* bridge */ /* synthetic */ dr a(int i7, int i8, boolean z6) {
        return new dt(this.f19761a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    /* JADX INFO: renamed from: aO */
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.afb.hl trySplit() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dr
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((LongConsumer) obj).accept(this.f19761a.f19763c[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19758f ? 256 : 320;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    public final /* synthetic */ com.google.android.libraries.navigation.internal.afb.gk d() {
        return com.google.android.libraries.navigation.internal.afb.hk.d();
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.afb.hk.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return com.google.android.libraries.navigation.internal.afb.hk.c(this, consumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
        return (Spliterator.OfLong) super.e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt(du duVar, int i7, int i8, boolean z6) {
        super(duVar, i7, i8, z6);
        this.f19761a = duVar;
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
