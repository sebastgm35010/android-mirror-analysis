package com.google.android.libraries.navigation.internal.abh;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10497a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10498e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10501d;

    static {
        d dVar = new d();
        f10497a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10497a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f10497a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10498e;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f10498e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10497a);
                        f10498e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
