package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gk extends gj implements gw {
    protected gk(int i7) {
        super(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void add(Object obj) {
        int i7 = this.f19893b;
        this.f19893b = i7 + 1;
        c(i7, obj);
        this.f19894c = -1;
    }

    protected abstract void c(int i7, Object obj);

    protected abstract void e(int i7, Object obj);

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19893b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19893b;
    }

    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19893b - 1;
        this.f19893b = i7;
        this.f19894c = i7;
        return b(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19893b - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void set(Object obj) {
        int i7 = this.f19894c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        e(i7, obj);
    }
}
