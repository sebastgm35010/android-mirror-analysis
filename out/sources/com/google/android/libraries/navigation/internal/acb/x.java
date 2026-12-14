package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f11372a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11373f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11374b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f11376d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11375c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bz f11377e = dj.f15216a;

    static {
        x xVar = new x();
        f11372a = xVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(x.class, xVar);
    }

    private x() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11372a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f11372a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11373f;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f11373f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11372a);
                        f11373f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
