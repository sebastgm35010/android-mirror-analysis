package com.google.android.libraries.navigation.internal.aey;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18964a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f18965b;

    public d(f fVar) {
        this.f18965b = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        p.c(this, consumer);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18964a < this.f18965b.f18971b;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* synthetic */ Double next() {
        return p.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble
    public final double nextDouble() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        double[] dArr = this.f18965b.f18970a;
        int i7 = this.f18964a;
        this.f18964a = i7 + 1;
        return dArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        f fVar = this.f18965b;
        int i7 = fVar.f18971b;
        fVar.f18971b = i7 - 1;
        int i8 = this.f18964a;
        int i9 = i8 - 1;
        this.f18964a = i9;
        double[] dArr = fVar.f18970a;
        System.arraycopy(dArr, i8, dArr, i9, i7 - i8);
    }

    @Override // java.util.PrimitiveIterator.OfDouble, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
