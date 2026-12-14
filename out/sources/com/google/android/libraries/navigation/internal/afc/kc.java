package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class kc extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f20048a;

    public kc(kk kkVar) {
        this.f20048a = kkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final gi listIterator() {
        return new kb(this.f20048a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final hj spliterator() {
        return new kd(this.f20048a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20048a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f20048a.containsKey(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        kk kkVar = this.f20048a;
        if (kkVar.f20070d) {
            consumer.accept(kkVar.f20067a[kkVar.f20071e]);
        }
        int i7 = this.f20048a.f20071e;
        while (i7 != 0) {
            i7--;
            Object obj = this.f20048a.f20067a[i7];
            if (obj != null) {
                consumer.accept(obj);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        kk kkVar = this.f20048a;
        int i7 = kkVar.f20074h;
        kkVar.remove(obj);
        return this.f20048a.f20074h != i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20048a.f20074h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
