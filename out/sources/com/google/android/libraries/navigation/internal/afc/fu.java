package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fu implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19868b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f19869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fz f19870d;

    public fu(fz fzVar, int i7) {
        this.f19869c = i7;
        this.f19870d = fzVar;
        this.f19867a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void add(Object obj) {
        int i7 = this.f19867a;
        this.f19867a = i7 + 1;
        this.f19870d.add(i7, obj);
        this.f19868b = -1;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        while (true) {
            int i7 = this.f19867a;
            fz fzVar = this.f19870d;
            if (i7 >= fzVar.f19879b) {
                return;
            }
            Object[] objArr = fzVar.f19878a;
            this.f19867a = i7 + 1;
            this.f19868b = i7;
            consumer.accept(objArr[i7]);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19867a < this.f19870d.f19879b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19867a > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f19870d.f19878a;
        int i7 = this.f19867a;
        this.f19867a = i7 + 1;
        this.f19868b = i7;
        return objArr[i7];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19867a;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f19870d.f19878a;
        int i7 = this.f19867a - 1;
        this.f19867a = i7;
        this.f19868b = i7;
        return objArr[i7];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19867a - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i7 = this.f19868b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f19870d.remove(i7);
        int i8 = this.f19868b;
        int i9 = this.f19867a;
        if (i8 < i9) {
            this.f19867a = i9 - 1;
        }
        this.f19868b = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void set(Object obj) {
        int i7 = this.f19868b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f19870d.set(i7, obj);
    }
}
