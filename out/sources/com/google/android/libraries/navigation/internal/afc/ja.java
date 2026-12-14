package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ja extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jn f20001a;

    public ja(jn jnVar) {
        this.f20001a = jnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public final gi listIterator() {
        return new jl(this.f20001a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new jm(this.f20001a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f20001a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f20001a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        jn jnVar = this.f20001a;
        if (jnVar.f20030d) {
            consumer.accept(jnVar.f20028b[jnVar.f20031e]);
        }
        int i7 = this.f20001a.f20031e;
        while (i7 != 0) {
            i7--;
            jn jnVar2 = this.f20001a;
            if (jnVar2.f20027a[i7] != null) {
                consumer.accept(jnVar2.f20028b[i7]);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f20001a.f20034h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
