package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class kk extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kk f17398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f17401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17403f = 2;

    static {
        kk kkVar = new kk();
        f17398a = kkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kk.class, kkVar);
    }

    private kk() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17403f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17398a, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0001\u0004ဉ\u0003\u0005ᐉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new kk();
        }
        if (i8 == 4) {
            return new kj();
        }
        if (i8 == 5) {
            return f17398a;
        }
        if (i8 != 6) {
            this.f17403f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17399b;
        if (bcVar == null) {
            synchronized (kk.class) {
                try {
                    bcVar = f17399b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17398a);
                        f17399b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
