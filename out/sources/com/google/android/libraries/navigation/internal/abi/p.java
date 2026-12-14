package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f10630a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f10631d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10632b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10633c;

    static {
        p pVar = new p();
        f10630a = pVar;
        bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10630a, "\u0004\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{bc.aL, "b", f.class, b.class, w.class, y.class, s.class, ae.class, aa.class});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f10630a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10631d;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f10631d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10630a);
                        f10631d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
