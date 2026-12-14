package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f12947a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12948d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12950c;

    static {
        aj ajVar = new aj();
        f12947a = ajVar;
        bi.E(aj.class, ajVar);
    }

    private aj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12947a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ai();
        }
        if (i8 == 5) {
            return f12947a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12948d;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f12948d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12947a);
                        f12948d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
