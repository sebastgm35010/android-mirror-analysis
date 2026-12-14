package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class br extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final br f11005a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f11006h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abh.f f11008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f11009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f11010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11012g;

    static {
        br brVar = new br();
        f11005a = brVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(br.class, brVar);
    }

    private br() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f11009d = bjVar;
        this.f11010e = bjVar;
        dj djVar = dj.f15216a;
        this.f11011f = djVar;
        this.f11012g = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11005a, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0003\u0000\u0001ဉ\u0000\u0003'\u0004'\u0005\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", com.google.android.libraries.navigation.internal.abh.b.class});
        }
        if (i8 == 3) {
            return new br();
        }
        if (i8 == 4) {
            return new bq();
        }
        if (i8 == 5) {
            return f11005a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11006h;
        if (bcVar == null) {
            synchronized (br.class) {
                try {
                    bcVar = f11006h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11005a);
                        f11006h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f11011f;
        if (bzVar.c()) {
            return;
        }
        this.f11011f = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
