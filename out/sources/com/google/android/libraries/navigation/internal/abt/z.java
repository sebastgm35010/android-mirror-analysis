package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f11114a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f11115g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f11117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ay f11120f;

    static {
        z zVar = new z();
        f11114a = zVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(z.class, zVar);
    }

    private z() {
        dj djVar = dj.f15216a;
        this.f11118d = djVar;
        this.f11119e = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11114a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b\u0004ဉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", am.class, "e", l.class, "f"});
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f11114a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11115g;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f11115g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11114a);
                        f11115g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
