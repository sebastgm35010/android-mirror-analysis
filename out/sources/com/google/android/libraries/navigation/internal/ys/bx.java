package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;

/* JADX INFO: loaded from: classes4.dex */
public final class bx extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bx f40788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.bh f40789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f40790c;

    static {
        bx bxVar = new bx();
        f40788a = bxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bx.class, bxVar);
        f40789b = com.google.android.libraries.navigation.internal.adh.bi.J(cb.f40803a, null, 330, es.f15287e, Integer.class);
    }

    private bx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40788a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new bx();
        }
        if (i8 == 4) {
            return new bw();
        }
        if (i8 == 5) {
            return f40788a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40790c;
        if (bcVar == null) {
            synchronized (bx.class) {
                try {
                    bcVar = f40790c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40788a);
                        f40790c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
