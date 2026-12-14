package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f42123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42124b;

    static {
        q qVar = new q();
        f42123a = qVar;
        bi.E(q.class, qVar);
    }

    private q() {
        bj bjVar = bj.f15127a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42123a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new q();
        }
        if (i8 == 4) {
            return new p();
        }
        if (i8 == 5) {
            return f42123a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42124b;
        if (bcVar == null) {
            synchronized (q.class) {
                try {
                    bcVar = f42124b;
                    if (bcVar == null) {
                        bcVar = new bc(f42123a);
                        f42124b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
