package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class ga implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19882a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ gc f19883b;

    public ga(gc gcVar) {
        this.f19883b = gcVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19882a < this.f19883b.f19889b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f19883b.f19888a;
        int i7 = this.f19882a;
        this.f19882a = i7 + 1;
        return objArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        gc gcVar = this.f19883b;
        int i7 = gcVar.f19889b;
        gcVar.f19889b = i7 - 1;
        int i8 = this.f19882a;
        int i9 = i8 - 1;
        this.f19882a = i9;
        Object[] objArr = gcVar.f19888a;
        System.arraycopy(objArr, i8, objArr, i9, i7 - i8);
        gc gcVar2 = this.f19883b;
        gcVar2.f19888a[gcVar2.f19889b] = null;
    }
}
