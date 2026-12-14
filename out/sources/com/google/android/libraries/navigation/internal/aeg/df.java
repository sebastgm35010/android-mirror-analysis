package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class df extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final df f18024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f18025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f18026c = 2;

    static {
        df dfVar = new df();
        f18024a = dfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(df.class, dfVar);
    }

    private df() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f18026c);
        }
        if (i8 == 2) {
            return new dk(f18024a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new df();
        }
        if (i8 == 4) {
            return new de();
        }
        if (i8 == 5) {
            return f18024a;
        }
        if (i8 != 6) {
            this.f18026c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f18025b;
        if (bcVar == null) {
            synchronized (df.class) {
                try {
                    bcVar = f18025b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18024a);
                        f18025b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
