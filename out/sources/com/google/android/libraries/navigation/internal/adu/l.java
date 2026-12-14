package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f15722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bj f15725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f15726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f15727f = 2;

    static {
        l lVar = new l();
        f15722a = lVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(l.class, lVar);
    }

    private l() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15727f);
        }
        if (i8 == 2) {
            return new dk(f15722a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f15722a;
        }
        if (i8 != 6) {
            this.f15727f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15723b;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f15723b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15722a);
                        f15723b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
