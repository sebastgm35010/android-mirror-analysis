package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class co extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final co f16595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16600f = 2;

    static {
        co coVar = new co();
        f16595a = coVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(co.class, coVar);
    }

    private co() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16600f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16595a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0002\u0004ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new co();
        }
        if (i8 == 4) {
            return new cn();
        }
        if (i8 == 5) {
            return f16595a;
        }
        if (i8 != 6) {
            this.f16600f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16596b;
        if (bcVar == null) {
            synchronized (co.class) {
                try {
                    bcVar = f16596b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16595a);
                        f16596b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
