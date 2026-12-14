package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aw extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aw f13211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f13213c = cs.f15184a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f13214d = 2;

    static {
        aw awVar = new aw();
        f13211a = awVar;
        bi.E(aw.class, awVar);
    }

    private aw() {
        dj djVar = dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13214d);
        }
        if (i8 == 2) {
            return new dk(f13211a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001в", new Object[]{com.umeng.analytics.pro.bc.aL, au.f13210a});
        }
        if (i8 == 3) {
            return new aw();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f13211a;
        }
        if (i8 != 6) {
            this.f13214d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13212b;
        if (bcVar == null) {
            synchronized (aw.class) {
                try {
                    bcVar = f13212b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13211a);
                        f13212b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
