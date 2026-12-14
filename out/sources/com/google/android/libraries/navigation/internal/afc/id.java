package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class id extends com.google.android.libraries.navigation.internal.afa.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f19959a;

    public id(iq iqVar) {
        this.f19959a = iqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final com.google.android.libraries.navigation.internal.afa.eh listIterator() {
        return new io(this.f19959a);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afa.fg spliterator() {
        return new ip(this.f19959a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19959a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        return this.f19959a.l(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19959a.f19992h;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
