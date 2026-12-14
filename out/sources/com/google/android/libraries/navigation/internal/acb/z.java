package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f11378a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11379d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11380b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11381c;

    static {
        z zVar = new z();
        f11378a = zVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(z.class, zVar);
    }

    private z() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11378a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f11378a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11379d;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f11379d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11378a);
                        f11379d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
