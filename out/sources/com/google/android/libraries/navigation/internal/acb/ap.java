package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ap extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f11254a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11255f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.am f11257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acc.b f11258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f11259e;

    static {
        ap apVar = new ap();
        f11254a = apVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ap.class, apVar);
    }

    private ap() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11254a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new ap();
        }
        if (i8 == 4) {
            return new ao();
        }
        if (i8 == 5) {
            return f11254a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11255f;
        if (bcVar == null) {
            synchronized (ap.class) {
                try {
                    bcVar = f11255f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11254a);
                        f11255f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
