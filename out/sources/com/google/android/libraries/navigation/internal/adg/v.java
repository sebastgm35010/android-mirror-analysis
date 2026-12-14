package com.google.android.libraries.navigation.internal.adg;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f15017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15018b;

    static {
        v vVar = new v();
        f15017a = vVar;
        bi.E(v.class, vVar);
    }

    private v() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15017a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f15017a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15018b;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f15018b;
                    if (bcVar == null) {
                        bcVar = new bc(f15017a);
                        f15018b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
