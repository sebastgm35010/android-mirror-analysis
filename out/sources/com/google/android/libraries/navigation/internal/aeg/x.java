package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f18092a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f18093g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f18095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18098f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f18099h = 2;

    static {
        x xVar = new x();
        f18092a = xVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(x.class, xVar);
    }

    private x() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f18099h);
        }
        if (i8 == 2) {
            return new dk(f18092a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0003\u0001ᔉ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002\u0004င\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f18092a;
        }
        if (i8 != 6) {
            this.f18099h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f18093g;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f18093g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18092a);
                        f18093g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
