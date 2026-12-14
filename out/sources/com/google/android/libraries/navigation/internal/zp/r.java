package com.google.android.libraries.navigation.internal.zp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f42611a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f42612e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f42614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f42615d = "";

    static {
        r rVar = new r();
        f42611a = rVar;
        bi.E(r.class, rVar);
    }

    private r() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42611a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new q();
        }
        if (i8 == 5) {
            return f42611a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42612e;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f42612e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42611a);
                        f42612e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
