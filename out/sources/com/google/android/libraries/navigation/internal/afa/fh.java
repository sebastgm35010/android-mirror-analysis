package com.google.android.libraries.navigation.internal.afa;

import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fh extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19262b;

    protected fh(int i7) {
        this.f19262b = i7;
    }

    protected abstract int a(int i7);

    @Override // com.google.android.libraries.navigation.internal.afa.r, java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aL, reason: merged with bridge method [inline-methods] */
    public fg trySplit() {
        int iE = e();
        int i7 = this.f19262b;
        int iE2 = e();
        int i8 = this.f19262b;
        int i9 = ((iE2 - i8) / 2) + i7;
        if (i9 == i8 || i9 == iE) {
            return null;
        }
        if (i9 < i8 || i9 > iE) {
            throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.m(iE, i8, i9, "splitPoint ", " outside of range of current position ", " and range end "));
        }
        fg fgVarC = c(i8, i9);
        this.f19262b = i9;
        return fgVarC;
    }

    protected abstract fg c(int i7, int i8);

    @Override // java.util.Spliterator
    public int characteristics() {
        return 16720;
    }

    protected abstract int e();

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return ((long) e()) - ((long) this.f19262b);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Spliterator.OfPrimitive
    public void forEachRemaining(IntConsumer intConsumer) {
        int iE = e();
        while (true) {
            int i7 = this.f19262b;
            if (i7 >= iE) {
                return;
            }
            intConsumer.accept(a(i7));
            this.f19262b++;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Spliterator.OfPrimitive
    public boolean tryAdvance(IntConsumer intConsumer) {
        if (this.f19262b >= e()) {
            return false;
        }
        int i7 = this.f19262b;
        this.f19262b = i7 + 1;
        intConsumer.accept(a(i7));
        return true;
    }
}
