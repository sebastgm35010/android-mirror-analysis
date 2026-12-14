package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class ip extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ip f17234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private hv f17237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17239f = 2;

    static {
        ip ipVar = new ip();
        f17234a = ipVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ip.class, ipVar);
    }

    private ip() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17239f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17234a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဉ\u0001\u0006ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ip();
        }
        if (i8 == 4) {
            return new io();
        }
        if (i8 == 5) {
            return f17234a;
        }
        if (i8 != 6) {
            this.f17239f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17235b;
        if (bcVar == null) {
            synchronized (ip.class) {
                try {
                    bcVar = f17235b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17234a);
                        f17235b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
