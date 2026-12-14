package com.google.android.libraries.navigation.internal.yt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f40932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.f f40935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f40936e = 2;

    static {
        p pVar = new p();
        f40932a = pVar;
        bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40936e);
        }
        if (i8 == 2) {
            return new dk(f40932a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f40932a;
        }
        if (i8 != 6) {
            this.f40936e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40933b;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f40933b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40932a);
                        f40933b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
