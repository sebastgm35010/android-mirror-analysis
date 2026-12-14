package com.google.android.libraries.navigation.internal.aey;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends l implements Serializable, Cloneable, u {
    private static final long serialVersionUID = -7046029254386353129L;

    protected v() {
    }

    private Object readResolve() {
        return x.f18978a;
    }

    public final Object clone() {
        return x.f18978a;
    }

    @Override // com.google.android.libraries.navigation.internal.aey.l, java.util.Collection
    public final boolean equals(Object obj) {
        return (obj instanceof Set) && ((Set) obj).isEmpty();
    }
}
