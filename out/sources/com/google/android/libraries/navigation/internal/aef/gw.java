package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class gw extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gw f17026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17031f = 2;

    static {
        gw gwVar = new gw();
        f17026a = gwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gw.class, gwVar);
    }

    private gw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17031f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17026a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0001\u0005ဉ\u0006\u0006ᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new gw();
        }
        if (i8 == 4) {
            return new gv();
        }
        if (i8 == 5) {
            return f17026a;
        }
        if (i8 != 6) {
            this.f17031f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17027b;
        if (bcVar == null) {
            synchronized (gw.class) {
                try {
                    bcVar = f17027b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17026a);
                        f17027b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
