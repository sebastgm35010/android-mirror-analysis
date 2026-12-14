package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cb extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cb f40803a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f40804h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40806c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f40810g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f40811i = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40807d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f40808e = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    static {
        cb cbVar = new cb();
        f40803a = cbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cb.class, cbVar);
    }

    private cb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40811i);
        }
        if (i8 == 2) {
            return new dk(f40803a, "\u0001\u0005\u0000\u0001\u0001è\u0005\u0000\u0001\u0001\u0001င\u0000\u0003င\u0001\u0004\u0016\u0006᠌\u0005èᐉ\t", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", bz.f40791a, "g"});
        }
        if (i8 == 3) {
            return new cb();
        }
        if (i8 == 4) {
            return new by();
        }
        if (i8 == 5) {
            return f40803a;
        }
        if (i8 != 6) {
            this.f40811i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40804h;
        if (bcVar == null) {
            synchronized (cb.class) {
                try {
                    bcVar = f40804h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40803a);
                        f40804h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
