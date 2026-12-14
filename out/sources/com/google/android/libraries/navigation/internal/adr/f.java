package com.google.android.libraries.navigation.internal.adr;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f15533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15534b;

    static {
        f fVar = new f();
        f15533a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15533a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f15533a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15534b;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f15534b;
                    if (bcVar == null) {
                        bcVar = new bc(f15533a);
                        f15534b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
