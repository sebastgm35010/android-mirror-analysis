package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractSet;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
abstract class mi extends AbstractSet {
    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        return ml.j(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        com.google.android.libraries.navigation.internal.ya.ar.q(collection);
        return super.retainAll(collection);
    }
}
