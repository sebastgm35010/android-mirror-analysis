package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bl extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bl f12714a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f12715c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12716b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12717d;

    static {
        bl blVar = new bl();
        f12714a = blVar;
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
            return new dk(f12714a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new bl();
        }
        if (i8 == 4) {
            return new bk();
        }
        if (i8 == 5) {
            return f12714a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12715c;
        if (bcVar == null) {
            synchronized (bl.class) {
                try {
                    bcVar = f12715c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12714a);
                        f12715c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
