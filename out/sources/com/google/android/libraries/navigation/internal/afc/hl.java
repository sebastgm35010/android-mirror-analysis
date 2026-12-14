package com.google.android.libraries.navigation.internal.afc;

import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class hl implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f19940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f19941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f19943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19944e;

    public hl(Object[] objArr, int i7, int i8, int i9) {
        this.f19940a = objArr;
        this.f19942c = i7;
        this.f19943d = i8;
        this.f19941b = i9 | 16464;
    }

    @Override // java.util.Spliterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hj trySplit() {
        int i7 = this.f19943d;
        int i8 = this.f19944e;
        int i9 = (i7 - i8) >> 1;
        if (i9 <= 1) {
            return null;
        }
        int i10 = this.f19942c + i8;
        this.f19944e = i8 + i9;
        return new hl(this.f19940a, i10, i9, this.f19941b);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19941b;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f19943d - this.f19944e;
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        while (true) {
            int i7 = this.f19944e;
            if (i7 >= this.f19943d) {
                return;
            }
            consumer.accept(this.f19940a[this.f19942c + i7]);
            this.f19944e++;
        }
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        if (this.f19944e >= this.f19943d) {
            return false;
        }
        Objects.requireNonNull(consumer);
        Object[] objArr = this.f19940a;
        int i7 = this.f19942c;
        int i8 = this.f19944e;
        this.f19944e = i8 + 1;
        consumer.accept(objArr[i7 + i8]);
        return true;
    }
}
