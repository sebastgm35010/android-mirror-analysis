package com.google.android.libraries.navigation.internal.wt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f38949a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f38950e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f38952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f38953d;

    static {
        t tVar = new t();
        f38949a = tVar;
        bi.E(t.class, tVar);
    }

    private t() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38949a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new t();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f38949a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38950e;
        if (bcVar == null) {
            synchronized (t.class) {
                try {
                    bcVar = f38950e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f38949a);
                        f38950e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
