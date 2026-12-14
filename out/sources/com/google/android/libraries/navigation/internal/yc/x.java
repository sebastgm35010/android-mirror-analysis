package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class x implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f40233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Collection f40234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y f40235c;

    public x(y yVar, Iterator it) {
        this.f40235c = yVar;
        this.f40234b = yVar.f40237b;
        this.f40233a = it;
    }

    final void a() {
        this.f40235c.b();
        if (this.f40235c.f40237b != this.f40234b) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f40233a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.f40233a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f40233a.remove();
        y yVar = this.f40235c;
        yVar.f40240e.f39723b--;
        yVar.c();
    }

    public x(y yVar) {
        this.f40235c = yVar;
        Collection collection = yVar.f40237b;
        this.f40234b = collection;
        this.f40233a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
