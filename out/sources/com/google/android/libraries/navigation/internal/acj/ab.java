package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f12934a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f12935c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f12936b = dj.f15216a;

    static {
        ab abVar = new ab();
        f12934a = abVar;
        bi.E(ab.class, abVar);
    }

    private ab() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12934a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", z.class});
        }
        if (i8 == 3) {
            return new ab();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f12934a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12935c;
        if (bcVar == null) {
            synchronized (ab.class) {
                try {
                    bcVar = f12935c;
                    if (bcVar == null) {
                        bcVar = new bc(f12934a);
                        f12935c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
