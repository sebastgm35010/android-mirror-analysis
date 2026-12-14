package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f11062a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f11063g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f11067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f11068f;

    static {
        f fVar = new f();
        f11062a = fVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11062a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001စ\u0000\u0002စ\u0001\u0003က\u0002\u0004က\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f11062a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11063g;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f11063g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11062a);
                        f11063g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
