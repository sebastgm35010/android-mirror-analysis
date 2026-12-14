package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bo f17828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f17829b;

    static {
        bo boVar = new bo();
        f17828a = boVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bo.class, boVar);
    }

    private bo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f17828a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new bo();
        }
        if (i8 == 4) {
            return new bn();
        }
        if (i8 == 5) {
            return f17828a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f17829b;
        if (bcVar == null) {
            synchronized (bo.class) {
                try {
                    bcVar = f17829b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17828a);
                        f17829b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
