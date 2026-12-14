package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ew implements fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f19246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f19248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ ex f19250f;

    public ew(ex exVar) {
        this.f19250f = exVar;
        this.f19245a = 0;
        this.f19246b = exVar.f19254d;
        this.f19247c = 0;
        this.f19248d = exVar.f19253c;
        this.f19249e = false;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ew trySplit() {
        int i7;
        int i8 = this.f19246b;
        int i9 = this.f19245a;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        ew ewVar = new ew(this.f19250f, i9, i10, this.f19248d);
        this.f19245a = i10;
        this.f19248d = false;
        this.f19249e = true;
        return ewVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    /* JADX INFO: renamed from: aL */
    public final /* bridge */ /* synthetic */ fg trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19249e ? 257 : 321;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    public final /* synthetic */ void d() {
        ff.c();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        if (!this.f19249e) {
            return this.f19250f.f19257g - this.f19247c;
        }
        ex exVar = this.f19250f;
        return Math.min(exVar.f19257g - this.f19247c, ((long) ((((double) exVar.n()) / ((double) this.f19250f.f19254d)) * ((double) (this.f19246b - this.f19245a)))) + (this.f19248d ? 1L : 0L));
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

    public ew(ex exVar, int i7, int i8, boolean z6) {
        this.f19250f = exVar;
        this.f19247c = 0;
        this.f19245a = i7;
        this.f19246b = i8;
        this.f19248d = z6;
        this.f19249e = true;
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        ex exVar = this.f19250f;
        int[] iArr = exVar.f19251a;
        if (this.f19248d) {
            this.f19248d = false;
            intConsumer.accept(iArr[exVar.f19254d]);
            this.f19247c++;
        }
        while (true) {
            int i7 = this.f19245a;
            if (i7 >= this.f19246b) {
                return;
            }
            int i8 = iArr[i7];
            if (i8 != 0) {
                intConsumer.accept(i8);
                this.f19247c++;
            }
            this.f19245a++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        if (this.f19248d) {
            this.f19248d = false;
            this.f19247c++;
            ex exVar = this.f19250f;
            intConsumer.accept(exVar.f19251a[exVar.f19254d]);
            return true;
        }
        int[] iArr = this.f19250f.f19251a;
        while (true) {
            int i7 = this.f19245a;
            if (i7 >= this.f19246b) {
                return false;
            }
            int i8 = i7 + 1;
            int i9 = iArr[i7];
            if (i9 != 0) {
                this.f19247c++;
                this.f19245a = i8;
                intConsumer.accept(i9);
                return true;
            }
            this.f19245a = i8;
        }
    }
}
