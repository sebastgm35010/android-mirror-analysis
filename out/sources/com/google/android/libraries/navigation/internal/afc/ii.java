package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class ii extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ iq f19966a;

    public ii(iq iqVar) {
        this.f19966a = iqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public final gi listIterator() {
        return new ih(this.f19966a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final hj spliterator() {
        return new ij(this.f19966a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19966a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f19966a.containsKey(obj);
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        iq iqVar = this.f19966a;
        if (iqVar.f19988d) {
            consumer.accept(iqVar.f19985a[iqVar.f19989e]);
        }
        int i7 = this.f19966a.f19989e;
        while (i7 != 0) {
            i7--;
            Object obj = this.f19966a.f19985a[i7];
            if (obj != null) {
                consumer.accept(obj);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        iq iqVar = this.f19966a;
        int i7 = iqVar.f19992h;
        iqVar.b(obj);
        return this.f19966a.f19992h != i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19966a.f19992h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ak, com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
