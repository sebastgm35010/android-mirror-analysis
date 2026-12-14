package com.google.android.libraries.navigation.internal.afa;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class br extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19098a;

    public br(bz bzVar) {
        this.f19098a = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final eh listIterator() {
        return new bq(this.f19098a);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new bs(this.f19098a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19098a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        return this.f19098a.c(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p
    public final boolean m(int i7) {
        bz bzVar = this.f19098a;
        int i8 = bzVar.f19124h;
        bzVar.b(i7);
        return this.f19098a.f19124h != i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19098a.f19124h;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
