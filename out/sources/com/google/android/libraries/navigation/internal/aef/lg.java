package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nz;

/* JADX INFO: loaded from: classes4.dex */
public final class lg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lg f17514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nz f17517d;

    static {
        lg lgVar = new lg();
        f17514a = lgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lg.class, lgVar);
    }

    private lg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17514a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new lg();
        }
        if (i8 == 4) {
            return new lf();
        }
        if (i8 == 5) {
            return f17514a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17515b;
        if (bcVar == null) {
            synchronized (lg.class) {
                try {
                    bcVar = f17515b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17514a);
                        f17515b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
