package com.google.android.libraries.navigation.internal.adg;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f14999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15000b;

    static {
        d dVar = new d();
        f14999a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14999a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f14999a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15000b;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f15000b;
                    if (bcVar == null) {
                        bcVar = new bc(f14999a);
                        f15000b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
