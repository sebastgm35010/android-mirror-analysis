package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ao extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ao f12962a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12963e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12965c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12966d;

    static {
        ao aoVar = new ao();
        f12962a = aoVar;
        bi.E(ao.class, aoVar);
    }

    private ao() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12962a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ao();
        }
        if (i8 == 4) {
            return new an();
        }
        if (i8 == 5) {
            return f12962a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12963e;
        if (bcVar == null) {
            synchronized (ao.class) {
                try {
                    bcVar = f12963e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12962a);
                        f12963e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
