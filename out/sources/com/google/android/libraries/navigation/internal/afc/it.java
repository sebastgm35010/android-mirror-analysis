package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class it extends z implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected it() {
    }

    private Object readResolve() {
        return iu.f19996a;
    }

    public final void clear() {
    }

    public Object clone() {
        return iu.f19996a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.z, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.is, com.google.android.libraries.navigation.internal.aew.d
    public final Object get(Object obj) {
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.z, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
