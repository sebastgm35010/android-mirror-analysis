package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f10640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f10641b;

    static {
        s sVar = new s();
        f10640a = sVar;
        bi.E(s.class, sVar);
    }

    private s() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10640a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new s();
        }
        if (i8 == 4) {
            return new r();
        }
        if (i8 == 5) {
            return f10640a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10641b;
        if (bcVar == null) {
            synchronized (s.class) {
                try {
                    bcVar = f10641b;
                    if (bcVar == null) {
                        bcVar = new bc(f10640a);
                        f10641b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
