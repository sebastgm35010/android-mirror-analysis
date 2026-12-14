package com.google.android.libraries.navigation.internal.afb;

import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ag extends com.google.android.libraries.navigation.internal.aey.ac implements com.google.android.libraries.navigation.internal.aey.aa {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ah f19297c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(ah ahVar, int i7, int i8) {
        super(i7, i8);
        this.f19297c = ahVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.ab
    protected final double c(int i7) {
        return this.f19297c.f19298a.f19300c[i7];
    }

    @Override // com.google.android.libraries.navigation.internal.aey.ab, java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.ab
    protected final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.aey.aa e(int i7, int i8) {
        return new ag(this.f19297c, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.ab, java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining(doubleConsumer);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.ab, java.util.Spliterator.OfDouble
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        int i7 = this.f19297c.f19298a.f19301d;
        while (true) {
            int i8 = this.f18961a;
            if (i8 >= i7) {
                return;
            }
            double[] dArr = this.f19297c.f19298a.f19300c;
            this.f18961a = i8 + 1;
            doubleConsumer.accept(dArr[i8]);
        }
    }
}
