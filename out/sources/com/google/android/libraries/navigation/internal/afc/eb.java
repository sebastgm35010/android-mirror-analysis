package com.google.android.libraries.navigation.internal.afc;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class eb extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ef f19785a;

    public eb(ef efVar) {
        this.f19785a = efVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new dz(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new ea(this, 0, this.f19785a.f19792c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19785a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f19785a.e(obj) != -1;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        int i7 = this.f19785a.f19792c;
        for (int i8 = 0; i8 < i7; i8++) {
            consumer.accept(this.f19785a.f19790a[i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new dz(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iE = this.f19785a.e(obj);
        if (iE == -1) {
            return false;
        }
        ef efVar = this.f19785a;
        int i7 = (efVar.f19792c - iE) - 1;
        int i8 = iE + 1;
        Object[] objArr = efVar.f19790a;
        System.arraycopy(objArr, i8, objArr, iE, i7);
        Object[] objArr2 = this.f19785a.f19791b;
        System.arraycopy(objArr2, i8, objArr2, iE, i7);
        ef efVar2 = this.f19785a;
        int i9 = efVar2.f19792c - 1;
        efVar2.f19792c = i9;
        efVar2.f19790a[i9] = null;
        efVar2.f19791b[i9] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19785a.f19792c;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
