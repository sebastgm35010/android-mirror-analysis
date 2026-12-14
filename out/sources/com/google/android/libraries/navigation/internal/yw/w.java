package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f42138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42140c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f42142e = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f42141d = "";

    static {
        w wVar = new w();
        f42138a = wVar;
        bi.E(w.class, wVar);
    }

    private w() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42142e);
        }
        if (i8 == 2) {
            return new dk(f42138a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᔈ\u0000", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new w();
        }
        if (i8 == 4) {
            return new v();
        }
        if (i8 == 5) {
            return f42138a;
        }
        if (i8 != 6) {
            this.f42142e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42139b;
        if (bcVar == null) {
            synchronized (w.class) {
                try {
                    bcVar = f42139b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42138a);
                        f42139b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
