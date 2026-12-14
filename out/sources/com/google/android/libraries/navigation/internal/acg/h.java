package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f12837a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12838d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f12840c = 1.0f;

    static {
        h hVar = new h();
        f12837a = hVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12837a, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0000\u0005ခ\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f12837a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12838d;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f12838d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12837a);
                        f12838d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
