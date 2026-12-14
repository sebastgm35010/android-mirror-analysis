package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final at f16397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f16400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f16401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16402f = 2;

    static {
        at atVar = new at();
        f16397a = atVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(at.class, atVar);
    }

    private at() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16402f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16397a, "\u0001\u0002\u0000\u0001\u0003\u0005\u0002\u0000\u0000\u0001\u0003ᐉ\u0000\u0005ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new at();
        }
        if (i8 == 4) {
            return new as();
        }
        if (i8 == 5) {
            return f16397a;
        }
        if (i8 != 6) {
            this.f16402f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16398b;
        if (bcVar == null) {
            synchronized (at.class) {
                try {
                    bcVar = f16398b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16397a);
                        f16398b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
