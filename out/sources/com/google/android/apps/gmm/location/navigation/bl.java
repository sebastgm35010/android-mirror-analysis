package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes3.dex */
public final class bl extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bl f2574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f2575b;

    static {
        bl blVar = new bl();
        f2574a = blVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bl.class, blVar);
    }

    private bl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f2574a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new bl();
        }
        if (i8 == 4) {
            return new bk();
        }
        if (i8 == 5) {
            return f2574a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f2575b;
        if (bcVar == null) {
            synchronized (bl.class) {
                try {
                    bcVar = f2575b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f2574a);
                        f2575b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
