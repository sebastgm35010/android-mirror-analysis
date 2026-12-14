package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ag extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f11234a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11235e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11238d;

    static {
        ag agVar = new ag();
        f11234a = agVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ag.class, agVar);
    }

    private ag() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11234a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new ag();
        }
        if (i8 == 4) {
            return new af();
        }
        if (i8 == 5) {
            return f11234a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11235e;
        if (bcVar == null) {
            synchronized (ag.class) {
                try {
                    bcVar = f11235e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11234a);
                        f11235e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
