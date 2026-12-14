package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class ma extends lk implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final lk f40170a;

    public ma(lk lkVar) {
        this.f40170a = lkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final lk c() {
        return this.f40170a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f40170a.compare(obj2, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final Object e(Object obj, Object obj2) {
        return this.f40170a.g(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ma) {
            return this.f40170a.equals(((ma) obj).f40170a);
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final Object g(Object obj, Object obj2) {
        return this.f40170a.e(obj, obj2);
    }

    public final int hashCode() {
        return -this.f40170a.hashCode();
    }

    public final String toString() {
        return String.valueOf(this.f40170a).concat(".reverse()");
    }
}
