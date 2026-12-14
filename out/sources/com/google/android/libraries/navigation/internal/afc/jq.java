package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class jq extends ab implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected jq() {
    }

    private Object readResolve() {
        return jr.f20038a;
    }

    public final void clear() {
    }

    public Object clone() {
        return jr.f20038a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ab, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.jp, com.google.android.libraries.navigation.internal.aew.d
    public final Object get(Object obj) {
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ab, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
