package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ed extends com.google.android.libraries.navigation.internal.afc.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ eq f19451a;

    public ed(eq eqVar) {
        this.f19451a = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new eo(this.f19451a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new ep(this.f19451a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19451a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19451a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        eq eqVar = this.f19451a;
        if (eqVar.f19480d) {
            consumer.accept(eqVar.f19478b[eqVar.f19481e]);
        }
        int i7 = this.f19451a.f19481e;
        while (i7 != 0) {
            i7--;
            eq eqVar2 = this.f19451a;
            if (eqVar2.f19477a[i7] != 0) {
                consumer.accept(eqVar2.f19478b[i7]);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19451a.f19484h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
