package com.google.android.libraries.navigation.internal.yc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class as extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f39742a;

    protected as(Object obj) {
        this.f39742a = obj;
    }

    protected abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f39742a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f39742a;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f39742a = a(obj);
        return obj;
    }
}
