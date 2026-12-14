package com.google.android.libraries.navigation.internal.yc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f40029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40030b = 2;

    protected i() {
    }

    protected abstract Object a();

    protected final void b() {
        this.f40030b = 3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f40030b != 4);
        int i7 = this.f40030b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        if (i8 == 0) {
            return true;
        }
        if (i8 != 2) {
            this.f40030b = 4;
            this.f40029a = a();
            if (this.f40030b != 3) {
                this.f40030b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f40030b = 2;
        Object obj = this.f40029a;
        this.f40029a = null;
        return obj;
    }
}
