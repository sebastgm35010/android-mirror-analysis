package com.google.android.libraries.navigation.internal.adr;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f15525a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f15526c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f15527b = dj.f15216a;

    static {
        c cVar = new c();
        f15525a = cVar;
        bi.E(c.class, cVar);
    }

    private c() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15525a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"b"});
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f15525a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15526c;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f15526c;
                    if (bcVar == null) {
                        bcVar = new bc(f15525a);
                        f15526c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
