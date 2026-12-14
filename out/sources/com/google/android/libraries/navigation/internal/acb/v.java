package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f11367a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11368e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acc.j f11370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f11371d = dj.f15216a;

    static {
        v vVar = new v();
        f11367a = vVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(v.class, vVar);
    }

    private v() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11367a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f11367a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11368e;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f11368e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11367a);
                        f11368e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
