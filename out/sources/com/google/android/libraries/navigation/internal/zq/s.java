package com.google.android.libraries.navigation.internal.zq;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f42686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42687b;

    static {
        s sVar = new s();
        f42686a = sVar;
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
            return new dk(f42686a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new s();
        }
        if (i8 == 4) {
            return new r();
        }
        if (i8 == 5) {
            return f42686a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42687b;
        if (bcVar == null) {
            synchronized (s.class) {
                try {
                    bcVar = f42687b;
                    if (bcVar == null) {
                        bcVar = new bc(f42686a);
                        f42687b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
