package com.google.android.libraries.navigation.internal.wt;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f38942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f38943b;

    static {
        p pVar = new p();
        f38942a = pVar;
        bi.E(p.class, pVar);
    }

    private p() {
        x xVar = x.f15339b;
        dj djVar = dj.f15216a;
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f38942a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f38942a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f38943b;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f38943b;
                    if (bcVar == null) {
                        bcVar = new bc(f38942a);
                        f38943b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
