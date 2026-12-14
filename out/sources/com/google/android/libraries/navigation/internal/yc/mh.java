package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class mh extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f40179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Set f40180b;

    public mh(Set set, Set set2) {
        this.f40179a = set;
        this.f40180b = set2;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.mj
    /* JADX INFO: renamed from: a */
    public final nj iterator() {
        return new mg(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f40179a.contains(obj) && !this.f40180b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f40180b.containsAll(this.f40179a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.mj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new mg(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.f40179a.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            if (!this.f40180b.contains(it.next())) {
                i7++;
            }
        }
        return i7;
    }
}
