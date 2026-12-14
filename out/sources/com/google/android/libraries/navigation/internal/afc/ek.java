package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ek extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ et f19797a;

    public ek(et etVar) {
        this.f19797a = etVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new es(this.f19797a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new hq(listIterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19797a), 80);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19797a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19797a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        et etVar = this.f19797a;
        int i7 = etVar.f19823k;
        int i8 = etVar.f19817e;
        while (i7 != 0) {
            i7--;
            et etVar2 = this.f19797a;
            int i9 = (int) etVar2.f19819g[i8];
            consumer.accept(etVar2.f19814b[i8]);
            i8 = i9;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19797a.f19823k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
