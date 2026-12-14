package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ae extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ae f10513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f10514b;

    static {
        ae aeVar = new ae();
        f10513a = aeVar;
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
            return new dk(f10513a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new ae();
        }
        if (i8 == 4) {
            return new ad();
        }
        if (i8 == 5) {
            return f10513a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10514b;
        if (bcVar == null) {
            synchronized (ae.class) {
                try {
                    bcVar = f10514b;
                    if (bcVar == null) {
                        bcVar = new bc(f10513a);
                        f10514b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
