package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class au extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final au f12976a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12977d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12979c = "";

    static {
        au auVar = new au();
        f12976a = auVar;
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
            return new dk(f12976a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new au();
        }
        if (i8 == 4) {
            return new at();
        }
        if (i8 == 5) {
            return f12976a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12977d;
        if (bcVar == null) {
            synchronized (au.class) {
                try {
                    bcVar = f12977d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12976a);
                        f12977d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
