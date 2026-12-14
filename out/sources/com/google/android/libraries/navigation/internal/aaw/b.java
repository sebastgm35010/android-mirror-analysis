package com.google.android.libraries.navigation.internal.aaw;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f8388a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f8389c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8390b;

    static {
        b bVar = new b();
        f8388a = bVar;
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
            return new dk(f8388a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"b"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f8388a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f8389c;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f8389c;
                    if (bcVar == null) {
                        bcVar = new bc(f8388a);
                        f8389c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
