package com.google.android.libraries.navigation.internal.aey;

import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends a implements Cloneable, u {
    protected b() {
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public abstract q iterator();

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    /* JADX INFO: renamed from: b */
    public /* synthetic */ aa spliterator() {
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
        return set instanceof u ? f((u) set) : containsAll(set);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, com.google.android.libraries.navigation.internal.aey.k
    @Deprecated
    public final boolean g(double d7) {
        return k(d7);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        q it = iterator();
        int iB = 0;
        for (int size = size(); size != 0; size--) {
            iB += com.google.android.libraries.navigation.internal.aew.e.b(it.nextDouble());
        }
        return iB;
    }

    public boolean k(double d7) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.a, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
