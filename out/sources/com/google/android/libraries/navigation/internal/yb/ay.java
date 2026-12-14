package com.google.android.libraries.navigation.internal.yb;

import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class ay extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f39626a;

    public ay(bi biVar) {
        this.f39626a = biVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f39626a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f39626a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f39626a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new aw(this.f39626a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f39626a.size();
    }
}
