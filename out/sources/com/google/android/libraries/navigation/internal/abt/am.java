package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f10918a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10919e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10922d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10923f;

    static {
        am amVar = new am();
        f10918a = amVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(am.class, amVar);
    }

    private am() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10918a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"f", "b", an.f10924a, com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f10918a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10919e;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f10919e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10918a);
                        f10919e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
