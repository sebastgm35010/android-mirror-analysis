package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class fx implements hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f19544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fy f19547d;

    private fx(fy fyVar, int i7, int i8, boolean z6) {
        this.f19547d = fyVar;
        this.f19545b = i7;
        this.f19546c = i8;
        this.f19544a = z6;
    }

    private final int a() {
        return this.f19544a ? this.f19546c : this.f19547d.f19549b;
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aO */
    public final hl trySplit() {
        int iA = a();
        int i7 = this.f19545b;
        int i8 = (iA - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f19546c = iA;
        int i9 = i8 + i7;
        this.f19545b = i9;
        this.f19544a = true;
        return new fx(this.f19547d, i7, i9, true);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16721;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    public final /* synthetic */ gk d() {
        return hk.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return a() - this.f19545b;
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

    public fx(fy fyVar) {
        this(fyVar, 0, fyVar.f19549b, false);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(LongConsumer longConsumer) {
        int iA = a();
        while (true) {
            int i7 = this.f19545b;
            if (i7 >= iA) {
                return;
            }
            longConsumer.accept(this.f19547d.f19548a[i7]);
            this.f19545b++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(LongConsumer longConsumer) {
        int i7 = this.f19545b;
        if (i7 >= a()) {
            return false;
        }
        long[] jArr = this.f19547d.f19548a;
        this.f19545b = i7 + 1;
        longConsumer.accept(jArr[i7]);
        return true;
    }
}
