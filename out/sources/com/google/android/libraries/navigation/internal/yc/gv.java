package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class gv implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f39959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f39961c;

    public gv(Iterator it) {
        com.google.android.libraries.navigation.internal.ya.ar.q(it);
        this.f39959a = it;
    }

    public final Object a() {
        if (!this.f39960b) {
            this.f39961c = this.f39959a.next();
            this.f39960b = true;
        }
        return this.f39961c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39960b || this.f39959a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f39960b) {
            return this.f39959a.next();
        }
        Object obj = this.f39961c;
        this.f39960b = false;
        this.f39961c = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.android.libraries.navigation.internal.ya.ar.l(!this.f39960b, "Can't remove after you've peeked at next");
        this.f39959a.remove();
    }
}
