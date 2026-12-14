package com.google.android.libraries.navigation.internal.afb;

import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class dc extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dg f19407a;

    public dc(dg dgVar) {
        this.f19407a = dgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: a */
    public final gs iterator() {
        return new da(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new db(this, 0, this.f19407a.f19414c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19407a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19407a.h(j7) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new da(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v
    public final boolean l(long j7) {
        int iH = this.f19407a.h(j7);
        if (iH == -1) {
            return false;
        }
        dg dgVar = this.f19407a;
        int i7 = (dgVar.f19414c - iH) - 1;
        int i8 = iH + 1;
        long[] jArr = dgVar.f19412a;
        System.arraycopy(jArr, i8, jArr, iH, i7);
        Object[] objArr = this.f19407a.f19413b;
        System.arraycopy(objArr, i8, objArr, iH, i7);
        dg dgVar2 = this.f19407a;
        int i9 = dgVar2.f19414c - 1;
        dgVar2.f19414c = i9;
        dgVar2.f19413b[i9] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19407a.f19414c;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
