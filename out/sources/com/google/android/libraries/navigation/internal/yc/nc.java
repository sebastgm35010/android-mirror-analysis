package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
abstract class nc implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterator f40208b;

    public nc(Iterator it) {
        com.google.android.libraries.navigation.internal.ya.ar.q(it);
        this.f40208b = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40208b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f40208b.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f40208b.remove();
    }
}
