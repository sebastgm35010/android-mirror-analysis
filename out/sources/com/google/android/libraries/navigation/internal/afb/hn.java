package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class hn implements hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long[] f19588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f19589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19592e;

    public hn(long[] jArr, int i7, int i8, int i9) {
        this.f19588a = jArr;
        this.f19590c = i7;
        this.f19591d = i8;
        this.f19589b = i9 | 16720;
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aO */
    public final hl trySplit() {
        int i7 = this.f19591d;
        int i8 = this.f19592e;
        int i9 = (i7 - i8) >> 1;
        if (i9 <= 1) {
            return null;
        }
        int i10 = this.f19590c + i8;
        this.f19592e = i8 + i9;
        return new hn(this.f19588a, i10, i9, this.f19589b);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19589b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    public final /* synthetic */ gk d() {
        return hk.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f19591d - this.f19592e;
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        hk.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return hk.c(this, consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        while (true) {
            int i7 = this.f19592e;
            if (i7 >= this.f19591d) {
                return;
            }
            longConsumer.accept(this.f19588a[this.f19590c + i7]);
            this.f19592e++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(LongConsumer longConsumer) {
        if (this.f19592e >= this.f19591d) {
            return false;
        }
        Objects.requireNonNull(longConsumer);
        long[] jArr = this.f19588a;
        int i7 = this.f19590c;
        int i8 = this.f19592e;
        this.f19592e = i8 + 1;
        longConsumer.accept(jArr[i7 + i8]);
        return true;
    }
}
