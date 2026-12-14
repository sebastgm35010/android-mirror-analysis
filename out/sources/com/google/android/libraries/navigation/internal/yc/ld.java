package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class ld extends lk implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final lk f40122a;

    public ld(lk lkVar) {
        this.f40122a = lkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final lk aw() {
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final lk b() {
        return this.f40122a.b();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final lk c() {
        return this.f40122a.c().b();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return this.f40122a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ld) {
            return this.f40122a.equals(((ld) obj).f40122a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f40122a.hashCode() ^ 957692532;
    }

    public final String toString() {
        return this.f40122a.toString().concat(".nullsFirst()");
    }
}
