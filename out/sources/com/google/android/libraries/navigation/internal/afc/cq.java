package com.google.android.libraries.navigation.internal.afc;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cq extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cu f19721a;

    public cq(cu cuVar) {
        this.f19721a = cuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new co(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new cp(this, 0, this.f19721a.f19728d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19721a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f19721a.p(obj) != -1;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        int i7 = this.f19721a.f19728d;
        for (int i8 = 0; i8 < i7; i8++) {
            consumer.accept(this.f19721a.f19726b[i8]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new co(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iP = this.f19721a.p(obj);
        if (iP == -1) {
            return false;
        }
        cu cuVar = this.f19721a;
        int i7 = (cuVar.f19728d - iP) - 1;
        int i8 = iP + 1;
        Object[] objArr = cuVar.f19726b;
        System.arraycopy(objArr, i8, objArr, iP, i7);
        long[] jArr = this.f19721a.f19727c;
        System.arraycopy(jArr, i8, jArr, iP, i7);
        cu cuVar2 = this.f19721a;
        int i9 = cuVar2.f19728d - 1;
        cuVar2.f19728d = i9;
        cuVar2.f19726b[i9] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19721a.f19728d;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
