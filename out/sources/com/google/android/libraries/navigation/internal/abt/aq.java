package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aq extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aq f10934a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f10935f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10939e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10940g;

    static {
        aq aqVar = new aq();
        f10934a = aqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aq.class, aqVar);
    }

    private aq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10934a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဍ\u0000\u0002ဍ\u0001\u0003ဍ\u0002\u0004ဍ\u0003", new Object[]{"g", "b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new aq();
        }
        if (i8 == 4) {
            return new ap();
        }
        if (i8 == 5) {
            return f10934a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10935f;
        if (bcVar == null) {
            synchronized (aq.class) {
                try {
                    bcVar = f10935f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10934a);
                        f10935f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
