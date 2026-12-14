package com.google.android.libraries.navigation.internal.afc;

import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u extends m implements Cloneable, hd {
    protected u() {
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: b */
    public abstract gi iterator();

    @Override // com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public /* synthetic */ hj spliterator() {
        throw null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (set.size() != size()) {
            return false;
        }
        return containsAll(set);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        gi it = iterator();
        int iHashCode = 0;
        for (int size = size(); size != 0; size--) {
            Object next = it.next();
            iHashCode += next == null ? 0 : next.hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
