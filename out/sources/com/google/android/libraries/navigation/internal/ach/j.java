package com.google.android.libraries.navigation.internal.ach;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f12912a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f12913c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f12914b = dj.f15216a;

    static {
        j jVar = new j();
        f12912a = jVar;
        bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12912a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", n.class});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f12912a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12913c;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f12913c;
                    if (bcVar == null) {
                        bcVar = new bc(f12912a);
                        f12913c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
