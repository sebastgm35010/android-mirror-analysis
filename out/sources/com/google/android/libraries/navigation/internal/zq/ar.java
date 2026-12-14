package com.google.android.libraries.navigation.internal.zq;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f42665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42666b;

    static {
        ar arVar = new ar();
        f42665a = arVar;
        bi.E(ar.class, arVar);
    }

    private ar() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42665a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new aq();
        }
        if (i8 == 5) {
            return f42665a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42666b;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f42666b;
                    if (bcVar == null) {
                        bcVar = new bc(f42665a);
                        f42666b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
