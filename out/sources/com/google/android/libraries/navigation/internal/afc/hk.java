package com.google.android.libraries.navigation.internal.afc;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class hk extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19939b;

    protected hk(int i7) {
        this.f19939b = i7;
    }

    protected abstract hj a(int i7, int i8);

    @Override // com.google.android.libraries.navigation.internal.afc.w, java.util.Spliterator
    /* JADX INFO: renamed from: b */
    public hj trySplit() {
        int iE = e();
        int i7 = this.f19939b;
        int iE2 = e();
        int i8 = this.f19939b;
        int i9 = ((iE2 - i8) / 2) + i7;
        if (i9 == i8 || i9 == iE) {
            return null;
        }
        if (i9 < i8 || i9 > iE) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.m(iE, i8, i9, "splitPoint ", " outside of range of current position ", " and range end "));
        }
        hj hjVarA = a(i8, i9);
        this.f19939b = i9;
        return hjVarA;
    }

    protected abstract Object c(int i7);

    @Override // java.util.Spliterator
    public int characteristics() {
        return 16464;
    }

    protected abstract int e();

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return ((long) e()) - ((long) this.f19939b);
    }

    @Override // java.util.Spliterator
    public void forEachRemaining(Consumer consumer) {
        int iE = e();
        while (true) {
            int i7 = this.f19939b;
            if (i7 >= iE) {
                return;
            }
            consumer.accept(c(i7));
            this.f19939b++;
        }
    }

    @Override // java.util.Spliterator
    public boolean tryAdvance(Consumer consumer) {
        if (this.f19939b >= e()) {
            return false;
        }
        int i7 = this.f19939b;
        this.f19939b = i7 + 1;
        consumer.accept(c(i7));
        return true;
    }
}
