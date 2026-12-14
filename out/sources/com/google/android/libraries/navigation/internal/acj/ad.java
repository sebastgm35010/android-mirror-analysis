package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f12937a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f12938f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12940c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12941d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12942e = "";

    static {
        ad adVar = new ad();
        f12937a = adVar;
        bi.E(ad.class, adVar);
    }

    private ad() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12937a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new ac();
        }
        if (i8 == 5) {
            return f12937a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12938f;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = f12938f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12937a);
                        f12938f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
