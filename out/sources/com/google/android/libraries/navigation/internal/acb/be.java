package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class be extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final be f11294a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11295d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11296b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11297c;

    static {
        be beVar = new be();
        f11294a = beVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(be.class, beVar);
    }

    private be() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11294a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new be();
        }
        if (i8 == 4) {
            return new bd();
        }
        if (i8 == 5) {
            return f11294a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11295d;
        if (bcVar == null) {
            synchronized (be.class) {
                try {
                    bcVar = f11295d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11294a);
                        f11295d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
