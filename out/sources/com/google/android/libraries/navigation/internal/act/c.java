package com.google.android.libraries.navigation.internal.act;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f14733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f14734b;

    static {
        c cVar = new c();
        f14733a = cVar;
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
            return new dk(f14733a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f14733a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14734b;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f14734b;
                    if (bcVar == null) {
                        bcVar = new bc(f14733a);
                        f14734b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
