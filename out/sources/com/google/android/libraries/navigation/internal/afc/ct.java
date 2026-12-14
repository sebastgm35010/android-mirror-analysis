package com.google.android.libraries.navigation.internal.afc;

import java.util.Iterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class ct extends com.google.android.libraries.navigation.internal.afb.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cu f19725a;

    public ct(cu cuVar) {
        this.f19725a = cuVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: a */
    public final com.google.android.libraries.navigation.internal.afb.gs iterator() {
        return new cr(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afb.hl spliterator() {
        return new cs(this, 0, this.f19725a.f19728d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19725a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19725a.m(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new cr(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19725a.f19728d;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
