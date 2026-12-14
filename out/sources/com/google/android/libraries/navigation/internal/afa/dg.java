package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class dg implements fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f19183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ dh f19186d;

    private dg(dh dhVar, int i7, int i8, boolean z6) {
        this.f19186d = dhVar;
        this.f19184b = i7;
        this.f19185c = i8;
        this.f19183a = z6;
    }

    private final int a() {
        return this.f19183a ? this.f19185c : this.f19186d.f19188b;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aL */
    public final fg trySplit() {
        int iA = a();
        int i7 = this.f19184b;
        int i8 = (iA - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f19185c = iA;
        int i9 = i8 + i7;
        this.f19184b = i9;
        this.f19183a = true;
        return new dg(this.f19186d, i7, i9, true);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16721;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    public final /* synthetic */ void d() {
        ff.c();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return a() - this.f19184b;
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

    public dg(dh dhVar) {
        this(dhVar, 0, dhVar.f19188b, false);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        int iA = a();
        while (true) {
            int i7 = this.f19184b;
            if (i7 >= iA) {
                return;
            }
            intConsumer.accept(this.f19186d.f19187a[i7]);
            this.f19184b++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        int i7 = this.f19184b;
        if (i7 >= a()) {
            return false;
        }
        int[] iArr = this.f19186d.f19187a;
        this.f19184b = i7 + 1;
        intConsumer.accept(iArr[i7]);
        return true;
    }
}
