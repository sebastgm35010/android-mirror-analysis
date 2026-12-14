package com.google.android.libraries.navigation.internal.aex;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class am extends al implements ap {
    protected am(int i7) {
        super(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.b, com.google.android.libraries.navigation.internal.aex.ak, com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ Byte a() {
        return aj.a(this);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        g((Byte) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.s
    public byte d() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f18895b - 1;
        this.f18895b = i7;
        this.f18896c = i7;
        return j(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ Byte e() {
        return r.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final void f(byte b7) {
        int i7 = this.f18895b;
        this.f18895b = i7 + 1;
        l(i7, b7);
        this.f18896c = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ void g(Byte b7) {
        ao.c(this, b7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final void h(byte b7) {
        int i7 = this.f18896c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        n(i7, b7);
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f18895b > 0;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ void i(Byte b7) {
        ao.e(this, b7);
    }

    protected abstract void l(int i7, byte b7);

    protected abstract void n(int i7, byte b7);

    @Override // com.google.android.libraries.navigation.internal.aex.b, java.util.Iterator, java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18895b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return e();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18895b - 1;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        i((Byte) obj);
    }
}
