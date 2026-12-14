package com.google.android.libraries.navigation.internal.adh;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class bx extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ by f15138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f15139b;

    public bx(by byVar, Set set) {
        this.f15138a = byVar;
        this.f15139b = set;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new bw(this.f15138a, this.f15139b.iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f15139b.size();
    }
}
