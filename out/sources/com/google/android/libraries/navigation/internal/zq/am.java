package com.google.android.libraries.navigation.internal.zq;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f42657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42658b;

    static {
        am amVar = new am();
        f42657a = amVar;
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
            return new dk(f42657a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f42657a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42658b;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f42658b;
                    if (bcVar == null) {
                        bcVar = new bc(f42657a);
                        f42658b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
