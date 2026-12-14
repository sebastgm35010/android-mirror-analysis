package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class eu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eu f16834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private hv f16838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private nx f16840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f16841h = 2;

    static {
        eu euVar = new eu();
        f16834a = euVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eu.class, euVar);
    }

    private eu() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16841h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16834a, "\u0001\u0003\u0000\u0002\u0002\u0016\u0003\u0000\u0000\u0001\u0002ဉ\u0002\u0003ᐉ\u0004\u0016ဉ\"", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new eu();
        }
        if (i8 == 4) {
            return new et();
        }
        if (i8 == 5) {
            return f16834a;
        }
        if (i8 != 6) {
            this.f16841h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16835b;
        if (bcVar == null) {
            synchronized (eu.class) {
                try {
                    bcVar = f16835b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16834a);
                        f16835b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
