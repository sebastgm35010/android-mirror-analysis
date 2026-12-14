package com.google.android.libraries.navigation.internal.acc;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f11399a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11400c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f11401b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11402d;

    static {
        j jVar = new j();
        f11399a = jVar;
        bi.E(j.class, jVar);
    }

    private j() {
        bj bjVar = bj.f15127a;
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11399a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f11399a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11400c;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f11400c;
                    if (bcVar == null) {
                        bcVar = new bc(f11399a);
                        f11400c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
