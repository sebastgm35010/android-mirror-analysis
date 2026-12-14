package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class gm implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f39943a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f39944b;

    public gm(Iterator it) {
        this.f39944b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39944b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next = this.f39944b.next();
        this.f39943a = false;
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        bo.c(!this.f39943a);
        this.f39944b.remove();
    }
}
