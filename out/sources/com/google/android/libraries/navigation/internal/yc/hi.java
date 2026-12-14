package com.google.android.libraries.navigation.internal.yc;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class hi implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f39992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    hg f39994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    hg f39995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    hg f39996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ hj f39997f;

    public hi(hj hjVar, Object obj) {
        this.f39997f = hjVar;
        this.f39992a = obj;
        hf hfVar = (hf) hjVar.f40000c.get(obj);
        this.f39994c = hfVar == null ? null : hfVar.f39977a;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f39996e = this.f39997f.a(this.f39992a, obj, this.f39994c);
        this.f39993b++;
        this.f39995d = null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f39994c != null;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f39996e != null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        hg hgVar = this.f39994c;
        if (hgVar == null) {
            throw new NoSuchElementException();
        }
        this.f39995d = hgVar;
        this.f39996e = hgVar;
        this.f39994c = hgVar.f39984e;
        this.f39993b++;
        return hgVar.f39981b;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f39993b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        hg hgVar = this.f39996e;
        if (hgVar == null) {
            throw new NoSuchElementException();
        }
        this.f39995d = hgVar;
        this.f39994c = hgVar;
        this.f39996e = hgVar.f39985f;
        this.f39993b--;
        return hgVar.f39981b;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f39993b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f39995d != null, "no calls to next() since the last call to remove()");
        hg hgVar = this.f39995d;
        if (hgVar != this.f39994c) {
            this.f39996e = hgVar.f39985f;
            this.f39993b--;
        } else {
            this.f39994c = hgVar.f39984e;
        }
        this.f39997f.f(hgVar);
        this.f39995d = null;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f39995d != null);
        this.f39995d.f39981b = obj;
    }

    public hi(hj hjVar, Object obj, int i7) {
        this.f39997f = hjVar;
        hf hfVar = (hf) hjVar.f40000c.get(obj);
        int i8 = hfVar == null ? 0 : hfVar.f39979c;
        com.google.android.libraries.navigation.internal.ya.ar.u(i7, i8);
        if (i7 >= i8 / 2) {
            this.f39996e = hfVar == null ? null : hfVar.f39978b;
            this.f39993b = i8;
            while (i7 < i8) {
                previous();
                i7++;
            }
        } else {
            this.f39994c = hfVar == null ? null : hfVar.f39977a;
            while (i7 > 0) {
                next();
                i7--;
            }
        }
        this.f39992a = obj;
        this.f39995d = null;
    }
}
