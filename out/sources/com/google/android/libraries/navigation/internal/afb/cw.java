package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cw implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19395a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19396b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cz f19397c;

    public cw(cz czVar) {
        this.f19397c = czVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19397c.f19403a.f19414c;
        while (true) {
            int i8 = this.f19396b;
            if (i8 >= i7) {
                return;
            }
            dg dgVar = this.f19397c.f19403a;
            long[] jArr = dgVar.f19412a;
            this.f19395a = i8;
            long j7 = jArr[i8];
            Object[] objArr = dgVar.f19413b;
            this.f19396b = i8 + 1;
            consumer.accept(new i(j7, objArr[i8]));
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19396b < this.f19397c.f19403a.f19414c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        dg dgVar = this.f19397c.f19403a;
        long[] jArr = dgVar.f19412a;
        int i7 = this.f19396b;
        this.f19395a = i7;
        long j7 = jArr[i7];
        Object[] objArr = dgVar.f19413b;
        this.f19396b = i7 + 1;
        return new i(j7, objArr[i7]);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f19395a == -1) {
            throw new IllegalStateException();
        }
        this.f19395a = -1;
        dg dgVar = this.f19397c.f19403a;
        int i7 = dgVar.f19414c;
        dgVar.f19414c = i7 - 1;
        int i8 = this.f19396b;
        int i9 = i8 - 1;
        this.f19396b = i9;
        int i10 = i7 - i8;
        long[] jArr = dgVar.f19412a;
        System.arraycopy(jArr, i8, jArr, i9, i10);
        Object[] objArr = this.f19397c.f19403a.f19413b;
        int i11 = this.f19396b;
        System.arraycopy(objArr, i11 + 1, objArr, i11, i10);
        dg dgVar2 = this.f19397c.f19403a;
        dgVar2.f19413b[dgVar2.f19414c] = null;
    }
}
