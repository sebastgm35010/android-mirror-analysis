package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class al extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final al f12593a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f12594l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public aj f12597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12598e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f12603j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte f12605m = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12599f = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12600g = dj.f15216a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12601h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12602i = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f12604k = "";

    static {
        al alVar = new al();
        f12593a = alVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(al.class, alVar);
    }

    private al() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12605m);
        }
        if (i8 == 2) {
            return new dk(f12593a, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0002\u0001᠌\u0000\u0002ᐉ\u0001\u0003င\u0002\u0004'\u0005Л\u0006င\u0003\u0007င\u0004\bဉ\u0005\tဈ\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, am.f12606a, "d", "e", "f", "g", bz.class, com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k"});
        }
        if (i8 == 3) {
            return new al();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f12593a;
        }
        if (i8 != 6) {
            this.f12605m = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12594l;
        if (bcVar == null) {
            synchronized (al.class) {
                try {
                    bcVar = f12594l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12593a);
                        f12594l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
