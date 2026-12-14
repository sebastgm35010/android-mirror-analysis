package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ez extends dp implements Serializable, Cloneable, ey {
    private static final long serialVersionUID = -7046029254386353129L;

    protected ez() {
    }

    private Object readResolve() {
        return fc.f19260a;
    }

    public final Object clone() {
        return fc.f19260a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dp, java.util.Collection
    public final boolean equals(Object obj) {
        return (obj instanceof Set) && ((Set) obj).isEmpty();
    }
}
