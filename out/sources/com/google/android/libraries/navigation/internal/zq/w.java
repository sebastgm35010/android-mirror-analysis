package com.google.android.libraries.navigation.internal.zq;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f42690a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f42691c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42692b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f42693d;

    static {
        w wVar = new w();
        f42690a = wVar;
        bi.E(w.class, wVar);
    }

    private w() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42690a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"d", "b", com.google.android.libraries.navigation.internal.zp.o.f42606a});
        }
        if (i8 == 3) {
            return new w();
        }
        if (i8 == 4) {
            return new v();
        }
        if (i8 == 5) {
            return f42690a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42691c;
        if (bcVar == null) {
            synchronized (w.class) {
                try {
                    bcVar = f42691c;
                    if (bcVar == null) {
                        bcVar = new bc(f42690a);
                        f42691c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
