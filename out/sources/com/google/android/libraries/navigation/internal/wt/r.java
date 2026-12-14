package com.google.android.libraries.navigation.internal.wt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f38944a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f38945d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38946b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f38947c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38948e;

    static {
        r rVar = new r();
        f38944a = rVar;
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
            return new dk(f38944a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"e", "b", bc.aL});
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new q();
        }
        if (i8 == 5) {
            return f38944a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38945d;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f38945d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38944a);
                        f38945d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
