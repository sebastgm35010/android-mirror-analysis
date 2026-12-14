package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class bi extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bi f16473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f16476d;

    static {
        bi biVar = new bi();
        f16473a = biVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bi.class, biVar);
    }

    private bi() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16473a, "\u0001\u0001\u0000\u0001\u000b\u000b\u0001\u0000\u0000\u0000\u000bဉ\n", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bi();
        }
        if (i8 == 4) {
            return new bh();
        }
        if (i8 == 5) {
            return f16473a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16474b;
        if (bcVar == null) {
            synchronized (bi.class) {
                try {
                    bcVar = f16474b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16473a);
                        f16474b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
