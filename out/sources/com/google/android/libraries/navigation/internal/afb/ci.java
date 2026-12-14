package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class ci extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cv f19358a;

    public ci(cv cvVar) {
        this.f19358a = cvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: a */
    public final gs listIterator() {
        return new ct(this.f19358a);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new cu(this.f19358a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19358a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19358a.r(j7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19358a.f19391i;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
