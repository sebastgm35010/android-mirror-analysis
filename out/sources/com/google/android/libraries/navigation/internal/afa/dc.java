package com.google.android.libraries.navigation.internal.afa;

import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class dc extends fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dd f19177a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(dd ddVar) {
        super(ddVar.f19284b);
        this.f19177a = ddVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh
    protected final int a(int i7) {
        return this.f19177a.f19178d.f19179a[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fl
    protected final int b() {
        return this.f19177a.f19285c;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh
    protected final /* bridge */ /* synthetic */ fg c(int i7, int i8) {
        return new dc(this.f19177a, i7, i8);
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
    private dc(dd ddVar, int i7, int i8) {
        super(i7, i8);
        this.f19177a = ddVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, java.util.Spliterator.OfInt
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(IntConsumer intConsumer) {
        int iE = e();
        while (true) {
            int i7 = this.f19262b;
            if (i7 >= iE) {
                return;
            }
            int[] iArr = this.f19177a.f19178d.f19179a;
            this.f19262b = i7 + 1;
            intConsumer.accept(iArr[i7]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, java.util.Spliterator.OfInt
    /* JADX INFO: renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final boolean tryAdvance2(IntConsumer intConsumer) {
        if (this.f19262b >= e()) {
            return false;
        }
        int[] iArr = this.f19177a.f19178d.f19179a;
        int i7 = this.f19262b;
        this.f19262b = i7 + 1;
        intConsumer.accept(iArr[i7]);
        return true;
    }
}
