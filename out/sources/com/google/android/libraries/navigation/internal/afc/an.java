package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class an extends a implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected an() {
    }

    private Object readResolve() {
        return ao.f19625a;
    }

    public final void clear() {
    }

    public Object clone() {
        return ao.f19625a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.a, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.am
    public final float o(Object obj) {
        return 0.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.a, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
