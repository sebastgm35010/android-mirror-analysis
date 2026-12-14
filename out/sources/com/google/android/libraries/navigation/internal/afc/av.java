package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class av extends com.google.android.libraries.navigation.internal.aez.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19628a;

    public av(bi biVar) {
        this.f19628a = biVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final com.google.android.libraries.navigation.internal.aez.v iterator() {
        return new bg(this.f19628a);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, com.google.android.libraries.navigation.internal.aez.l
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.aez.ao spliterator() {
        return new bh(this.f19628a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19628a.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, com.google.android.libraries.navigation.internal.aez.l
    public final boolean e(float f7) {
        return this.f19628a.l(f7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19628a.f19661h;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
