package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class bl extends c implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected bl() {
    }

    private Object readResolve() {
        return bn.f19666a;
    }

    public final void clear() {
    }

    public Object clone() {
        return bn.f19666a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bk
    public final int o(Object obj) {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
