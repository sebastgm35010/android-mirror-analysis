package com.google.android.libraries.navigation.internal.abv;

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
    public static final j f11151a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f11152c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f11153b = dj.f15216a;

    static {
        j jVar = new j();
        f11151a = jVar;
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
            return new dk(f11151a, "\u0001\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"b", h.class});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f11151a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11152c;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f11152c;
                    if (bcVar == null) {
                        bcVar = new bc(f11151a);
                        f11152c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
