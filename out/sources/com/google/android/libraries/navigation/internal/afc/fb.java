package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class fb extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fo f19830a;

    public fb(fo foVar) {
        this.f19830a = foVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new fm(this.f19830a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new fn(this.f19830a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19830a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19830a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        fo foVar = this.f19830a;
        if (foVar.f19859d) {
            consumer.accept(foVar.f19857b[foVar.f19860e]);
        }
        int i7 = this.f19830a.f19860e;
        while (i7 != 0) {
            i7--;
            fo foVar2 = this.f19830a;
            if (foVar2.f19856a[i7] != null) {
                consumer.accept(foVar2.f19857b[i7]);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19830a.f19863h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
