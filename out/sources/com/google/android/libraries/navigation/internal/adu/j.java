package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f15717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f15720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15721e = 2;

    static {
        j jVar = new j();
        f15717a = jVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(j.class, jVar);
    }

    private j() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15721e);
        }
        if (i8 == 2) {
            return new dk(f15717a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f15717a;
        }
        if (i8 != 6) {
            this.f15721e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15718b;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f15718b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15717a);
                        f15718b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
