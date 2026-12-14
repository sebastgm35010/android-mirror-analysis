package com.google.android.libraries.navigation.internal.zz;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f42813a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f42814c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f42815b = x.f15339b;

    static {
        d dVar = new d();
        f42813a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42813a, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"b"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f42813a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42814c;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f42814c;
                    if (bcVar == null) {
                        bcVar = new bc(f42813a);
                        f42814c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
