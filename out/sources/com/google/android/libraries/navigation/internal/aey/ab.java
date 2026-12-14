package com.google.android.libraries.navigation.internal.aey;

import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ab extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f18961a;

    protected ab(int i7) {
        this.f18961a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.c, java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final aa trySplit() {
        int iD = d();
        int i7 = this.f18961a;
        int iD2 = ((d() - i7) / 2) + i7;
        if (iD2 == i7 || iD2 == iD) {
            return null;
        }
        if (iD2 < i7 || iD2 > iD) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.m(iD, i7, iD2, "splitPoint ", " outside of range of current position ", " and range end "));
        }
        aa aaVarE = e(i7, iD2);
        this.f18961a = iD2;
        return aaVarE;
    }

    protected abstract double c(int i7);

    @Override // java.util.Spliterator
    public int characteristics() {
        return 16720;
    }

    protected abstract int d();

    protected abstract aa e(int i7, int i8);

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return ((long) d()) - ((long) this.f18961a);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public void forEachRemaining(DoubleConsumer doubleConsumer) {
        int iD = d();
        while (true) {
            int i7 = this.f18961a;
            if (i7 >= iD) {
                return;
            }
            doubleConsumer.accept(c(i7));
            this.f18961a++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        int i7 = this.f18961a;
        if (i7 >= d()) {
            return false;
        }
        this.f18961a = i7 + 1;
        doubleConsumer.accept(c(i7));
        return true;
    }
}
