package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f12580a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile dg f12581l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ap f12585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f12587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bx f12588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public bj f12589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acd.b f12591k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte f12592m = 2;

    static {
        aj ajVar = new aj();
        f12580a = ajVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aj.class, ajVar);
    }

    private aj() {
        dj djVar = dj.f15216a;
        this.f12583c = djVar;
        this.f12584d = djVar;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f12590j = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12592m);
        }
        if (i8 == 2) {
            return new dk(f12580a, "\u0001\t\u0000\u0001\u0001\u001b\t\u0000\u0003\u0004\u0001Л\u0002Л\u0003ᐉ\u0001\u0004᠌\u0004\u0005ဉ\u0005\u0006ဉ\u0006\u0016ဉ\f\u0017'\u001bᐉ\u0016", new Object[]{"b", com.umeng.analytics.pro.bc.aL, bd.class, "d", x.class, "e", "f", ah.f12568a, "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k"});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ag();
        }
        if (i8 == 5) {
            return f12580a;
        }
        if (i8 != 6) {
            this.f12592m = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12581l;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f12581l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12580a);
                        f12581l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f12584d;
        if (bzVar.c()) {
            return;
        }
        this.f12584d = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}
