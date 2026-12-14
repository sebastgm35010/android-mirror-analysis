package com.google.android.libraries.navigation.internal.ads;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f15548a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f15549c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f15550b = dj.f15216a;

    static {
        d dVar = new d();
        f15548a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15548a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15548a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15549c;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f15549c;
                    if (bcVar == null) {
                        bcVar = new bc(f15548a);
                        f15549c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
