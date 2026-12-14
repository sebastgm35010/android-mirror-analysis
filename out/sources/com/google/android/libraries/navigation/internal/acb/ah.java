package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ah extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah f11239a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11240c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f11241b = dj.f15216a;

    static {
        ah ahVar = new ah();
        f11239a = ahVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ah.class, ahVar);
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
            return new dk(f11239a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new ah();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f11239a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11240c;
        if (bcVar == null) {
            synchronized (ah.class) {
                try {
                    bcVar = f11240c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11239a);
                        f11240c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
