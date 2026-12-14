package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final az f12676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.bh f12677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f12678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f12679d = 2;

    static {
        az azVar = new az();
        f12676a = azVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(az.class, azVar);
        f12677b = com.google.android.libraries.navigation.internal.adh.bi.t(com.google.android.libraries.navigation.internal.adw.b.f15776a, azVar, azVar, null, 42398195, es.f15293k, az.class);
    }

    private az() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12679d);
        }
        if (i8 == 2) {
            return new dk(f12676a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new az();
        }
        if (i8 == 4) {
            return new ay();
        }
        if (i8 == 5) {
            return f12676a;
        }
        if (i8 != 6) {
            this.f12679d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12678c;
        if (bcVar == null) {
            synchronized (az.class) {
                try {
                    bcVar = f12678c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12676a);
                        f12678c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
