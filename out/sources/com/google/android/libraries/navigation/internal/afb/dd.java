package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dd implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19408a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ df f19409b;

    public dd(df dfVar) {
        this.f19409b = dfVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19409b.f19411a.f19414c;
        while (true) {
            int i8 = this.f19408a;
            if (i8 >= i7) {
                return;
            }
            Object[] objArr = this.f19409b.f19411a.f19413b;
            this.f19408a = i8 + 1;
            consumer.accept(objArr[i8]);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19408a < this.f19409b.f19411a.f19414c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f19409b.f19411a.f19413b;
        int i7 = this.f19408a;
        this.f19408a = i7 + 1;
        return objArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19408a;
        if (i7 == 0) {
            throw new IllegalStateException();
        }
        dg dgVar = this.f19409b.f19411a;
        int i8 = dgVar.f19414c - i7;
        long[] jArr = dgVar.f19412a;
        System.arraycopy(jArr, i7, jArr, i7 - 1, i8);
        Object[] objArr = this.f19409b.f19411a.f19413b;
        int i9 = this.f19408a;
        System.arraycopy(objArr, i9, objArr, i9 - 1, i8);
        dg dgVar2 = this.f19409b.f19411a;
        int i10 = dgVar2.f19414c - 1;
        dgVar2.f19414c = i10;
        this.f19408a--;
        dgVar2.f19413b[i10] = null;
    }
}
