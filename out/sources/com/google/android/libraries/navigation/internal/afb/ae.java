package com.google.android.libraries.navigation.internal.afb;

import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class ae extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f19294a;

    public ae(ai aiVar) {
        this.f19294a = aiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: a */
    public final gs iterator() {
        return new ac(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new ad(this, 0, this.f19294a.f19301d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19294a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19294a.u(j7) != -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new ac(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v
    public final boolean l(long j7) {
        int iU = this.f19294a.u(j7);
        if (iU == -1) {
            return false;
        }
        ai aiVar = this.f19294a;
        int i7 = (aiVar.f19301d - iU) - 1;
        int i8 = iU + 1;
        long[] jArr = aiVar.f19299b;
        System.arraycopy(jArr, i8, jArr, iU, i7);
        double[] dArr = this.f19294a.f19300c;
        System.arraycopy(dArr, i8, dArr, iU, i7);
        this.f19294a.f19301d--;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19294a.f19301d;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
