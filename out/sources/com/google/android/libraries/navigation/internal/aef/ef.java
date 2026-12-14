package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ef extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ef f16759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private dt f16762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16764f = 2;

    static {
        ef efVar = new ef();
        f16759a = efVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ef.class, efVar);
    }

    private ef() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16764f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16759a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0000\u0004ဉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "e"});
        }
        if (i8 == 3) {
            return new ef();
        }
        if (i8 == 4) {
            return new ee();
        }
        if (i8 == 5) {
            return f16759a;
        }
        if (i8 != 6) {
            this.f16764f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16760b;
        if (bcVar == null) {
            synchronized (ef.class) {
                try {
                    bcVar = f16760b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16759a);
                        f16760b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
