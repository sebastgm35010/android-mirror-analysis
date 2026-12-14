package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class cs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cs f16605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16610f = 2;

    static {
        cs csVar = new cs();
        f16605a = csVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cs.class, csVar);
    }

    private cs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16610f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16605a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0001\u0005ဉ\u0005\u0006ᐉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new cs();
        }
        if (i8 == 4) {
            return new cr();
        }
        if (i8 == 5) {
            return f16605a;
        }
        if (i8 != 6) {
            this.f16610f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16606b;
        if (bcVar == null) {
            synchronized (cs.class) {
                try {
                    bcVar = f16606b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16605a);
                        f16606b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
