package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class fi implements fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f19263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f19264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19267e;

    public fi(int[] iArr, int i7, int i8, int i9) {
        this.f19263a = iArr;
        this.f19265c = i7;
        this.f19266d = i8;
        this.f19264b = i9 | 16720;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aL */
    public final fg trySplit() {
        int i7 = this.f19266d;
        int i8 = this.f19267e;
        int i9 = (i7 - i8) >> 1;
        if (i9 <= 1) {
            return null;
        }
        int i10 = this.f19265c + i8;
        this.f19267e = i8 + i9;
        return new fi(this.f19263a, i10, i9, this.f19264b);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19264b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    public final /* synthetic */ void d() {
        ff.c();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f19266d - this.f19267e;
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

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        while (true) {
            int i7 = this.f19267e;
            if (i7 >= this.f19266d) {
                return;
            }
            intConsumer.accept(this.f19263a[this.f19265c + i7]);
            this.f19267e++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        if (this.f19267e >= this.f19266d) {
            return false;
        }
        Objects.requireNonNull(intConsumer);
        int[] iArr = this.f19263a;
        int i7 = this.f19265c;
        int i8 = this.f19267e;
        this.f19267e = i8 + 1;
        intConsumer.accept(iArr[i7 + i8]);
        return true;
    }
}
