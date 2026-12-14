package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class it extends AbstractCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jg f40057a;

    public it(jg jgVar) {
        this.f40057a = jgVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f40057a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f40057a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.f40057a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new is(this.f40057a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f40057a.size();
    }
}
