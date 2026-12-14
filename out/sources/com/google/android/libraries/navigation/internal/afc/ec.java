package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ec implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19786a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ee f19787b;

    public ec(ee eeVar) {
        this.f19787b = eeVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19787b.f19789a.f19792c;
        while (true) {
            int i8 = this.f19786a;
            if (i8 >= i7) {
                return;
            }
            Object[] objArr = this.f19787b.f19789a.f19791b;
            this.f19786a = i8 + 1;
            consumer.accept(objArr[i8]);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19786a < this.f19787b.f19789a.f19792c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f19787b.f19789a.f19791b;
        int i7 = this.f19786a;
        this.f19786a = i7 + 1;
        return objArr[i7];
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f19786a;
        if (i7 == 0) {
            throw new IllegalStateException();
        }
        ef efVar = this.f19787b.f19789a;
        int i8 = efVar.f19792c - i7;
        Object[] objArr = efVar.f19790a;
        System.arraycopy(objArr, i7, objArr, i7 - 1, i8);
        Object[] objArr2 = this.f19787b.f19789a.f19791b;
        int i9 = this.f19786a;
        System.arraycopy(objArr2, i9, objArr2, i9 - 1, i8);
        ef efVar2 = this.f19787b.f19789a;
        int i10 = efVar2.f19792c - 1;
        efVar2.f19792c = i10;
        this.f19786a--;
        efVar2.f19790a[i10] = null;
        efVar2.f19791b[i10] = null;
    }
}
