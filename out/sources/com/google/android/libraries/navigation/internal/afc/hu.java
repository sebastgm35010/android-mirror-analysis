package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class hu extends x implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected hu() {
    }

    private Object readResolve() {
        return hv.f19956a;
    }

    public final void clear() {
    }

    public Object clone() {
        return hv.f19956a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.x, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ht
    public final int o(Object obj) {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.x, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
