package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final as f10941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f10942b;

    static {
        as asVar = new as();
        f10941a = asVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(as.class, asVar);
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
            return new dk(f10941a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new as();
        }
        if (i8 == 4) {
            return new ar();
        }
        if (i8 == 5) {
            return f10941a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10942b;
        if (bcVar == null) {
            synchronized (as.class) {
                try {
                    bcVar = f10942b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10941a);
                        f10942b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
