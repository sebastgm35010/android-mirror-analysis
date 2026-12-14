package com.google.android.libraries.navigation.internal.acl;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f13094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13095b;

    static {
        x xVar = new x();
        f13094a = xVar;
        bi.E(x.class, xVar);
    }

    private x() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13094a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f13094a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13095b;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f13095b;
                    if (bcVar == null) {
                        bcVar = new bc(f13094a);
                        f13095b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
