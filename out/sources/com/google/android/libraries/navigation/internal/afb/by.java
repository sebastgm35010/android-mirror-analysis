package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class by extends f implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected by() {
    }

    private Object readResolve() {
        return ca.f19351a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final long a() {
        return 0L;
    }

    public final void clear() {
    }

    public Object clone() {
        return ca.f19351a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.afb.bx
    public final boolean e(long j7) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.f, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.bx
    public final long t(long j7) {
        return 0L;
    }

    public String toString() {
        return "{}";
    }
}
