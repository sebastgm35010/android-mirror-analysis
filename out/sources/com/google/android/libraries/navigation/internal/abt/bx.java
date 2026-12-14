package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bx extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bx f11038a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f11039g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f11044f = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    static {
        bx bxVar = new bx();
        f11038a = bxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bx.class, bxVar);
    }

    private bx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11038a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဇ\u0000\u0002ဍ\u0001\u0003ဍ\u0002\u0004-", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new bx();
        }
        if (i8 == 4) {
            return new bw();
        }
        if (i8 == 5) {
            return f11038a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11039g;
        if (bcVar == null) {
            synchronized (bx.class) {
                try {
                    bcVar = f11039g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11038a);
                        f11039g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
