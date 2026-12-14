package com.google.android.libraries.navigation.internal.yc;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class bz implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f39775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f39777c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ca f39778d;

    public bz(ca caVar) {
        this.f39778d = caVar;
        this.f39775a = caVar.f39782b;
        this.f39776b = caVar.a();
    }

    private final void a() {
        if (this.f39778d.f39782b != this.f39775a) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39776b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f39776b;
        this.f39777c = i7;
        Object objC = this.f39778d.c(i7);
        this.f39776b = this.f39778d.b(this.f39776b);
        return objC;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        bo.c(this.f39777c >= 0);
        this.f39775a += 32;
        int i7 = this.f39777c;
        ca caVar = this.f39778d;
        caVar.remove(caVar.c(i7));
        this.f39776b--;
        this.f39777c = -1;
    }
}
