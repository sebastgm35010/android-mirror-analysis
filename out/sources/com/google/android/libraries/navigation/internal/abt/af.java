package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f10847a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f10848f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abh.d f10851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abh.d f10852e;

    static {
        af afVar = new af();
        f10847a = afVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(af.class, afVar);
    }

    private af() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10847a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f10847a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10848f;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f10848f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10847a);
                        f10848f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
