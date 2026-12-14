package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f14743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14744b;

    static {
        ab abVar = new ab();
        f14743a = abVar;
        bi.E(ab.class, abVar);
    }

    private ab() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14743a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ab();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f14743a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14744b;
        if (bcVar == null) {
            synchronized (ab.class) {
                try {
                    bcVar = f14744b;
                    if (bcVar == null) {
                        bcVar = new bc(f14743a);
                        f14744b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
