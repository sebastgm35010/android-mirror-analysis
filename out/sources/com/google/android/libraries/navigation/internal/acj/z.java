package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.ace.dr;
import com.google.android.libraries.navigation.internal.ace.eb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f13047a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f13048e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13050c = 9;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13051d = 2;

    static {
        z zVar = new z();
        f13047a = zVar;
        bi.E(z.class, zVar);
    }

    private z() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13047a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"b", bc.aL, eb.f11847a, "d", dr.f11810a});
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f13047a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13048e;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f13048e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13047a);
                        f13048e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
