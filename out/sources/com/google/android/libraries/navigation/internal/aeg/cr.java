package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cr f17944a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f17945f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17949e;

    static {
        cr crVar = new cr();
        f17944a = crVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cr.class, crVar);
    }

    private cr() {
        dj djVar = dj.f15216a;
        this.f17947c = djVar;
        this.f17948d = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f17944a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001a\u0002\u001a\u0003င\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new cr();
        }
        if (i8 == 4) {
            return new cq();
        }
        if (i8 == 5) {
            return f17944a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f17945f;
        if (bcVar == null) {
            synchronized (cr.class) {
                try {
                    bcVar = f17945f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17944a);
                        f17945f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
