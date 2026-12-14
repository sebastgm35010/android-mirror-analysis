package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class kv implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f20093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ kw f20096d;

    private kv(kw kwVar, int i7, int i8, boolean z6) {
        this.f20096d = kwVar;
        this.f20094b = i7;
        this.f20095c = i8;
        this.f20093a = z6;
    }

    private final int a() {
        return this.f20093a ? this.f20095c : this.f20096d.f20098b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final hj trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16465;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return a() - this.f20094b;
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int iA = a();
        while (true) {
            int i7 = this.f20094b;
            if (i7 >= iA) {
                return;
            }
            consumer.accept(this.f20096d.f20097a[i7]);
            this.f20094b++;
        }
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        int i7 = this.f20094b;
        if (i7 >= a()) {
            return false;
        }
        Object[] objArr = this.f20096d.f20097a;
        this.f20094b = i7 + 1;
        consumer.accept(objArr[i7]);
        return true;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        int iA = a();
        int i7 = this.f20094b;
        int i8 = (iA - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f20095c = iA;
        int i9 = i8 + i7;
        this.f20094b = i9;
        this.f20093a = true;
        return new kv(this.f20096d, i7, i9, true);
    }

    public kv(kw kwVar) {
        this(kwVar, 0, kwVar.f20098b, false);
    }
}
