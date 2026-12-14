package com.google.android.libraries.navigation.internal.gv;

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
    public static final d f25270a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f25271c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f25272b = dj.f15216a;

    static {
        d dVar = new d();
        f25270a = dVar;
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
            return new dk(f25270a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", c.class});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f25270a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f25271c;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f25271c;
                    if (bcVar == null) {
                        bcVar = new bc(f25270a);
                        f25271c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
