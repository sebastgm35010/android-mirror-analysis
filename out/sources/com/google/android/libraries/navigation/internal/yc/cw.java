package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class cw extends lk implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ez f39811a;

    public cw(ez ezVar) {
        this.f39811a = ezVar;
    }

    private final int h(Object obj) {
        Integer num = (Integer) this.f39811a.get(obj);
        if (num != null) {
            return num.intValue();
        }
        throw new lj(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return h(obj) - h(obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj instanceof cw) {
            return jy.k(this.f39811a, ((cw) obj).f39811a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f39811a.hashCode();
    }

    public final String toString() {
        return "Ordering.explicit(" + String.valueOf(this.f39811a.keySet()) + ")";
    }
}
