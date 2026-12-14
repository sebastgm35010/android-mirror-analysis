package com.google.android.libraries.navigation.internal.yc;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class ah implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f39726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f39727c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f39728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ ai f39729e;

    public ah(ai aiVar) {
        this.f39729e = aiVar;
        this.f39726b = aiVar.f39730a.a();
        this.f39728d = aiVar.f39730a.f40130d;
    }

    private final void b() {
        if (this.f39729e.f39730a.f40130d != this.f39728d) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object a(int i7);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        b();
        return this.f39726b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a(this.f39726b);
        int i7 = this.f39726b;
        this.f39727c = i7;
        this.f39726b = this.f39729e.f39730a.f(i7);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        bo.c(this.f39727c != -1);
        ai aiVar = this.f39729e;
        aiVar.f39731b -= (long) aiVar.f39730a.i(this.f39727c);
        this.f39726b = this.f39729e.f39730a.g(this.f39726b, this.f39727c);
        this.f39727c = -1;
        this.f39728d = this.f39729e.f39730a.f40130d;
    }
}
