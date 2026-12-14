package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gt extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19562c;

    protected gt(int i7) {
        this.f19561b = i7;
    }

    protected abstract int g();

    protected abstract long h(int i7);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19561b < g();
    }

    protected abstract void j(int i7);

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public long nextLong() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19561b;
        this.f19561b = i7 + 1;
        this.f19562c = i7;
        return h(i7);
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19562c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        j(i7);
        int i8 = this.f19562c;
        int i9 = this.f19561b;
        if (i8 < i9) {
            this.f19561b = i9 - 1;
        }
        this.f19562c = -1;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.PrimitiveIterator
    public void forEachRemaining(LongConsumer longConsumer) {
        while (true) {
            int i7 = this.f19561b;
            if (i7 >= g()) {
                return;
            }
            this.f19561b = i7 + 1;
            this.f19562c = i7;
            longConsumer.accept(h(i7));
        }
    }
}
