package com.google.android.libraries.navigation.internal.yb;

import java.util.AbstractSet;

/* JADX INFO: loaded from: classes4.dex */
abstract class p extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f39710a;

    public p(bi biVar) {
        this.f39710a = biVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f39710a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f39710a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f39710a.size();
    }
}
