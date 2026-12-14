package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class cn extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cv f19365a;

    public cn(cv cvVar) {
        this.f19365a = cvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: a */
    public final gs listIterator() {
        return new cm(this.f19365a);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new co(this.f19365a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19365a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean e(long j7) {
        return this.f19365a.e(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v
    public final boolean l(long j7) {
        cv cvVar = this.f19365a;
        int i7 = cvVar.f19391i;
        cvVar.c(j7);
        return this.f19365a.f19391i != i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19365a.f19391i;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.v, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
