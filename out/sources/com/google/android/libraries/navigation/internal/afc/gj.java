package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gj extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f19893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19894c;

    protected gj(int i7) {
        this.f19893b = i7;
    }

    protected abstract int a();

    protected abstract Object b(int i7);

    protected abstract void d(int i7);

    @Override // java.util.Iterator
    public void forEachRemaining(Consumer consumer) {
        while (true) {
            int i7 = this.f19893b;
            if (i7 >= a()) {
                return;
            }
            this.f19893b = i7 + 1;
            this.f19894c = i7;
            consumer.accept(b(i7));
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19893b < a();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19893b;
        this.f19893b = i7 + 1;
        this.f19894c = i7;
        return b(i7);
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19894c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        d(i7);
        int i8 = this.f19894c;
        int i9 = this.f19893b;
        if (i8 < i9) {
            this.f19893b = i9 - 1;
        }
        this.f19894c = -1;
    }
}
