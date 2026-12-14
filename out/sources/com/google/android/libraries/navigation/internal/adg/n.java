package com.google.android.libraries.navigation.internal.adg;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f15009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15010b;

    static {
        n nVar = new n();
        f15009a = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15009a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f15009a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15010b;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f15010b;
                    if (bcVar == null) {
                        bcVar = new bc(f15009a);
                        f15010b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
