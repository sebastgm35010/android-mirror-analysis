package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class au extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final au f10589a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10590e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aed.b f10592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10593d;

    static {
        au auVar = new au();
        f10589a = auVar;
        bi.E(au.class, auVar);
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
            return new dk(f10589a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new au();
        }
        if (i8 == 4) {
            return new at();
        }
        if (i8 == 5) {
            return f10589a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10590e;
        if (bcVar == null) {
            synchronized (au.class) {
                try {
                    bcVar = f10590e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10589a);
                        f10590e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
