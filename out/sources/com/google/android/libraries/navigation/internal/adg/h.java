package com.google.android.libraries.navigation.internal.adg;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f15003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15004b;

    static {
        h hVar = new h();
        f15003a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
        bj bjVar = bj.f15127a;
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15003a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f15003a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15004b;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f15004b;
                    if (bcVar == null) {
                        bcVar = new bc(f15003a);
                        f15004b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
