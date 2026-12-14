package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class q implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map.Entry f40224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f40225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ r f40226c;

    public q(r rVar, Iterator it) {
        this.f40225b = it;
        this.f40226c = rVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40225b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f40225b.next();
        this.f40224a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f40224a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f40224a.getValue();
        this.f40225b.remove();
        this.f40226c.f40227a.f39723b -= collection.size();
        collection.clear();
        this.f40224a = null;
    }
}
