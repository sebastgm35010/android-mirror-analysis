package com.google.android.libraries.navigation.internal.acd;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f11450a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11451e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11453c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11454d;

    static {
        n nVar = new n();
        f11450a = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11450a, "\u0001\u0002\u0000\u0001\u0002\u0004\u0002\u0000\u0000\u0000\u0002ဈ\u0001\u0004င\u0003", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f11450a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11451e;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f11451e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11450a);
                        f11451e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
