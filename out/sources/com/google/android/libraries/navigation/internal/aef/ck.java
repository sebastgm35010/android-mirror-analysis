package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ck extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ck f16583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.an f16586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16588f = 2;

    static {
        ck ckVar = new ck();
        f16583a = ckVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ck.class, ckVar);
    }

    private ck() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16588f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16583a, "\u0001\u0002\u0000\u0001\u0001\u0004\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0004ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ck();
        }
        if (i8 == 4) {
            return new cj();
        }
        if (i8 == 5) {
            return f16583a;
        }
        if (i8 != 6) {
            this.f16588f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16584b;
        if (bcVar == null) {
            synchronized (ck.class) {
                try {
                    bcVar = f16584b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16583a);
                        f16584b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
