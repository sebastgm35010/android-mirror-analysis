package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class dj extends h implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    protected dj() {
    }

    private Object readResolve() {
        return dk.f19418a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.di
    public final Object aN(long j7) {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.afb.di
    public final boolean c(long j7) {
        return false;
    }

    public final void clear() {
    }

    public Object clone() {
        return dk.f19418a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof com.google.android.libraries.navigation.internal.aew.d) && ((com.google.android.libraries.navigation.internal.aew.d) obj).size() == 0;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.h, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }
}
