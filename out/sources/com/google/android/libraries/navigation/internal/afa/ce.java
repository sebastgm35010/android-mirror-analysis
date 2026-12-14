package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class ce extends f implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected ce() {
    }

    private Object readResolve() {
        return cf.f19128a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.f, com.google.android.libraries.navigation.internal.afa.cd
    public final boolean c(int i7) {
        return false;
    }

    public final void clear() {
    }

    public Object clone() {
        return cf.f19128a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.cd
    public final Object h(int i7) {
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.f, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
