package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class da implements fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f19172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ de f19175d;

    private da(de deVar, int i7, int i8, boolean z6) {
        this.f19175d = deVar;
        this.f19173b = i7;
        this.f19174c = i8;
        this.f19172a = z6;
    }

    private final int a() {
        return this.f19172a ? this.f19174c : this.f19175d.f19180b;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aL */
    public final fg trySplit() {
        int iA = a();
        int i7 = this.f19173b;
        int i8 = (iA - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f19174c = iA;
        int i9 = i8 + i7;
        this.f19173b = i9;
        this.f19172a = true;
        return new da(this.f19175d, i7, i9, true);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    public final /* synthetic */ void d() {
        ff.c();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return a() - this.f19173b;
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

    public da(de deVar) {
        this(deVar, 0, deVar.f19180b, false);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        int iA = a();
        while (true) {
            int i7 = this.f19173b;
            if (i7 >= iA) {
                return;
            }
            intConsumer.accept(this.f19175d.f19179a[i7]);
            this.f19173b++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        int i7 = this.f19173b;
        if (i7 >= a()) {
            return false;
        }
        int[] iArr = this.f19175d.f19179a;
        this.f19173b = i7 + 1;
        intConsumer.accept(iArr[i7]);
        return true;
    }
}
