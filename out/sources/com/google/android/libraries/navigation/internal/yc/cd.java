package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class cd extends lk implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator f39789a;

    public cd(Comparator comparator) {
        com.google.android.libraries.navigation.internal.ya.ar.q(comparator);
        this.f39789a = comparator;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f39789a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cd) {
            return this.f39789a.equals(((cd) obj).f39789a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f39789a.hashCode();
    }

    public final String toString() {
        return this.f39789a.toString();
    }
}
