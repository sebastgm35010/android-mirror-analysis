package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aw extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aw f10946a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f10947f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10949c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10951e;

    static {
        aw awVar = new aw();
        f10946a = awVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aw.class, awVar);
    }

    private aw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10946a, "\u0001\r\u0001\u0001\u0001d\r\u0000\u0000\u0000\u0001စ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000d<\u0000", new Object[]{"d", com.umeng.analytics.pro.bc.aL, "b", "e", bi.class, bz.class, cb.class, x.class, v.class, f.class, d.class, b.class, r.class, ab.class, bm.class, n.class});
        }
        if (i8 == 3) {
            return new aw();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f10946a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10947f;
        if (bcVar == null) {
            synchronized (aw.class) {
                try {
                    bcVar = f10947f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10946a);
                        f10947f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
