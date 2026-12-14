package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f11092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f11093b;

    static {
        p pVar = new p();
        f11092a = pVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11092a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f11092a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11093b;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f11093b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11092a);
                        f11093b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
