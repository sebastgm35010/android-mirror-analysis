package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class fc extends com.google.android.libraries.navigation.internal.afc.ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fp f19492a;

    public fc(fp fpVar) {
        this.f19492a = fpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final com.google.android.libraries.navigation.internal.afc.gi listIterator() {
        return new fn(this.f19492a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final com.google.android.libraries.navigation.internal.afc.hj spliterator() {
        return new fo(this.f19492a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19492a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19492a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        fp fpVar = this.f19492a;
        if (fpVar.f19521d) {
            consumer.accept(fpVar.f19519b[fpVar.f19522e]);
        }
        int i7 = this.f19492a.f19522e;
        while (i7 != 0) {
            i7--;
            fp fpVar2 = this.f19492a;
            if (fpVar2.f19518a[i7] != 0) {
                consumer.accept(fpVar2.f19519b[i7]);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19492a.f19525h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
