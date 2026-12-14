package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ck extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ck f17913a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f17914f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17917d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f17920h = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17918e = dj.f15216a;

    static {
        ck ckVar = new ck();
        f17913a = ckVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ck.class, ckVar);
    }

    private ck() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17920h);
        }
        if (i8 == 2) {
            return new dk(f17913a, "\u0004\u0004\u0000\u0001\u0013\u0016\u0004\u0000\u0001\u0004\u0013ᔄ\u0000\u0014ᔄ\u0001\u0015ᔄ\u0002\u0016б", new Object[]{"g", "b", com.umeng.analytics.pro.bc.aL, "d", "e", cj.class});
        }
        if (i8 == 3) {
            return new ck();
        }
        if (i8 == 4) {
            return new ch();
        }
        if (i8 == 5) {
            return f17913a;
        }
        if (i8 != 6) {
            this.f17920h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17914f;
        if (bcVar == null) {
            synchronized (ck.class) {
                try {
                    bcVar = f17914f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17913a);
                        f17914f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
