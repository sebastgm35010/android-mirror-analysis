package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cx implements com.google.android.libraries.navigation.internal.afc.gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19398a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19399b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final i f19400c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ cz f19401d;

    public cx(cz czVar) {
        this.f19401d = czVar;
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        int i7 = this.f19401d.f19403a.f19414c;
        while (true) {
            int i8 = this.f19398a;
            if (i8 >= i7) {
                return;
            }
            i iVar = this.f19400c;
            dg dgVar = this.f19401d.f19403a;
            long[] jArr = dgVar.f19412a;
            this.f19399b = i8;
            iVar.f19602a = jArr[i8];
            Object[] objArr = dgVar.f19413b;
            this.f19398a = i8 + 1;
            iVar.f19603b = objArr[i8];
            consumer.accept(iVar);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19398a < this.f19401d.f19403a.f19414c;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        i iVar = this.f19400c;
        dg dgVar = this.f19401d.f19403a;
        long[] jArr = dgVar.f19412a;
        int i7 = this.f19398a;
        this.f19399b = i7;
        iVar.f19602a = jArr[i7];
        Object[] objArr = dgVar.f19413b;
        this.f19398a = i7 + 1;
        iVar.f19603b = objArr[i7];
        return iVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f19399b == -1) {
            throw new IllegalStateException();
        }
        this.f19399b = -1;
        dg dgVar = this.f19401d.f19403a;
        int i7 = dgVar.f19414c;
        dgVar.f19414c = i7 - 1;
        int i8 = this.f19398a;
        int i9 = i8 - 1;
        this.f19398a = i9;
        int i10 = i7 - i8;
        long[] jArr = dgVar.f19412a;
        System.arraycopy(jArr, i8, jArr, i9, i10);
        Object[] objArr = this.f19401d.f19403a.f19413b;
        int i11 = this.f19398a;
        System.arraycopy(objArr, i11 + 1, objArr, i11, i10);
        dg dgVar2 = this.f19401d.f19403a;
        dgVar2.f19413b[dgVar2.f19414c] = null;
    }
}
