package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class hc implements hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f19572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f19574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ hd f19576f;

    public hc(hd hdVar) {
        this.f19576f = hdVar;
        this.f19571a = 0;
        this.f19572b = hdVar.f19580d;
        this.f19573c = 0;
        this.f19574d = hdVar.f19579c;
        this.f19575e = false;
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final hc trySplit() {
        int i7;
        int i8 = this.f19572b;
        int i9 = this.f19571a;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        hc hcVar = new hc(this.f19576f, i9, i10, this.f19574d);
        this.f19571a = i10;
        this.f19574d = false;
        this.f19575e = true;
        return hcVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    /* JADX INFO: renamed from: aO */
    public final /* bridge */ /* synthetic */ hl trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19575e ? 257 : 321;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    public final /* synthetic */ gk d() {
        return hk.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        if (!this.f19575e) {
            return this.f19576f.f19583g - this.f19573c;
        }
        hd hdVar = this.f19576f;
        return Math.min(hdVar.f19583g - this.f19573c, ((long) ((((double) hdVar.m()) / ((double) this.f19576f.f19580d)) * ((double) (this.f19572b - this.f19571a)))) + (this.f19574d ? 1L : 0L));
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

    public hc(hd hdVar, int i7, int i8, boolean z6) {
        this.f19576f = hdVar;
        this.f19573c = 0;
        this.f19571a = i7;
        this.f19572b = i8;
        this.f19574d = z6;
        this.f19575e = true;
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(LongConsumer longConsumer) {
        hd hdVar = this.f19576f;
        long[] jArr = hdVar.f19577a;
        if (this.f19574d) {
            this.f19574d = false;
            longConsumer.accept(jArr[hdVar.f19580d]);
            this.f19573c++;
        }
        while (true) {
            int i7 = this.f19571a;
            if (i7 >= this.f19572b) {
                return;
            }
            long j7 = jArr[i7];
            if (j7 != 0) {
                longConsumer.accept(j7);
                this.f19573c++;
            }
            this.f19571a++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(LongConsumer longConsumer) {
        if (this.f19574d) {
            this.f19574d = false;
            this.f19573c++;
            hd hdVar = this.f19576f;
            longConsumer.accept(hdVar.f19577a[hdVar.f19580d]);
            return true;
        }
        long[] jArr = this.f19576f.f19577a;
        while (true) {
            int i7 = this.f19571a;
            if (i7 >= this.f19572b) {
                return false;
            }
            int i8 = i7 + 1;
            long j7 = jArr[i7];
            if (j7 != 0) {
                this.f19573c++;
                this.f19571a = i8;
                longConsumer.accept(j7);
                return true;
            }
            this.f19571a = i8;
        }
    }
}
