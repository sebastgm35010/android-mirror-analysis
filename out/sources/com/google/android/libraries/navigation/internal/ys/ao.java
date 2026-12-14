package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ao extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ao f40670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40671b;

    static {
        ao aoVar = new ao();
        f40670a = aoVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ao.class, aoVar);
    }

    private ao() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40670a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ao();
        }
        if (i8 == 4) {
            return new an();
        }
        if (i8 == 5) {
            return f40670a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40671b;
        if (bcVar == null) {
            synchronized (ao.class) {
                try {
                    bcVar = f40671b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40670a);
                        f40671b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
