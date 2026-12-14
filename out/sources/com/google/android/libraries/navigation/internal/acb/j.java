package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f11336a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11337c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f11338b = dj.f15216a;

    static {
        j jVar = new j();
        f11336a = jVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11336a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f11336a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11337c;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f11337c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11336a);
                        f11337c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
