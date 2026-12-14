package com.google.android.libraries.navigation.internal.afa;

import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends h implements Cloneable, ey {
    protected p() {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public abstract eh iterator();

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public /* synthetic */ fg spliterator() {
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
        return set instanceof ey ? g((ey) set) : containsAll(set);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    @Deprecated
    public final boolean h(int i7) {
        return m(i7);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        eh it = iterator();
        int iNextInt = 0;
        for (int size = size(); size != 0; size--) {
            iNextInt += it.nextInt();
        }
        return iNextInt;
    }

    public boolean m(int i7) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
