package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class at extends c implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected at() {
    }

    private Object readResolve() {
        return au.f19058a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.afa.as
    public final boolean c(int i7) {
        return false;
    }

    public final void clear() {
    }

    public Object clone() {
        return au.f19058a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.as
    public final Object p(int i7) {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.c, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
