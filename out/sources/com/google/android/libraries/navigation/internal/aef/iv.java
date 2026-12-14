package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class iv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iv f17249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f17253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17254f = 2;

    static {
        iv ivVar = new iv();
        f17249a = ivVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(iv.class, ivVar);
    }

    private iv() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17254f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17249a, "\u0001\u0002\u0000\u0001\u0011\u0012\u0002\u0000\u0000\u0001\u0011ဉ\u000e\u0012ᐉ\r", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new iv();
        }
        if (i8 == 4) {
            return new iu();
        }
        if (i8 == 5) {
            return f17249a;
        }
        if (i8 != 6) {
            this.f17254f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17250b;
        if (bcVar == null) {
            synchronized (iv.class) {
                try {
                    bcVar = f17250b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17249a);
                        f17250b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
