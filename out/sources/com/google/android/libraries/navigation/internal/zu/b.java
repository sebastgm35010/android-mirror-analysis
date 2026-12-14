package com.google.android.libraries.navigation.internal.zu;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42709b;

    static {
        b bVar = new b();
        f42708a = bVar;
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
            return new dk(f42708a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42708a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42709b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f42709b;
                    if (bcVar == null) {
                        bcVar = new bc(f42708a);
                        f42709b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
