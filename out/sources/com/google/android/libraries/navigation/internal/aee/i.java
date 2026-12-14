package com.google.android.libraries.navigation.internal.aee;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f16108a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f16109e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f16111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f16112d;

    static {
        i iVar = new i();
        f16108a = iVar;
        bi.E(i.class, iVar);
    }

    private i() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f16108a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new i();
        }
        if (i8 == 4) {
            return new h();
        }
        if (i8 == 5) {
            return f16108a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f16109e;
        if (bcVar == null) {
            synchronized (i.class) {
                try {
                    bcVar = f16109e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16108a);
                        f16109e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
