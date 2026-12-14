package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class cg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cg f16573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f16576d;

    static {
        cg cgVar = new cg();
        f16573a = cgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cg.class, cgVar);
    }

    private cg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16573a, "\u0004\u0001\u0000\u0001\n\n\u0001\u0000\u0000\u0000\nဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cg();
        }
        if (i8 == 4) {
            return new cf();
        }
        if (i8 == 5) {
            return f16573a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16574b;
        if (bcVar == null) {
            synchronized (cg.class) {
                try {
                    bcVar = f16574b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16573a);
                        f16574b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
