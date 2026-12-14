package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bm extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bm f40770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ad f40773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f40774e = 2;

    static {
        bm bmVar = new bm();
        f40770a = bmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bm.class, bmVar);
    }

    private bm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40774e);
        }
        if (i8 == 2) {
            return new dk(f40770a, "\u0004\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001\u0004ᐉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bm();
        }
        if (i8 == 4) {
            return new bl();
        }
        if (i8 == 5) {
            return f40770a;
        }
        if (i8 != 6) {
            this.f40774e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40771b;
        if (bcVar == null) {
            synchronized (bm.class) {
                try {
                    bcVar = f40771b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40770a);
                        f40771b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
