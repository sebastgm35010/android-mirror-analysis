package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class ku implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f20091a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kw f20092b;

    public ku(kw kwVar) {
        this.f20092b = kwVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20091a < this.f20092b.f20098b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f20092b.f20097a;
        int i7 = this.f20091a;
        this.f20091a = i7 + 1;
        return objArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        kw kwVar = this.f20092b;
        int i7 = kwVar.f20098b;
        kwVar.f20098b = i7 - 1;
        int i8 = this.f20091a;
        int i9 = i8 - 1;
        this.f20091a = i9;
        Object[] objArr = kwVar.f20097a;
        System.arraycopy(objArr, i8, objArr, i9, i7 - i8);
        kw kwVar2 = this.f20092b;
        kwVar2.f20097a[kwVar2.f20098b] = null;
    }
}
