package com.google.android.libraries.navigation.internal.ya;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class b implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39457a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f39458b;

    protected b() {
    }

    protected abstract Object a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        ar.k(this.f39457a != 4);
        int i7 = this.f39457a;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        if (i8 == 0) {
            return true;
        }
        if (i8 != 2) {
            this.f39457a = 4;
            this.f39458b = a();
            if (this.f39457a != 3) {
                this.f39457a = 1;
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
        this.f39457a = 2;
        Object obj = this.f39458b;
        this.f39458b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
