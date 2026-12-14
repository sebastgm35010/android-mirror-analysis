package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ed implements fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ee f19212c;

    private ed(ee eeVar, int i7, int i8) {
        this.f19212c = eeVar;
        this.f19210a = i7;
        this.f19211b = i8;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aL */
    public final fg trySplit() {
        int i7 = this.f19211b;
        int i8 = this.f19210a;
        int i9 = (i7 - i8) >> 1;
        if (i9 <= 1) {
            return null;
        }
        int i10 = i9 + i8;
        this.f19210a = i10;
        return new ed(this.f19212c, i8, i10);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 17744;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    public final /* synthetic */ void d() {
        ff.c();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f19211b - this.f19210a;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        ff.a(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        d();
        return null;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return ff.b(this, consumer);
    }

    public ed(ee eeVar) {
        this(eeVar, 0, eeVar.f19215b.length);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        while (true) {
            int i7 = this.f19210a;
            if (i7 >= this.f19211b) {
                return;
            }
            intConsumer.accept(this.f19212c.f19215b[i7]);
            this.f19210a++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        int i7 = this.f19210a;
        if (i7 >= this.f19211b) {
            return false;
        }
        ee eeVar = this.f19212c;
        this.f19210a = i7 + 1;
        intConsumer.accept(eeVar.f19215b[i7]);
        return true;
    }
}
