package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f14568a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f14569e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14572d;

    static {
        af afVar = new af();
        f14568a = afVar;
        bi.E(af.class, afVar);
    }

    private af() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14568a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"b", bc.aL, ab.f14559a, "d", ad.f14563a});
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f14568a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14569e;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f14569e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14568a);
                        f14569e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
