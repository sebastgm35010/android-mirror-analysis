package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ai extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ai f40662a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f40663d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40665c;

    static {
        ai aiVar = new ai();
        f40662a = aiVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ai.class, aiVar);
    }

    private ai() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40662a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new ai();
        }
        if (i8 == 4) {
            return new ah();
        }
        if (i8 == 5) {
            return f40662a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40663d;
        if (bcVar == null) {
            synchronized (ai.class) {
                try {
                    bcVar = f40663d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40662a);
                        f40663d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
