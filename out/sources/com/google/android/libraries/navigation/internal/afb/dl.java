package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class dl extends com.google.android.libraries.navigation.internal.afc.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ du f19419a;

    public dl(du duVar) {
        this.f19419a = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new dt(this.f19419a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new com.google.android.libraries.navigation.internal.afc.hq(listIterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19419a), 80);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19419a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19419a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        du duVar = this.f19419a;
        int i7 = duVar.f19445k;
        int i8 = duVar.f19439e;
        while (i7 != 0) {
            i7--;
            du duVar2 = this.f19419a;
            int i9 = (int) duVar2.f19441g[i8];
            consumer.accept(duVar2.f19436b[i8]);
            i8 = i9;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19419a.f19445k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
