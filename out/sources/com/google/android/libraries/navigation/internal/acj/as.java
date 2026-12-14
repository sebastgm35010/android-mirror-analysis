package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bc;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final as f12974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f12975b;

    static {
        as asVar = new as();
        f12974a = asVar;
        bi.E(as.class, asVar);
    }

    private as() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12974a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new as();
        }
        if (i8 == 4) {
            return new ar();
        }
        if (i8 == 5) {
            return f12974a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12975b;
        if (bcVar == null) {
            synchronized (as.class) {
                try {
                    bcVar = f12975b;
                    if (bcVar == null) {
                        bcVar = new bc(f12974a);
                        f12975b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
