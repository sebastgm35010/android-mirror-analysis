package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class mf extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Set f40175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Set f40176b;

    public mf(Set set, Set set2) {
        this.f40175a = set;
        this.f40176b = set2;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.mj
    /* JADX INFO: renamed from: a */
    public final nj iterator() {
        return new me(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f40175a.contains(obj) || this.f40176b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f40175a.isEmpty() && this.f40176b.isEmpty();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.mj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new me(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set set = this.f40176b;
        int size = this.f40175a.size();
        mg mgVar = new mg((mh) set);
        while (mgVar.hasNext()) {
            if (!this.f40175a.contains(mgVar.next())) {
                size++;
            }
        }
        return size;
    }
}
