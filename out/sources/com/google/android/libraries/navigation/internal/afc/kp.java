package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class kp implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f20082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ kt f20085d;

    private kp(kt ktVar, int i7, int i8, boolean z6) {
        this.f20085d = ktVar;
        this.f20083b = i7;
        this.f20084c = i8;
        this.f20082a = z6;
    }

    private final int a() {
        return this.f20082a ? this.f20084c : this.f20085d.f20090b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final hj trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return a() - this.f20083b;
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int iA = a();
        while (true) {
            int i7 = this.f20083b;
            if (i7 >= iA) {
                return;
            }
            consumer.accept(this.f20085d.f20089a[i7]);
            this.f20083b++;
        }
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        int i7 = this.f20083b;
        if (i7 >= a()) {
            return false;
        }
        Object[] objArr = this.f20085d.f20089a;
        this.f20083b = i7 + 1;
        consumer.accept(objArr[i7]);
        return true;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        int iA = a();
        int i7 = this.f20083b;
        int i8 = (iA - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f20084c = iA;
        int i9 = i8 + i7;
        this.f20083b = i9;
        this.f20082a = true;
        return new kp(this.f20085d, i7, i9, true);
    }

    public kp(kt ktVar) {
        this(ktVar, 0, ktVar.f20090b, false);
    }
}
