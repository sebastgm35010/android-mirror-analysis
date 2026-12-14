package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class jx extends ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f20041a;

    public jx(kk kkVar) {
        this.f20041a = kkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final gi listIterator() {
        return new ki(this.f20041a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final hj spliterator() {
        return new kj(this.f20041a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f20041a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f20041a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        kk kkVar = this.f20041a;
        if (kkVar.f20070d) {
            consumer.accept(kkVar.f20068b[kkVar.f20071e]);
        }
        int i7 = this.f20041a.f20071e;
        while (i7 != 0) {
            i7--;
            kk kkVar2 = this.f20041a;
            if (kkVar2.f20067a[i7] != null) {
                consumer.accept(kkVar2.f20068b[i7]);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f20041a.f20074h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
