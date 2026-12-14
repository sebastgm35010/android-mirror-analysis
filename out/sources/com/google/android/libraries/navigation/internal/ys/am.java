package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f40668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40669b;

    static {
        am amVar = new am();
        f40668a = amVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(am.class, amVar);
    }

    private am() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40668a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f40668a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40669b;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f40669b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40668a);
                        f40669b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
