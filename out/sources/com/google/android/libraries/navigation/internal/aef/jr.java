package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class jr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jr f17331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aco.bj f17334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aco.gf f17335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private nx f17337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f17338h = 2;

    static {
        jr jrVar = new jr();
        f17331a = jrVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jr.class, jrVar);
    }

    private jr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17338h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17331a, "\u0001\u0004\u0000\u0001\u0004\u0013\u0004\u0000\u0000\u0001\u0004ဉ\u0004\u0005ဉ\u0005\tᐉ\t\u0013ဉ\u0011", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new jr();
        }
        if (i8 == 4) {
            return new jq();
        }
        if (i8 == 5) {
            return f17331a;
        }
        if (i8 != 6) {
            this.f17338h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17332b;
        if (bcVar == null) {
            synchronized (jr.class) {
                try {
                    bcVar = f17332b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17331a);
                        f17332b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
