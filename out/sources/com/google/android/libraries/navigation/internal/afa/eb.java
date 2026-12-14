package com.google.android.libraries.navigation.internal.afa;

import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class eb extends fj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ec f19205a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(ec ecVar) {
        super(ecVar.f19207b, ecVar.f19208c);
        this.f19205a = ecVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh
    protected final int a(int i7) {
        return this.f19205a.f19209d[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh
    protected final /* bridge */ /* synthetic */ fg c(int i7, int i8) {
        return new eb(this.f19205a, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, java.util.Spliterator
    public final int characteristics() {
        return 17744;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining(intConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance(intConsumer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private eb(ec ecVar, int i7, int i8) {
        super(i7, i8);
        this.f19205a = ecVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, java.util.Spliterator.OfInt
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(IntConsumer intConsumer) {
        while (true) {
            int i7 = this.f19268c;
            int i8 = this.f19262b;
            if (i8 >= i7) {
                return;
            }
            ec ecVar = this.f19205a;
            this.f19262b = i8 + 1;
            intConsumer.accept(ecVar.f19209d[i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, java.util.Spliterator.OfInt
    /* JADX INFO: renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final boolean tryAdvance2(IntConsumer intConsumer) {
        int i7 = this.f19262b;
        if (i7 >= this.f19268c) {
            return false;
        }
        ec ecVar = this.f19205a;
        this.f19262b = i7 + 1;
        intConsumer.accept(ecVar.f19209d[i7]);
        return true;
    }
}
