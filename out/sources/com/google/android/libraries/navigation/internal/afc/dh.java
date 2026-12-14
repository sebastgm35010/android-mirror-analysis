package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class dh extends com.google.android.libraries.navigation.internal.afb.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19736a;

    public dh(du duVar) {
        this.f19736a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: a */
    public final com.google.android.libraries.navigation.internal.afb.gs listIterator() {
        return new ds(this.f19736a);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afb.hl spliterator() {
        return new dt(this.f19736a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19736a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19736a.m(j7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19736a.f19769i;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
