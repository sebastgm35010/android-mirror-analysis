package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes3.dex */
public final class bj extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bj f2572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f2573b;

    static {
        bj bjVar = new bj();
        f2572a = bjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bj.class, bjVar);
    }

    private bj() {
        com.google.android.libraries.navigation.internal.adh.ay ayVar = com.google.android.libraries.navigation.internal.adh.ay.f15111a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f2572a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new bj();
        }
        if (i8 == 4) {
            return new bi();
        }
        if (i8 == 5) {
            return f2572a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f2573b;
        if (bcVar == null) {
            synchronized (bj.class) {
                try {
                    bcVar = f2573b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f2572a);
                        f2573b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
