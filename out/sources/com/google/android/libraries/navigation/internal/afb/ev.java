package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class ev extends l implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected ev() {
    }

    private Object readResolve() {
        return ew.f19488a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.l, com.google.android.libraries.navigation.internal.afb.eu
    public final boolean c(long j7) {
        return false;
    }

    public final void clear() {
    }

    public Object clone() {
        return ew.f19488a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.eu
    public final Object h(long j7) {
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.l, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
