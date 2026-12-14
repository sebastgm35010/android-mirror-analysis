package com.google.android.libraries.navigation.internal.afc;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bh extends bf implements com.google.android.libraries.navigation.internal.aez.ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19653a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bi biVar) {
        super(biVar);
        this.f19653a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.ao
    public final /* synthetic */ com.google.android.libraries.navigation.internal.aez.o a() {
        return com.google.android.libraries.navigation.internal.aez.an.d();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bf
    public final /* bridge */ /* synthetic */ bf aS(int i7, int i8, boolean z6) {
        return new bh(this.f19653a, i7, i8, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bf
    public final /* bridge */ /* synthetic */ void c(Object obj, int i7) {
        ((com.google.android.libraries.navigation.internal.aez.s) obj).c(this.f19653a.f19655b[i7]);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19650f ? 256 : 320;
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.aez.an.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return a();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return com.google.android.libraries.navigation.internal.aez.an.c(this, consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return (Spliterator.OfPrimitive) super.d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bi biVar, int i7, int i8, boolean z6) {
        super(biVar, i7, i8, z6);
        this.f19653a = biVar;
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return (Spliterator) super.d();
    }
}
