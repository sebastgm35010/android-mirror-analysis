package com.google.android.libraries.navigation.internal.abf;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f10455a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f10456c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f10457b = dj.f15216a;

    static {
        t tVar = new t();
        f10455a = tVar;
        bi.E(t.class, tVar);
    }

    private t() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10455a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", p.class});
        }
        if (i8 == 3) {
            return new t();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f10455a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10456c;
        if (bcVar == null) {
            synchronized (t.class) {
                try {
                    bcVar = f10456c;
                    if (bcVar == null) {
                        bcVar = new bc(f10455a);
                        f10456c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
