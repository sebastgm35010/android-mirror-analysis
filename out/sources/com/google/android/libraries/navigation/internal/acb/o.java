package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f11344a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11345d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acc.h f11347c;

    static {
        o oVar = new o();
        f11344a = oVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(o.class, oVar);
    }

    private o() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11344a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new o();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f11344a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11345d;
        if (bcVar == null) {
            synchronized (o.class) {
                try {
                    bcVar = f11345d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11344a);
                        f11345d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
