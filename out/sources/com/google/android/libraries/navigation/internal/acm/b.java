package com.google.android.libraries.navigation.internal.acm;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13099b;

    static {
        b bVar = new b();
        f13098a = bVar;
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
            return new dk(f13098a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f13098a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13099b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f13099b;
                    if (bcVar == null) {
                        bcVar = new bc(f13098a);
                        f13099b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
