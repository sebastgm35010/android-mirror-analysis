package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ag extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f40660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40661b;

    static {
        ag agVar = new ag();
        f40660a = agVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ag.class, agVar);
    }

    private ag() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40660a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ag();
        }
        if (i8 == 4) {
            return new af();
        }
        if (i8 == 5) {
            return f40660a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40661b;
        if (bcVar == null) {
            synchronized (ag.class) {
                try {
                    bcVar = f40661b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40660a);
                        f40661b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
