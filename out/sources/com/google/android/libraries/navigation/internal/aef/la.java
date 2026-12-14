package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class la extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final la f17483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f17486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f17487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17488f = 2;

    static {
        la laVar = new la();
        f17483a = laVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(la.class, laVar);
    }

    private la() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17488f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17483a, "\u0001\u0002\u0000\u0001\u0005\f\u0002\u0000\u0000\u0001\u0005ဉ\u0005\fᐉ\n", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new la();
        }
        if (i8 == 4) {
            return new kz();
        }
        if (i8 == 5) {
            return f17483a;
        }
        if (i8 != 6) {
            this.f17488f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17484b;
        if (bcVar == null) {
            synchronized (la.class) {
                try {
                    bcVar = f17484b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17483a);
                        f17484b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
