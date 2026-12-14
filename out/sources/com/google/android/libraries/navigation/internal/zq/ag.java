package com.google.android.libraries.navigation.internal.zq;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ag extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f42648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42649b;

    static {
        ag agVar = new ag();
        f42648a = agVar;
        bi.E(ag.class, agVar);
    }

    private ag() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42648a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ag();
        }
        if (i8 == 4) {
            return new af();
        }
        if (i8 == 5) {
            return f42648a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42649b;
        if (bcVar == null) {
            synchronized (ag.class) {
                try {
                    bcVar = f42649b;
                    if (bcVar == null) {
                        bcVar = new bc(f42648a);
                        f42649b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
