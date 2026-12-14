package com.google.android.libraries.navigation.internal.yo;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f40576a = new y(0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f40577b = 0;

    public y(int i7) {
    }

    @Override // com.google.android.libraries.navigation.internal.yo.m
    public final n e() {
        return new x(0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        int i7 = ((y) obj).f40577b;
        return true;
    }

    public final int hashCode() {
        return y.class.hashCode();
    }

    public final String toString() {
        return "Hashing.murmur3_128(0)";
    }
}
