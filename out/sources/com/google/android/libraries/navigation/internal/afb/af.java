package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class af implements com.google.android.libraries.navigation.internal.aey.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19295a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ah f19296b;

    public af(ah ahVar) {
        this.f19296b = ahVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        com.google.android.libraries.navigation.internal.aey.p.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19295a < this.f19296b.f19298a.f19301d;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* synthetic */ Double next() {
        return com.google.android.libraries.navigation.internal.aey.p.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble
    public final double nextDouble() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        double[] dArr = this.f19296b.f19298a.f19300c;
        int i7 = this.f19295a;
        this.f19295a = i7 + 1;
        return dArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19295a;
        if (i7 == 0) {
            throw new IllegalStateException();
        }
        ai aiVar = this.f19296b.f19298a;
        int i8 = aiVar.f19301d - i7;
        long[] jArr = aiVar.f19299b;
        System.arraycopy(jArr, i7, jArr, i7 - 1, i8);
        double[] dArr = this.f19296b.f19298a.f19300c;
        int i9 = this.f19295a;
        System.arraycopy(dArr, i9, dArr, i9 - 1, i8);
        this.f19296b.f19298a.f19301d--;
        this.f19295a--;
    }

    @Override // java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        int i7 = this.f19296b.f19298a.f19301d;
        while (true) {
            int i8 = this.f19295a;
            if (i8 >= i7) {
                return;
            }
            double[] dArr = this.f19296b.f19298a.f19300c;
            this.f19295a = i8 + 1;
            doubleConsumer.accept(dArr[i8]);
        }
    }
}
