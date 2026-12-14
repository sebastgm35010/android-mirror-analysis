package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class jf extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jn f20008a;

    public jf(jn jnVar) {
        this.f20008a = jnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final gi listIterator() {
        return new je(this.f20008a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final hj spliterator() {
        return new jg(this.f20008a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20008a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f20008a.containsKey(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        jn jnVar = this.f20008a;
        if (jnVar.f20030d) {
            consumer.accept(jnVar.f20027a[jnVar.f20031e]);
        }
        int i7 = this.f20008a.f20031e;
        while (i7 != 0) {
            i7--;
            Object obj = this.f20008a.f20027a[i7];
            if (obj != null) {
                consumer.accept(obj);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        jn jnVar = this.f20008a;
        int i7 = jnVar.f20034h;
        jnVar.remove(obj);
        return this.f20008a.f20034h != i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20008a.f20034h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
