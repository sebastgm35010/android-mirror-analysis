package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
abstract class cr implements Comparable, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Comparable f39804b;

    public cr(Comparable comparable) {
        this.f39804b = comparable;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(cr crVar) {
        if (crVar == cp.f39803a) {
            return 1;
        }
        if (crVar == cn.f39802a) {
            return -1;
        }
        int iB = ln.b(this.f39804b, crVar.f39804b);
        return iB != 0 ? iB : Boolean.compare(this instanceof co, crVar instanceof co);
    }

    public Comparable b() {
        return this.f39804b;
    }

    public abstract void c(StringBuilder sb);

    public abstract void d(StringBuilder sb);

    public abstract boolean e(Comparable comparable);

    public final boolean equals(Object obj) {
        if (obj instanceof cr) {
            try {
                if (compareTo((cr) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();
}
