package com.google.android.libraries.navigation.internal.yc;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class hh implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f39986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    hg f39987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    hg f39988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    hg f39989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f39990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ hj f39991f;

    public hh(hj hjVar, int i7) {
        this.f39991f = hjVar;
        this.f39990e = hjVar.f40002e;
        int i8 = hjVar.f40001d;
        com.google.android.libraries.navigation.internal.ya.ar.u(i7, i8);
        if (i7 >= i8 / 2) {
            this.f39989d = hjVar.f39999b;
            this.f39986a = i8;
            while (i7 < i8) {
                previous();
                i7++;
            }
        } else {
            this.f39987b = hjVar.f39998a;
            while (i7 > 0) {
                next();
                i7--;
            }
        }
        this.f39988c = null;
    }

    private final void c() {
        if (this.f39991f.f40002e != this.f39990e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final hg next() {
        c();
        hg hgVar = this.f39987b;
        if (hgVar == null) {
            throw new NoSuchElementException();
        }
        this.f39988c = hgVar;
        this.f39989d = hgVar;
        this.f39987b = hgVar.f39982c;
        this.f39986a++;
        return hgVar;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final hg previous() {
        c();
        hg hgVar = this.f39989d;
        if (hgVar == null) {
            throw new NoSuchElementException();
        }
        this.f39988c = hgVar;
        this.f39987b = hgVar;
        this.f39989d = hgVar.f39983d;
        this.f39986a--;
        return hgVar;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        c();
        return this.f39987b != null;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        c();
        return this.f39989d != null;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f39986a;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f39986a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        c();
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f39988c != null, "no calls to next() since the last call to remove()");
        hg hgVar = this.f39988c;
        if (hgVar != this.f39987b) {
            this.f39989d = hgVar.f39983d;
            this.f39986a--;
        } else {
            this.f39987b = hgVar.f39982c;
        }
        this.f39991f.f(hgVar);
        this.f39988c = null;
        this.f39990e = this.f39991f.f40002e;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
