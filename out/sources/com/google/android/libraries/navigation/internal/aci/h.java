package com.google.android.libraries.navigation.internal.aci;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f12932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f12933b;

    static {
        h hVar = new h();
        f12932a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12932a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f12932a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12933b;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f12933b;
                    if (bcVar == null) {
                        bcVar = new bc(f12932a);
                        f12933b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
