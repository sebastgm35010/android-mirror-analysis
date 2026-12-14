package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f11084a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11085f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11087c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11089e;

    static {
        l lVar = new l();
        f11084a = lVar;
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
            return new dk(f11084a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဍ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", i.f11078a, "e"});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f11084a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11085f;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f11085f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11084a);
                        f11085f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
