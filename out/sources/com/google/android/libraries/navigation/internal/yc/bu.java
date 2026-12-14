package com.google.android.libraries.navigation.internal.yc;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class bu implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f39757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f39758d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ by f39759e;

    public bu(by byVar) {
        this.f39759e = byVar;
        this.f39756b = byVar.f39769e;
        this.f39757c = byVar.c();
    }

    private final void b() {
        if (this.f39759e.f39769e != this.f39756b) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object a(int i7);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39757c >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f39757c;
        this.f39758d = i7;
        Object objA = a(i7);
        this.f39757c = this.f39759e.d(this.f39757c);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        bo.c(this.f39758d >= 0);
        this.f39756b += 32;
        int i7 = this.f39758d;
        by byVar = this.f39759e;
        byVar.remove(byVar.g(i7));
        this.f39757c = this.f39759e.a(this.f39757c, this.f39758d);
        this.f39758d = -1;
    }
}
