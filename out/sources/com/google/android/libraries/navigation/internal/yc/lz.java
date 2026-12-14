package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class lz extends lk implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lz f40168a = new lz();
    private static final long serialVersionUID = 0;

    private lz() {
    }

    private Object readResolve() {
        return f40168a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final lk c() {
        return lc.f40119a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        com.google.android.libraries.navigation.internal.ya.ar.q(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2) {
        return (Comparable) lc.f40119a.g((Comparable) obj, (Comparable) obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.lk
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2) {
        return (Comparable) lc.f40119a.e((Comparable) obj, (Comparable) obj2);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
