package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class am extends a implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected am() {
    }

    private Object readResolve() {
        return an.f19305a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.a, com.google.android.libraries.navigation.internal.afb.al
    public final double a() {
        return 0.0d;
    }

    public final void clear() {
    }

    public Object clone() {
        return an.f19305a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.a, com.google.android.libraries.navigation.internal.afb.al
    public final boolean e(long j7) {
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.a, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.al
    public final double t(long j7) {
        return 0.0d;
    }

    public String toString() {
        return "{}";
    }
}
