package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f10642a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f10643g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aed.b f10645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f10646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f10647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10648f;

    static {
        u uVar = new u();
        f10642a = uVar;
        bi.E(u.class, uVar);
    }

    private u() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10642a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002က\u0001\u0003က\u0002\u0004င\u0003", new Object[]{"b", bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new u();
        }
        if (i8 == 4) {
            return new t();
        }
        if (i8 == 5) {
            return f10642a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10643g;
        if (bcVar == null) {
            synchronized (u.class) {
                try {
                    bcVar = f10643g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10642a);
                        f10643g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
