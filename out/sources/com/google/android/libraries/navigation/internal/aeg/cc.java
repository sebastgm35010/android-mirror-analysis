package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cc f17886a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f17887e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17889c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f17892g = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f17890d = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        cc ccVar = new cc();
        f17886a = ccVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cc.class, ccVar);
    }

    private cc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17892g);
        }
        if (i8 == 2) {
            return new dk(f17886a, "\u0004\u0003\u0000\u0001EG\u0003\u0000\u0000\u0003Eᔄ\u0000Fᔄ\u0001Gᔊ\u0002", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cc();
        }
        if (i8 == 4) {
            return new cb();
        }
        if (i8 == 5) {
            return f17886a;
        }
        if (i8 != 6) {
            this.f17892g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17887e;
        if (bcVar == null) {
            synchronized (cc.class) {
                try {
                    bcVar = f17887e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17886a);
                        f17887e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
