package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ah extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah f42003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42004b;

    static {
        ah ahVar = new ah();
        f42003a = ahVar;
        bi.E(ah.class, ahVar);
    }

    private ah() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42003a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ah();
        }
        if (i8 == 4) {
            return new ag();
        }
        if (i8 == 5) {
            return f42003a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42004b;
        if (bcVar == null) {
            synchronized (ah.class) {
                try {
                    bcVar = f42004b;
                    if (bcVar == null) {
                        bcVar = new bc(f42003a);
                        f42004b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
