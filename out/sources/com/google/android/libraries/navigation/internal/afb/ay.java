package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class ay extends d implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected ay() {
    }

    private Object readResolve() {
        return az.f19308a;
    }

    public final void clear() {
    }

    public Object clone() {
        return az.f19308a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.d, com.google.android.libraries.navigation.internal.afb.ax
    public final boolean d(long j7) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ax
    public final int s(long j7) {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.d, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
