package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ao extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ao f22630a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f22631c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f22632b = dj.f15216a;

    static {
        ao aoVar = new ao();
        f22630a = aoVar;
        bi.E(ao.class, aoVar);
    }

    private ao() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f22630a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", an.class});
        }
        if (i8 == 3) {
            return new ao();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f22630a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f22631c;
        if (bcVar == null) {
            synchronized (ao.class) {
                try {
                    bcVar = f22631c;
                    if (bcVar == null) {
                        bcVar = new bc(f22630a);
                        f22631c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
