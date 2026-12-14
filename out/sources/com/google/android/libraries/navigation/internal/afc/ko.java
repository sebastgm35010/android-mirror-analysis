package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ko implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f20078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20079b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f20080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ kt f20081d;

    public ko(kt ktVar, int i7) {
        this.f20080c = i7;
        this.f20081d = ktVar;
        this.f20078a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void add(Object obj) {
        int i7 = this.f20078a;
        this.f20078a = i7 + 1;
        this.f20081d.add(i7, obj);
        this.f20079b = -1;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        while (true) {
            int i7 = this.f20078a;
            kt ktVar = this.f20081d;
            if (i7 >= ktVar.f20090b) {
                return;
            }
            Object[] objArr = ktVar.f20089a;
            this.f20078a = i7 + 1;
            this.f20079b = i7;
            consumer.accept(objArr[i7]);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f20078a < this.f20081d.f20090b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f20078a > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f20081d.f20089a;
        int i7 = this.f20078a;
        this.f20078a = i7 + 1;
        this.f20079b = i7;
        return objArr[i7];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20078a;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f20081d.f20089a;
        int i7 = this.f20078a - 1;
        this.f20078a = i7;
        this.f20079b = i7;
        return objArr[i7];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20078a - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i7 = this.f20079b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f20081d.remove(i7);
        int i8 = this.f20079b;
        int i9 = this.f20078a;
        if (i8 < i9) {
            this.f20078a = i9 - 1;
        }
        this.f20079b = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void set(Object obj) {
        int i7 = this.f20079b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f20081d.set(i7, obj);
    }
}
