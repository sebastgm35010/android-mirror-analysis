package com.google.android.libraries.navigation.internal.aab;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f6023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f6024b;

    static {
        b bVar = new b();
        f6023a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f6023a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f6023a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f6024b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f6024b;
                    if (bcVar == null) {
                        bcVar = new bc(f6023a);
                        f6024b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
