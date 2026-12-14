package com.google.android.libraries.navigation.internal.afb;

import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v extends n implements Cloneable, he {
    protected v() {
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: a */
    public abstract gs iterator();

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public /* synthetic */ hl spliterator() {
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
        return set instanceof he ? f((he) set) : containsAll(set);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    @Deprecated
    public final boolean g(long j7) {
        return l(j7);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        gs it = iterator();
        int iC = 0;
        for (int size = size(); size != 0; size--) {
            iC += com.google.android.libraries.navigation.internal.aew.e.c(it.nextLong());
        }
        return iC;
    }

    public boolean l(long j7) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
