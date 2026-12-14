package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bt;
import com.google.android.libraries.navigation.internal.adh.cm;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f13010a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f13011c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bt f13012b = cm.f15173a;

    static {
        o oVar = new o();
        f13010a = oVar;
        bi.E(o.class, oVar);
    }

    private o() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13010a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001(", new Object[]{"b"});
        }
        if (i8 == 3) {
            return new o();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f13010a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13011c;
        if (bcVar == null) {
            synchronized (o.class) {
                try {
                    bcVar = f13011c;
                    if (bcVar == null) {
                        bcVar = new bc(f13010a);
                        f13011c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
