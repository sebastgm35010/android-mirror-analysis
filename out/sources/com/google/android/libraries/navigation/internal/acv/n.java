package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f14844a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f14845e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f14847c = dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f14848d;

    static {
        n nVar = new n();
        f14844a = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14844a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"b", bc.aL, k.class, "d"});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f14844a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14845e;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f14845e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14844a);
                        f14845e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
