package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cd extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cd f40812a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f40813c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f40814b = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    static {
        cd cdVar = new cd();
        f40812a = cdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cd.class, cdVar);
    }

    private cd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40812a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0016", new Object[]{"b"});
        }
        if (i8 == 3) {
            return new cd();
        }
        if (i8 == 4) {
            return new cc();
        }
        if (i8 == 5) {
            return f40812a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40813c;
        if (bcVar == null) {
            synchronized (cd.class) {
                try {
                    bcVar = f40813c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40812a);
                        f40813c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
