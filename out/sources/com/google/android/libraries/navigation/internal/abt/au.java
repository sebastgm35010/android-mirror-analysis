package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class au extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final au f10943a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f10944c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10945b = dj.f15216a;

    static {
        au auVar = new au();
        f10943a = auVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(au.class, auVar);
    }

    private au() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10943a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", as.class});
        }
        if (i8 == 3) {
            return new au();
        }
        if (i8 == 4) {
            return new at();
        }
        if (i8 == 5) {
            return f10943a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10944c;
        if (bcVar == null) {
            synchronized (au.class) {
                try {
                    bcVar = f10944c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10943a);
                        f10944c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
