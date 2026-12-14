package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f18068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f18069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f18070c = 2;

    static {
        p pVar = new p();
        f18068a = pVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(p.class, pVar);
    }

    private p() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f18070c);
        }
        if (i8 == 2) {
            return new dk(f18068a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f18068a;
        }
        if (i8 != 6) {
            this.f18070c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f18069b;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f18069b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f18068a);
                        f18069b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
