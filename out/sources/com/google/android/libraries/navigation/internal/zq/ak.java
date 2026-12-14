package com.google.android.libraries.navigation.internal.zq;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ak extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak f42652a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f42653d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42655c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f42656e;

    static {
        ak akVar = new ak();
        f42652a = akVar;
        bi.E(ak.class, akVar);
    }

    private ak() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42652a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001င\u0000\u0003᠌\u0002", new Object[]{"e", "b", bc.aL, com.google.android.libraries.navigation.internal.zo.a.f42507a});
        }
        if (i8 == 3) {
            return new ak();
        }
        if (i8 == 4) {
            return new aj();
        }
        if (i8 == 5) {
            return f42652a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42653d;
        if (bcVar == null) {
            synchronized (ak.class) {
                try {
                    bcVar = f42653d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42652a);
                        f42653d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
