package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f14680a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f14681e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14684d;

    static {
        s sVar = new s();
        f14680a = sVar;
        bi.E(s.class, sVar);
    }

    private s() {
        dj djVar = dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14680a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new s();
        }
        if (i8 == 4) {
            return new r();
        }
        if (i8 == 5) {
            return f14680a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14681e;
        if (bcVar == null) {
            synchronized (s.class) {
                try {
                    bcVar = f14681e;
                    if (bcVar == null) {
                        bcVar = new bc(f14680a);
                        f14681e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
