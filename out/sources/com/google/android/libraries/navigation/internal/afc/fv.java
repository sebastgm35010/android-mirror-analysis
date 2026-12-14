package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fv implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f19871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fz f19874d;

    private fv(fz fzVar, int i7, int i8, boolean z6) {
        this.f19874d = fzVar;
        this.f19872b = i7;
        this.f19873c = i8;
        this.f19871a = z6;
    }

    private final int a() {
        return this.f19871a ? this.f19873c : this.f19874d.f19879b;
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
        return a() - this.f19872b;
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int iA = a();
        while (true) {
            int i7 = this.f19872b;
            if (i7 >= iA) {
                return;
            }
            consumer.accept(this.f19874d.f19878a[i7]);
            this.f19872b++;
        }
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        int i7 = this.f19872b;
        if (i7 >= a()) {
            return false;
        }
        Object[] objArr = this.f19874d.f19878a;
        this.f19872b = i7 + 1;
        consumer.accept(objArr[i7]);
        return true;
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        int iA = a();
        int i7 = this.f19872b;
        int i8 = (iA - i7) >> 1;
        if (i8 <= 1) {
            return null;
        }
        this.f19873c = iA;
        int i9 = i8 + i7;
        this.f19872b = i9;
        this.f19871a = true;
        return new fv(this.f19874d, i7, i9, true);
    }

    public fv(fz fzVar) {
        this(fzVar, 0, fzVar.f19879b, false);
    }
}
