package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class gm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gm f16994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16996c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16999f = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16997d = "";

    static {
        gm gmVar = new gm();
        f16994a = gmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gm.class, gmVar);
    }

    private gm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16999f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16994a, "\u0001\u0002\u0000\u0001\u0001\u0004\u0002\u0000\u0000\u0001\u0001ᔈ\u0000\u0004ဉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new gm();
        }
        if (i8 == 4) {
            return new gl();
        }
        if (i8 == 5) {
            return f16994a;
        }
        if (i8 != 6) {
            this.f16999f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16995b;
        if (bcVar == null) {
            synchronized (gm.class) {
                try {
                    bcVar = f16995b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16994a);
                        f16995b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
