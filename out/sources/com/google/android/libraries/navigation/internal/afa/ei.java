package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ei extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19218c;

    protected ei(int i7) {
        this.f19217b = i7;
    }

    protected abstract int g(int i7);

    protected abstract int h();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19217b < h();
    }

    protected abstract void j(int i7);

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public int nextInt() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19217b;
        this.f19217b = i7 + 1;
        this.f19218c = i7;
        return g(i7);
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19218c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        j(i7);
        int i8 = this.f19218c;
        int i9 = this.f19217b;
        if (i8 < i9) {
            this.f19217b = i9 - 1;
        }
        this.f19218c = -1;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.PrimitiveIterator
    public void forEachRemaining(IntConsumer intConsumer) {
        while (true) {
            int i7 = this.f19217b;
            if (i7 >= h()) {
                return;
            }
            this.f19217b = i7 + 1;
            this.f19218c = i7;
            intConsumer.accept(g(i7));
        }
    }
}
