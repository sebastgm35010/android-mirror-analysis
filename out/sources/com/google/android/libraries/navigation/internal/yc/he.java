package com.google.android.libraries.navigation.internal.yc;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class he implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set f39972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    hg f39973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    hg f39974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f39975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ hj f39976e;

    public he(hj hjVar) {
        this.f39976e = hjVar;
        this.f39972a = ml.f(hjVar.x().size());
        this.f39973b = hjVar.f39998a;
        this.f39975d = hjVar.f40002e;
    }

    private final void a() {
        if (this.f39976e.f40002e != this.f39975d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f39973b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        hg hgVar;
        a();
        hg hgVar2 = this.f39973b;
        if (hgVar2 == null) {
            throw new NoSuchElementException();
        }
        this.f39974c = hgVar2;
        this.f39972a.add(hgVar2.f39980a);
        do {
            hgVar = this.f39973b.f39982c;
            this.f39973b = hgVar;
            if (hgVar == null) {
                break;
            }
        } while (!this.f39972a.add(hgVar.f39980a));
        return this.f39974c.f39980a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f39974c != null, "no calls to next() since the last call to remove()");
        this.f39976e.e(this.f39974c.f39980a);
        this.f39974c = null;
        this.f39975d = this.f39976e.f40002e;
    }
}
