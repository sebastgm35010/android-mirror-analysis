package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f12552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f12553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ab f12555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f12557f = 2;

    static {
        ad adVar = new ad();
        f12552a = adVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ad.class, adVar);
    }

    private ad() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12557f);
        }
        if (i8 == 2) {
            return new dk(f12552a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new ac();
        }
        if (i8 == 5) {
            return f12552a;
        }
        if (i8 != 6) {
            this.f12557f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12553b;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = f12553b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12552a);
                        f12553b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
