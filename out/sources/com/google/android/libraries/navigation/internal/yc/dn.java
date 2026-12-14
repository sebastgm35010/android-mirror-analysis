package com.google.android.libraries.navigation.internal.yc;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dn extends dm implements SortedSet {
    protected dn() {
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dm
    protected /* bridge */ /* synthetic */ Set b() {
        throw null;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return h().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return h().first();
    }

    protected abstract SortedSet h();

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return h().headSet(obj);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return h().last();
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return h().subSet(obj, obj2);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return h().tailSet(obj);
    }
}
