package com.google.android.libraries.navigation.internal.aee;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f16131a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f16132c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f16133b = dj.f15216a;

    static {
        q qVar = new q();
        f16131a = qVar;
        bi.E(q.class, qVar);
    }

    private q() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f16131a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", p.class});
        }
        if (i8 == 3) {
            return new q();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f16131a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f16132c;
        if (bcVar == null) {
            synchronized (q.class) {
                try {
                    bcVar = f16132c;
                    if (bcVar == null) {
                        bcVar = new bc(f16131a);
                        f16132c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
