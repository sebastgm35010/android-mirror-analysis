package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cg f17898a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f17899e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17901c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17904g = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17902d = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        cg cgVar = new cg();
        f17898a = cgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cg.class, cgVar);
    }

    private cg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17904g);
        }
        if (i8 == 2) {
            return new dk(f17898a, "\u0004\u0003\u0000\u0001$&\u0003\u0000\u0000\u0003$ᔄ\u0000%ᔄ\u0001&ᔊ\u0002", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cg();
        }
        if (i8 == 4) {
            return new cf();
        }
        if (i8 == 5) {
            return f17898a;
        }
        if (i8 != 6) {
            this.f17904g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17899e;
        if (bcVar == null) {
            synchronized (cg.class) {
                try {
                    bcVar = f17899e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17898a);
                        f17899e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
