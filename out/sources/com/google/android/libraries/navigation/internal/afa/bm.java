package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hj;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bm extends com.google.android.libraries.navigation.internal.afc.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bz f19091a;

    public bm(bz bzVar) {
        this.f19091a = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new bx(this.f19091a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new by(this.f19091a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19091a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19091a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        bz bzVar = this.f19091a;
        if (bzVar.f19120d) {
            consumer.accept(bzVar.f19118b[bzVar.f19121e]);
        }
        int i7 = this.f19091a.f19121e;
        while (i7 != 0) {
            i7--;
            bz bzVar2 = this.f19091a;
            if (bzVar2.f19117a[i7] != 0) {
                consumer.accept(bzVar2.f19118b[i7]);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19091a.f19124h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
