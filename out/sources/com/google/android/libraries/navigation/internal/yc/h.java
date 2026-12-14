package com.google.android.libraries.navigation.internal.yc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class h extends nk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39967b;

    protected h(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.u(i8, i7);
        this.f39966a = i7;
        this.f39967b = i8;
    }

    protected abstract Object a(int i7);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f39967b < this.f39966a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f39967b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f39967b;
        this.f39967b = i7 + 1;
        return a(i7);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f39967b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f39967b - 1;
        this.f39967b = i7;
        return a(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f39967b - 1;
    }
}
