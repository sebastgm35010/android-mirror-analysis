package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f40835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adp.b f40838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f40839e = 2;

    static {
        j jVar = new j();
        f40835a = jVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40839e);
        }
        if (i8 == 2) {
            return new dk(f40835a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f40835a;
        }
        if (i8 != 6) {
            this.f40839e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40836b;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f40836b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40835a);
                        f40836b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
