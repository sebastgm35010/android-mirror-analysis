package com.google.android.libraries.navigation.internal.abl;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f10747a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10748e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f10751d = dj.f15216a;

    static {
        r rVar = new r();
        f10747a = rVar;
        bi.E(r.class, rVar);
    }

    private r() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10747a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f10747a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10748e;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f10748e;
                    if (bcVar == null) {
                        bcVar = new bc(f10747a);
                        f10748e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
