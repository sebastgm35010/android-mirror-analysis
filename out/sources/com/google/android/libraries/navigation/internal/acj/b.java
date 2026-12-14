package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cm;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f12982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f12983b;

    static {
        b bVar = new b();
        f12982a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        cm cmVar = cm.f15173a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12982a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f12982a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12983b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f12983b;
                    if (bcVar == null) {
                        bcVar = new bc(f12982a);
                        f12983b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
