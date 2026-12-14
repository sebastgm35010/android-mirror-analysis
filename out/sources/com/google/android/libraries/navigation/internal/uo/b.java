package com.google.android.libraries.navigation.internal.uo;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bt;
import com.google.android.libraries.navigation.internal.adh.cm;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f37648a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f37649c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bt f37650b = cm.f15173a;

    static {
        b bVar = new b();
        f37648a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f37648a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0014", new Object[]{"b"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f37648a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f37649c;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f37649c;
                    if (bcVar == null) {
                        bcVar = new bc(f37648a);
                        f37649c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
