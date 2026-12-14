package com.google.android.libraries.navigation.internal.aez;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends m implements Serializable, Cloneable, ai {
    private static final long serialVersionUID = -7046029254386353129L;

    protected aj() {
    }

    private Object readResolve() {
        return al.f18986a;
    }

    public final Object clone() {
        return al.f18986a;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.m, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return (obj instanceof Set) && ((Set) obj).isEmpty();
    }
}
