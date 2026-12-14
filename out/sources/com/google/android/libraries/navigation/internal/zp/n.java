package com.google.android.libraries.navigation.internal.zp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f42601a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f42602e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zs.b f42604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42605d;

    static {
        n nVar = new n();
        f42601a = nVar;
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
            return new dk(f42601a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0003᠌\u0002", new Object[]{"b", bc.aL, "d", g.f42564a});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f42601a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42602e;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f42602e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42601a);
                        f42602e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
