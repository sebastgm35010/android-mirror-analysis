package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class dv implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19773a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19774b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ dy f19775c;

    public dv(dy dyVar) {
        this.f19775c = dyVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19775c.f19781a.f19792c;
        while (true) {
            int i8 = this.f19774b;
            if (i8 >= i7) {
                return;
            }
            ef efVar = this.f19775c.f19781a;
            Object[] objArr = efVar.f19790a;
            this.f19773a = i8;
            Object obj = objArr[i8];
            Object[] objArr2 = efVar.f19791b;
            this.f19774b = i8 + 1;
            consumer.accept(new j(obj, objArr2[i8]));
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19774b < this.f19775c.f19781a.f19792c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ef efVar = this.f19775c.f19781a;
        Object[] objArr = efVar.f19790a;
        int i7 = this.f19774b;
        this.f19773a = i7;
        Object obj = objArr[i7];
        Object[] objArr2 = efVar.f19791b;
        this.f19774b = i7 + 1;
        return new j(obj, objArr2[i7]);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f19773a == -1) {
            throw new IllegalStateException();
        }
        this.f19773a = -1;
        ef efVar = this.f19775c.f19781a;
        int i7 = efVar.f19792c;
        efVar.f19792c = i7 - 1;
        int i8 = this.f19774b;
        int i9 = i8 - 1;
        this.f19774b = i9;
        int i10 = i7 - i8;
        Object[] objArr = efVar.f19790a;
        System.arraycopy(objArr, i8, objArr, i9, i10);
        Object[] objArr2 = this.f19775c.f19781a.f19791b;
        int i11 = this.f19774b;
        System.arraycopy(objArr2, i11 + 1, objArr2, i11, i10);
        ef efVar2 = this.f19775c.f19781a;
        Object[] objArr3 = efVar2.f19790a;
        int i12 = efVar2.f19792c;
        objArr3[i12] = null;
        efVar2.f19791b[i12] = null;
    }
}
