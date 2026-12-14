package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class lc extends ky implements Serializable, Cloneable, lb {
    private static final long serialVersionUID = -7046029254386353129L;

    protected lc() {
    }

    private Object readResolve() {
        return le.f20100a;
    }

    public final Object clone() {
        return le.f20100a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ky, java.util.Collection
    public final boolean equals(Object obj) {
        return (obj instanceof Set) && ((Set) obj).isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }
}
