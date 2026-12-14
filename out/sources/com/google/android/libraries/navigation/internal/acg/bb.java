package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bb extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bb f12681a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12682e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12685d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f12686f = 2;

    static {
        bb bbVar = new bb();
        f12681a = bbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bb.class, bbVar);
    }

    private bb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12686f);
        }
        if (i8 == 2) {
            return new dk(f12681a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔋ\u0000\u0002ᔋ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bb();
        }
        if (i8 == 4) {
            return new ba();
        }
        if (i8 == 5) {
            return f12681a;
        }
        if (i8 != 6) {
            this.f12686f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12682e;
        if (bcVar == null) {
            synchronized (bb.class) {
                try {
                    bcVar = f12682e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12681a);
                        f12682e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
