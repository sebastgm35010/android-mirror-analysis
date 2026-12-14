package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class v extends a implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected v() {
    }

    private Object readResolve() {
        return w.f19286a;
    }

    public final void clear() {
    }

    public Object clone() {
        return w.f19286a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.afa.u
    public final boolean d(int i7) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.u
    public final int s(int i7) {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.a, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
