package com.google.android.libraries.navigation.internal.afa;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class ai extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f19028a;

    public ai(aq aqVar) {
        this.f19028a = aqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final eh listIterator() {
        return new ah(this.f19028a);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new aj(this.f19028a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19028a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean f(int i7) {
        return this.f19028a.d(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p
    public final boolean m(int i7) {
        aq aqVar = this.f19028a;
        int i8 = aqVar.f19054h;
        aqVar.b(i7);
        return this.f19028a.f19054h != i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19028a.f19054h;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.p, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
