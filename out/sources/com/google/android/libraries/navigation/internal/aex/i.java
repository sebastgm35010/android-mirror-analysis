package com.google.android.libraries.navigation.internal.aex;

import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends a implements Cloneable, ba {
    protected i() {
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public abstract ak iterator();

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public /* synthetic */ bd b() {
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
        return set instanceof ba ? f((ba) set) : containsAll(set);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    @Deprecated
    public final boolean g(byte b7) {
        return k(b7);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        ak it = iterator();
        int iC = 0;
        for (int size = size(); size != 0; size--) {
            iC += it.c();
        }
        return iC;
    }

    public boolean k(byte b7) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.a, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }
}
