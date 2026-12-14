package com.google.android.libraries.navigation.internal.yj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f40435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f40436b = 0;

    public h(i iVar) {
        this.f40435a = iVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40436b < this.f40435a.size();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.f40436b;
        if (i7 >= this.f40435a.size()) {
            throw new NoSuchElementException();
        }
        i iVar = this.f40435a;
        Object obj = iVar.f40438b.f40440b[iVar.b() + i7];
        this.f40436b = i7 + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
