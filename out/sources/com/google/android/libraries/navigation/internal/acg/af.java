package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f12558a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f12559i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ar f12561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f12562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bl f12564f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f12567j = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f12565g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12566h = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    static {
        af afVar = new af();
        f12558a = afVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(af.class, afVar);
    }

    private af() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12567j);
        }
        if (i8 == 2) {
            return new dk(f12558a, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0001\u0001\u0001ᐉ\u0000\u0002ဉ\u0001\u0004ဆ\u0003\u0005ဉ\u0004\u0006ဈ\u0005\u0007\u0016", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f12558a;
        }
        if (i8 != 6) {
            this.f12567j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12559i;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f12559i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12558a);
                        f12559i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
