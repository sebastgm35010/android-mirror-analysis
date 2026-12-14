package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f11339a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11340e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11342c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11343d = "";

    static {
        l lVar = new l();
        f11339a = lVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(l.class, lVar);
    }

    private l() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11339a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f11339a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11340e;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f11340e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11339a);
                        f11340e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
