package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ac f22592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f22593b;

    static {
        ac acVar = new ac();
        f22592a = acVar;
        bi.E(ac.class, acVar);
    }

    private ac() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f22592a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new ac();
        }
        if (i8 == 4) {
            return new ab();
        }
        if (i8 == 5) {
            return f22592a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f22593b;
        if (bcVar == null) {
            synchronized (ac.class) {
                try {
                    bcVar = f22593b;
                    if (bcVar == null) {
                        bcVar = new bc(f22592a);
                        f22593b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
