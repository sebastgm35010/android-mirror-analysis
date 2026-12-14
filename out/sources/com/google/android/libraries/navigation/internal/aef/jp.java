package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.pr;

/* JADX INFO: loaded from: classes4.dex */
public final class jp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jp f17322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aeg.cn f17325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jj f17326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private jh f17327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private pr f17328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.abb.hj f17329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f17330i = 2;

    static {
        jp jpVar = new jp();
        f17322a = jpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jp.class, jpVar);
    }

    private jp() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17330i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17322a, "\u0001\u0005\u0000\u0001\u0001\u000b\u0005\u0000\u0000\u0005\u0001ᐉ\u0000\u0002ᐉ\u0001\u0005ᐉ\u0004\u0006ᐉ\u0005\u000bᐉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new jp();
        }
        if (i8 == 4) {
            return new jo();
        }
        if (i8 == 5) {
            return f17322a;
        }
        if (i8 != 6) {
            this.f17330i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17323b;
        if (bcVar == null) {
            synchronized (jp.class) {
                try {
                    bcVar = f17323b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17322a);
                        f17323b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
