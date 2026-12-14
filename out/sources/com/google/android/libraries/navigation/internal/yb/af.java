package com.google.android.libraries.navigation.internal.yb;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class af extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bi f39567b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(bi biVar) {
        super(biVar);
        this.f39567b = biVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f39567b.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ae(this.f39567b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        return this.f39567b.remove(obj) != null;
    }
}
