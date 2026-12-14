package com.google.android.libraries.navigation.internal.ach;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f12915a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12916e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f12918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f12919d;

    static {
        l lVar = new l();
        f12915a = lVar;
        bi.E(l.class, lVar);
    }

    private l() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12915a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f12915a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12916e;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f12916e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12915a);
                        f12916e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
