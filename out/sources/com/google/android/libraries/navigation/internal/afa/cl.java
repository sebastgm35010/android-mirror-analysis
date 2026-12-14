package com.google.android.libraries.navigation.internal.afa;

import com.google.android.libraries.navigation.internal.afc.gi;
import com.google.android.libraries.navigation.internal.afc.hj;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class cl extends com.google.android.libraries.navigation.internal.afc.ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f19131a;

    public cl(cy cyVar) {
        this.f19131a = cyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final gi listIterator() {
        return new cw(this.f19131a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final hj spliterator() {
        return new cx(this.f19131a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f19131a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f19131a.containsValue(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        cy cyVar = this.f19131a;
        if (cyVar.f19160d) {
            consumer.accept(cyVar.f19158b[cyVar.f19161e]);
        }
        int i7 = this.f19131a.f19161e;
        while (i7 != 0) {
            i7--;
            cy cyVar2 = this.f19131a;
            if (cyVar2.f19157a[i7] != 0) {
                consumer.accept(cyVar2.f19158b[i7]);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f19131a.f19164h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
