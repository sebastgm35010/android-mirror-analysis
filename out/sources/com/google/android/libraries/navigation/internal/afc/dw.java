package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dw implements gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19776a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19777b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final j f19778c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ dy f19779d;

    public dw(dy dyVar) {
        this.f19779d = dyVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19779d.f19781a.f19792c;
        while (true) {
            int i8 = this.f19776a;
            if (i8 >= i7) {
                return;
            }
            j jVar = this.f19778c;
            ef efVar = this.f19779d.f19781a;
            Object[] objArr = efVar.f19790a;
            this.f19777b = i8;
            jVar.f19999a = objArr[i8];
            Object[] objArr2 = efVar.f19791b;
            this.f19776a = i8 + 1;
            jVar.f20000b = objArr2[i8];
            consumer.accept(jVar);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19776a < this.f19779d.f19781a.f19792c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        j jVar = this.f19778c;
        ef efVar = this.f19779d.f19781a;
        Object[] objArr = efVar.f19790a;
        int i7 = this.f19776a;
        this.f19777b = i7;
        jVar.f19999a = objArr[i7];
        Object[] objArr2 = efVar.f19791b;
        this.f19776a = i7 + 1;
        jVar.f20000b = objArr2[i7];
        return jVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f19777b == -1) {
            throw new IllegalStateException();
        }
        this.f19777b = -1;
        ef efVar = this.f19779d.f19781a;
        int i7 = efVar.f19792c;
        efVar.f19792c = i7 - 1;
        int i8 = this.f19776a;
        int i9 = i8 - 1;
        this.f19776a = i9;
        int i10 = i7 - i8;
        Object[] objArr = efVar.f19790a;
        System.arraycopy(objArr, i8, objArr, i9, i10);
        Object[] objArr2 = this.f19779d.f19781a.f19791b;
        int i11 = this.f19776a;
        System.arraycopy(objArr2, i11 + 1, objArr2, i11, i10);
        ef efVar2 = this.f19779d.f19781a;
        Object[] objArr3 = efVar2.f19790a;
        int i12 = efVar2.f19792c;
        objArr3[i12] = null;
        efVar2.f19791b[i12] = null;
    }
}
