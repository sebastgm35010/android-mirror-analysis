package com.google.android.libraries.navigation.internal.yc;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class ce extends cg {
    public static final cg h(int i7) {
        if (i7 < 0) {
            return cg.f39792c;
        }
        return i7 > 0 ? cg.f39793d : cg.f39791b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cg
    public final int a() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cg
    public final cg b(float f7, float f8) {
        return h(Float.compare(f7, f8));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cg
    public final cg c(int i7, int i8) {
        return h(Integer.compare(i7, i8));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cg
    public final cg d(long j7, long j8) {
        return h(Long.compare(j7, j8));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cg
    public final cg e(Comparable comparable, Comparable comparable2) {
        return h(comparable.compareTo(comparable2));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cg
    public final cg f(Object obj, Object obj2, Comparator comparator) {
        return h(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cg
    public final cg g(boolean z6, boolean z7) {
        return h(Boolean.compare(z6, z7));
    }
}
