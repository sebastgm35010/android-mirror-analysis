package com.google.android.libraries.navigation.internal.adg;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f15015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15016b;

    static {
        t tVar = new t();
        f15015a = tVar;
        bi.E(t.class, tVar);
    }

    private t() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15015a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new t();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f15015a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15016b;
        if (bcVar == null) {
            synchronized (t.class) {
                try {
                    bcVar = f15016b;
                    if (bcVar == null) {
                        bcVar = new bc(f15015a);
                        f15016b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
