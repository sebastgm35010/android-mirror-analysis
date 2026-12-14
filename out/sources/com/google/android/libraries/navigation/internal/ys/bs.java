package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bs extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bs f40778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f40780c = cs.f15184a;

    static {
        bs bsVar = new bs();
        f40778a = bsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bs.class, bsVar);
    }

    private bs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40778a, "\u0001\u0001\u0000\u0000\u0003\u0003\u0001\u0001\u0000\u0000\u00032", new Object[]{com.umeng.analytics.pro.bc.aL, br.f40777a});
        }
        if (i8 == 3) {
            return new bs();
        }
        if (i8 == 4) {
            return new bq();
        }
        if (i8 == 5) {
            return f40778a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40779b;
        if (bcVar == null) {
            synchronized (bs.class) {
                try {
                    bcVar = f40779b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40778a);
                        f40779b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
