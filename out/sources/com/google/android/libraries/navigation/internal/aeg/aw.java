package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aw extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aw f17768a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f17769e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17772d;

    static {
        aw awVar = new aw();
        f17768a = awVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aw.class, awVar);
    }

    private aw() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f17771c = xVar;
        this.f17772d = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f17768a, "\u0004\u0002\u0000\u0001;<\u0002\u0000\u0000\u0000;ည\u0000<ည\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new aw();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f17768a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f17769e;
        if (bcVar == null) {
            synchronized (aw.class) {
                try {
                    bcVar = f17769e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17768a);
                        f17769e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
