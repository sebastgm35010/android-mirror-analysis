package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class gm implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f19895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f19896b;

    public gm(Object obj) {
        this.f19895a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        gv.a();
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        if (this.f19896b == 0) {
            consumer.accept(this.f19895a);
            this.f19896b = (byte) 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19896b == 0;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19896b == 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19896b = (byte) 1;
        return this.f19895a;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19896b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f19896b = (byte) 0;
        return this.f19895a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19896b - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ void remove() {
        gv.b();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        gv.c();
    }
}
