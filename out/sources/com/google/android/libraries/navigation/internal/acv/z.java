package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f14873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14874b;

    static {
        z zVar = new z();
        f14873a = zVar;
        bi.E(z.class, zVar);
    }

    private z() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14873a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f14873a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14874b;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f14874b;
                    if (bcVar == null) {
                        bcVar = new bc(f14873a);
                        f14874b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
