package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hj;
import com.google.android.libraries.navigation.internal.afc.hq;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class av extends com.google.android.libraries.navigation.internal.afc.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ be f19059a;

    public av(be beVar) {
        this.f19059a = beVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final gi listIterator() {
        return new bd(this.f19059a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new hq(listIterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19059a), 80);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19059a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19059a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        be beVar = this.f19059a;
        int i7 = beVar.f19085k;
        int i8 = beVar.f19079e;
        while (i7 != 0) {
            i7--;
            be beVar2 = this.f19059a;
            int i9 = (int) beVar2.f19081g[i8];
            consumer.accept(beVar2.f19076b[i8]);
            i8 = i9;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19059a.f19085k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
