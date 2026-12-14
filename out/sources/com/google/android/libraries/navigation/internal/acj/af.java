package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f12943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f12944b;

    static {
        af afVar = new af();
        f12943a = afVar;
        bi.E(af.class, afVar);
    }

    private af() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12943a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f12943a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12944b;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f12944b;
                    if (bcVar == null) {
                        bcVar = new bc(f12943a);
                        f12944b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
