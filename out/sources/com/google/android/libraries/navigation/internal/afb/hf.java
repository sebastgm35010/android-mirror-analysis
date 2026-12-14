package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class hf extends gg implements Serializable, Cloneable, he {
    private static final long serialVersionUID = -7046029254386353129L;

    protected hf() {
    }

    private Object readResolve() {
        return hh.f19585a;
    }

    public final Object clone() {
        return hh.f19585a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gg, java.util.Collection
    public final boolean equals(Object obj) {
        return (obj instanceof Set) && ((Set) obj).isEmpty();
    }
}
