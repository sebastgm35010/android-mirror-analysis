package com.google.android.libraries.navigation.internal.zq;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ae extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ae f42644a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f42645c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42646b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42647d;

    static {
        ae aeVar = new ae();
        f42644a = aeVar;
        bi.E(ae.class, aeVar);
    }

    private ae() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42644a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"d", "b", ac.f42640a});
        }
        if (i8 == 3) {
            return new ae();
        }
        if (i8 == 4) {
            return new ab();
        }
        if (i8 == 5) {
            return f42644a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42645c;
        if (bcVar == null) {
            synchronized (ae.class) {
                try {
                    bcVar = f42645c;
                    if (bcVar == null) {
                        bcVar = new bc(f42644a);
                        f42645c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
