package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f39082a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f39083c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cs f39084b = cs.f15184a;

    static {
        e eVar = new e();
        f39082a = eVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(e.class, eVar);
    }

    private e() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f39082a, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"b", c.f39081a});
        }
        if (i8 == 3) {
            return new e();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f39082a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f39083c;
        if (bcVar == null) {
            synchronized (e.class) {
                try {
                    bcVar = f39083c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f39082a);
                        f39083c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
