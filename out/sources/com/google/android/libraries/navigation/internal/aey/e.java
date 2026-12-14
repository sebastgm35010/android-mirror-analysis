package com.google.android.libraries.navigation.internal.aey;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class e implements aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f18966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f18968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ f f18969d;

    private e(f fVar, int i7, int i8, boolean z6) {
        this.f18969d = fVar;
        this.f18967b = i7;
        this.f18968c = i8;
        this.f18966a = z6;
    }

    private final int c() {
        return this.f18966a ? this.f18968c : this.f18969d.f18971b;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.aa
    public final /* synthetic */ n a() {
        return z.d();
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: b */
    public final aa trySplit() {
        int iC = c();
        int i7 = this.f18967b;
        int i8 = (iC - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f18968c = iC;
        int i9 = i8 + i7;
        this.f18967b = i9;
        this.f18966a = true;
        return new e(this.f18969d, i7, i9, true);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16721;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return c() - this.f18967b;
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        z.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return a();
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return z.c(this, consumer);
    }

    public e(f fVar) {
        this(fVar, 0, fVar.f18971b, false);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        int iC = c();
        while (true) {
            int i7 = this.f18967b;
            if (i7 >= iC) {
                return;
            }
            doubleConsumer.accept(this.f18969d.f18970a[i7]);
            this.f18967b++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        int i7 = this.f18967b;
        if (i7 >= c()) {
            return false;
        }
        double[] dArr = this.f18969d.f18970a;
        this.f18967b = i7 + 1;
        doubleConsumer.accept(dArr[i7]);
        return true;
    }
}
