package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class dv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dv f16727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private dt f16730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16732f = 2;

    static {
        dv dvVar = new dv();
        f16727a = dvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dv.class, dvVar);
    }

    private dv() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16732f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16727a, "\u0001\u0001\u0000\u0001\u000b\u000b\u0001\u0000\u0000\u0000\u000bဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "e"});
        }
        if (i8 == 3) {
            return new dv();
        }
        if (i8 == 4) {
            return new du();
        }
        if (i8 == 5) {
            return f16727a;
        }
        if (i8 != 6) {
            this.f16732f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16728b;
        if (bcVar == null) {
            synchronized (dv.class) {
                try {
                    bcVar = f16728b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16727a);
                        f16728b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
