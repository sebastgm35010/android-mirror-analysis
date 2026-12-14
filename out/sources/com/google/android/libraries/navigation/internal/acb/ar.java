package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f11260a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11261e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acc.n f11263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f11264d = dj.f15216a;

    static {
        ar arVar = new ar();
        f11260a = arVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ar.class, arVar);
    }

    private ar() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11260a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new aq();
        }
        if (i8 == 5) {
            return f11260a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11261e;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f11261e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11260a);
                        f11261e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
