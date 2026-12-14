package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final as f40674a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f40675d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40676b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f40677c;

    static {
        as asVar = new as();
        f40674a = asVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(as.class, asVar);
    }

    private as() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40674a, "\u0001\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "b", ao.class, ai.class, ak.class, au.class, ag.class, aq.class});
        }
        if (i8 == 3) {
            return new as();
        }
        if (i8 == 4) {
            return new ar();
        }
        if (i8 == 5) {
            return f40674a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40675d;
        if (bcVar == null) {
            synchronized (as.class) {
                try {
                    bcVar = f40675d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40674a);
                        f40675d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
