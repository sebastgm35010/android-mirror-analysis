package com.google.android.libraries.navigation.internal.afb;

import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class hm extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19587b;

    protected hm(int i7) {
        this.f19587b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.x, java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aO, reason: merged with bridge method [inline-methods] */
    public hl trySplit() {
        int iE = e();
        int i7 = this.f19587b;
        int iE2 = e();
        int i8 = this.f19587b;
        int i9 = ((iE2 - i8) / 2) + i7;
        if (i9 == i8 || i9 == iE) {
            return null;
        }
        if (i9 < i8 || i9 > iE) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.m(iE, i8, i9, "splitPoint ", " outside of range of current position ", " and range end "));
        }
        hl hlVarC = c(i8, i9);
        this.f19587b = i9;
        return hlVarC;
    }

    protected abstract long b(int i7);

    protected abstract hl c(int i7, int i8);

    @Override // java.util.Spliterator
    public int characteristics() {
        return 16720;
    }

    protected abstract int e();

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return ((long) e()) - ((long) this.f19587b);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Spliterator.OfPrimitive
    public void forEachRemaining(LongConsumer longConsumer) {
        int iE = e();
        while (true) {
            int i7 = this.f19587b;
            if (i7 >= iE) {
                return;
            }
            longConsumer.accept(b(i7));
            this.f19587b++;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Spliterator.OfPrimitive
    public boolean tryAdvance(LongConsumer longConsumer) {
        if (this.f19587b >= e()) {
            return false;
        }
        int i7 = this.f19587b;
        this.f19587b = i7 + 1;
        longConsumer.accept(b(i7));
        return true;
    }
}
