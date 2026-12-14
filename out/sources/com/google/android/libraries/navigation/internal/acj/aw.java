package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class aw extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aw f12980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f12981b;

    static {
        aw awVar = new aw();
        f12980a = awVar;
        bi.E(aw.class, awVar);
    }

    private aw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12980a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new aw();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f12980a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12981b;
        if (bcVar == null) {
            synchronized (aw.class) {
                try {
                    bcVar = f12981b;
                    if (bcVar == null) {
                        bcVar = new bc(f12980a);
                        f12981b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
