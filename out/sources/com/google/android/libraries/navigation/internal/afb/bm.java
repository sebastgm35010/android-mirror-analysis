package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class bm extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bu f19320a;

    public bm(bu buVar) {
        this.f19320a = buVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: a */
    public final gs listIterator() {
        return new bl(this.f19320a);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new bn(this.f19320a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19320a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19320a.d(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v
    public final boolean l(long j7) {
        bu buVar = this.f19320a;
        int i7 = buVar.f19346h;
        buVar.b(j7);
        return this.f19320a.f19346h != i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19320a.f19346h;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
