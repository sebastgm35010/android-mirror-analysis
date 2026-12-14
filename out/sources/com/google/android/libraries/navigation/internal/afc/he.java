package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class he extends gg implements Serializable, Cloneable, hd {
    private static final long serialVersionUID = -7046029254386353129L;

    protected he() {
    }

    private Object readResolve() {
        return hh.f19938a;
    }

    public final Object clone() {
        return hh.f19938a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gg, java.util.Collection
    public final boolean equals(Object obj) {
        return (obj instanceof Set) && ((Set) obj).isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }
}
