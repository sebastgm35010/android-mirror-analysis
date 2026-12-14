package com.google.android.libraries.navigation.internal.adh;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ck {
    static bz a(Object obj, long j7) {
        return (bz) em.j(obj, j7);
    }

    public static final void b(Object obj, long j7) {
        a(obj, j7).b();
    }

    public static final void c(Object obj, Object obj2, long j7) {
        bz bzVarA = a(obj, j7);
        bz bzVarA2 = a(obj2, j7);
        int size = bzVarA.size();
        int size2 = bzVarA2.size();
        if (size > 0 && size2 > 0) {
            if (!bzVarA.c()) {
                bzVarA = bzVarA.e(size2 + size);
            }
            bzVarA.addAll(bzVarA2);
        }
        if (size > 0) {
            bzVarA2 = bzVarA;
        }
        em.w(obj, j7, bzVarA2);
    }

    public static final List d(Object obj, long j7) {
        bz bzVarA = a(obj, j7);
        if (bzVarA.c()) {
            return bzVarA;
        }
        int size = bzVarA.size();
        bz bzVarE = bzVarA.e(size == 0 ? 10 : size + size);
        em.w(obj, j7, bzVarE);
        return bzVarE;
    }
}
