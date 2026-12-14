package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final az f11288a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11289c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f11290b = dj.f15216a;

    static {
        az azVar = new az();
        f11288a = azVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(az.class, azVar);
    }

    private az() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11288a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new az();
        }
        if (i8 == 4) {
            return new ay();
        }
        if (i8 == 5) {
            return f11288a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11289c;
        if (bcVar == null) {
            synchronized (az.class) {
                try {
                    bcVar = f11289c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11288a);
                        f11289c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
