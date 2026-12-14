package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ga extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ga f16959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f16962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16964f = 2;

    static {
        ga gaVar = new ga();
        f16959a = gaVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ga.class, gaVar);
    }

    private ga() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16964f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16959a, "\u0004\u0002\u0000\u0001\u0004\u0006\u0002\u0000\u0000\u0001\u0004ဉ\u0004\u0006ᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ga();
        }
        if (i8 == 4) {
            return new fz();
        }
        if (i8 == 5) {
            return f16959a;
        }
        if (i8 != 6) {
            this.f16964f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16960b;
        if (bcVar == null) {
            synchronized (ga.class) {
                try {
                    bcVar = f16960b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16959a);
                        f16960b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
