package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f14590a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f14591c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.aj f14592b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14593d;

    static {
        am amVar = new am();
        f14590a = amVar;
        bi.E(am.class, amVar);
    }

    private am() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14590a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0001", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f14590a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14591c;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f14591c;
                    if (bcVar == null) {
                        bcVar = new bc(f14590a);
                        f14591c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
